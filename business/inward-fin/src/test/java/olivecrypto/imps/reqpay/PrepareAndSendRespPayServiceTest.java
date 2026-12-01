package olivecrypto.imps.reqpay;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import olivecrypto.imps.common.CreateTranLogAutoService;
import olivecrypto.imps.common.InwardUtil;
import olivecrypto.imps.common.TestDataFactory;
import olivecrypto.imps.common.UpdateImpsTranLog;
import olivecrypto.imps.connector.ImpsConnector;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.RespPay;
import olivecrypto.imps.msg.ResultType;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

class PrepareAndSendRespPayServiceTest {

    private final ImpsConnector connector = mock(ImpsConnector.class);
    private final CreateTranLogAutoService autoService = mock(CreateTranLogAutoService.class);
    private final InwardUtil inwardUtil = mock(InwardUtil.class);
    private final UpdateImpsTranLog updateTranLog = mock(UpdateImpsTranLog.class);

    @Test
    void prepareRespPaySendsSuccessfulResponseAndCompletesAsync() {
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        when(connector.sendRespPay(any(RespPay.class))).thenReturn(new Ack());

        service().prepareRespPay(data);

        assertEquals(ResultCode.TXN_SUCESS, data.impsReqTrace.responsecode);
        assertEquals(ReqTraceFields.SUCCESS, data.impsReqTrace.result);
        verify(connector).sendRespPay(any(RespPay.class));
        verify(inwardUtil).markAsyncCompleted(data);
    }

    @Test
    void prepareRespPayHandlesNullAckOnSuccess() {
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        when(connector.sendRespPay(any(RespPay.class))).thenReturn(null);

        service().prepareRespPay(data);

        assertEquals(ResultCode.TXN_SUCESS, data.impsReqTrace.responsecode);
        assertEquals(ReqTraceFields.SUCCESS, data.impsReqTrace.result);
        verify(connector).sendRespPay(any(RespPay.class));
        verify(inwardUtil).markAsyncCompleted(data);
    }

    @Test
    void prepareRespPayMapsCode52To12AndDoesNotCompleteAsyncOnFailure() {
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        data.impsReqTrace.contextMap.put(ReqTraceFields.RC, "52");

        service().prepareRespPay(data);

        assertEquals("12", data.impsReqTrace.responsecode);
        assertEquals(ResultType.FAILURE.name(), data.impsReqTrace.result);
        verify(inwardUtil, never()).markAsyncCompleted(data);
    }

    @Test
    void prepareRespPayMapsInvalidMasThroughInwardUtil() {
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        data.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.INVALID_MAS);
        when(inwardUtil.m1To12RcChanges(data.payer.acifsc, data.impsReqTrace, ResultCode.INVALID_MAS))
                .thenReturn("12");

        service().prepareRespPay(data);

        assertEquals("12", data.impsReqTrace.responsecode);
        verify(inwardUtil).m1To12RcChanges(data.payer.acifsc, data.impsReqTrace, ResultCode.INVALID_MAS);
        verify(inwardUtil, never()).markAsyncCompleted(data);
    }

    @Test
    void prepareRespPaySkipsNpcSendForIssuerInoperative() {
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        data.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.ISSUER_INOPERATIVE);

        service().prepareRespPay(data);

        verify(connector, never()).sendRespPay(any());
    }

    @Test
    void prepareRespPayReversalAndAutoReversalSendUdirResponses() {
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("SUCCESS"));

        service().prepareRespPayReversal(data);
        service().prepareRespPayAutoReversal(data);

        verify(connector, times(2)).sendRespPayUdir(any());
        verify(autoService).updateUdirReqInTranLogAuto(any(), any());
    }

    @Test
    void prepareRespPayReversalSkipsSendForIssuerInoperative() {
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        data.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.ISSUER_INOPERATIVE);
        data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("FAILURE"));

        service().prepareRespPayReversal(data);

        assertEquals(ResultCode.ISSUER_INOPERATIVE, data.impsReqTrace.responsecode);
        verify(connector, never()).sendRespPayUdir(any());
    }

    @Test
    void prepareRespPayAutoReversalSkipsSendForIssuerInoperativeButUpdatesAutoLog() {
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        data.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.ISSUER_INOPERATIVE);
        data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("FAILURE"));

        service().prepareRespPayAutoReversal(data);

        assertEquals(ResultCode.ISSUER_INOPERATIVE, data.impsReqTrace.responsecode);
        verify(autoService).updateUdirReqInTranLogAuto(any(), any());
        verify(connector, never()).sendRespPayUdir(any());
    }

    @Test
    void prepareRespPaySwallowsMessageBuilderException() {
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        data.payee.amountValue = "0.00";

        service().prepareRespPay(data);

        verify(connector, never()).sendRespPay(any());
    }

    @Test
    void prepareRespPayLogsBuilderFailureFromFactoryChain() throws Exception {
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        RespPayCreditBuilder builder = mock(RespPayCreditBuilder.class);
        when(builder.withHead(any(), any())).thenReturn(builder);
        when(builder.withResp(any(), any())).thenReturn(builder);
        when(builder.withTxn(any(), any())).thenReturn(builder);
        when(builder.build()).thenThrow(new MessageBuilderException("bad"));

        try (MockedStatic<RespPayCreditBuilder> mocked = mockStatic(RespPayCreditBuilder.class)) {
            mocked.when(RespPayCreditBuilder::create).thenReturn(builder);
            service().prepareRespPay(data);
        }

        verify(connector, never()).sendRespPay(any());
    }

    @Test
    void prepareRespPayReversalSwallowsMessageBuilderException() {
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("SUCCESS"));
        data.payee.amountValue = "0.00";

        service().prepareRespPayReversal(data);

        verify(connector, never()).sendRespPayUdir(any());
    }

    @Test
    void prepareRespPayReversalLogsBuilderFailureFromFactoryChain() throws Exception {
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("SUCCESS"));
        RespPayCreditBuilder builder = mock(RespPayCreditBuilder.class);
        when(builder.withHead(any(), any())).thenReturn(builder);
        when(builder.withReversalResp(any(), any())).thenReturn(builder);
        when(builder.withTxn(any(), any())).thenReturn(builder);
        when(builder.build()).thenThrow(new MessageBuilderException("bad"));

        try (MockedStatic<RespPayCreditBuilder> mocked = mockStatic(RespPayCreditBuilder.class)) {
            mocked.when(RespPayCreditBuilder::create).thenReturn(builder);
            service().prepareRespPayReversal(data);
        }

        verify(connector, never()).sendRespPayUdir(any());
    }

    @Test
    void prepareRespPayAutoReversalSwallowsMessageBuilderException() {
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("SUCCESS"));
        data.payee.amountValue = "0.00";

        service().prepareRespPayAutoReversal(data);

        verify(connector, never()).sendRespPayUdir(any());
    }

    @Test
    void prepareRespPayAutoReversalLogsBuilderFailureFromFactoryChain() throws Exception {
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("SUCCESS"));
        RespPayCreditBuilder builder = mock(RespPayCreditBuilder.class);
        when(builder.withHead(any(), any())).thenReturn(builder);
        when(builder.withAutoReversalResp(any(), any(), any())).thenReturn(builder);
        when(builder.withTxn(any(), any())).thenReturn(builder);
        when(builder.build()).thenThrow(new MessageBuilderException("bad"));

        try (MockedStatic<RespPayCreditBuilder> mocked = mockStatic(RespPayCreditBuilder.class)) {
            mocked.when(RespPayCreditBuilder::create).thenReturn(builder);
            service().prepareRespPayAutoReversal(data);
        }

        verify(connector, never()).sendRespPayUdir(any());
    }

    private PrepareAndSendRespPayService service() {
        return new PrepareAndSendRespPayService(TestDataFactory.properties(), connector, autoService, inwardUtil,
                updateTranLog);
    }
}
