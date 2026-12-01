package olivecrypto.imps.reqchktxn;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.common.CreateTranLogAutoService;
import olivecrypto.imps.common.InwardUtil;
import olivecrypto.imps.common.TestDataFactory;
import olivecrypto.imps.common.UpdateImpsTranLog;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.connector.ImpsConnector;
import olivecrypto.imps.dao.service.TranLogAutoService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.domain.TranLogAuto;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.PayConstant;
import olivecrypto.imps.msg.ResultType;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class PrepareAndSendRespChkTxnServiceTest {

    @Mock private ImpsConnector connector;
    @Mock private UpdateImpsTranLog updateTranLog;
    @Mock private TranLogService tranLogService;
    @Mock private CreateTranLogAutoService autoService;
    @Mock private TranLogAutoService logAutoService;
    @Mock private ImpsProperties impsProperties;
    @Mock private InwardUtil inwardUtil;

    private PrepareAndSendRespChkTxnService service;

    private ReqChkTxnData data;

    @BeforeEach
    void setup() {

        lenient().when(impsProperties.bankCode()).thenReturn("UBI");
        lenient().when(impsProperties.orgId()).thenReturn("109026");

        service = new PrepareAndSendRespChkTxnService(
                connector, impsProperties, updateTranLog,
                tranLogService, autoService, logAutoService,inwardUtil);

        data = TestDataFactory.reqChkTxnData("PAY");
        data.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.TXN_SUCESS);

        ReflectionTestUtils.setField(service, "udirdisputediasable", false);

        lenient().when(connector.sendRespChkTxn(any())).thenReturn(new Ack());
    }

    @Test
    void testPrepareRespChkTxn() {
        service.prepareRespChkTxn(data);
        verify(connector).sendRespChkTxn(any());
    }

    @Test
    void prepareRespChkTxnSkipsSendForIssuerInoperative() {
        data.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.ISSUER_INOPERATIVE);

        service.prepareRespChkTxn(data);

        verify(connector, never()).sendRespChkTxn(any());
    }

    @Test
    void prepareRespChkTxnLogsBuilderFailure() throws Exception {
        RespChkTxnBuilder builder = mock(RespChkTxnBuilder.class);
        when(builder.withHead(any(), any())).thenReturn(builder);
        when(builder.withResp(any(), any())).thenReturn(builder);
        when(builder.withTxn(any())).thenReturn(builder);
        when(builder.build()).thenThrow(new MessageBuilderException("bad"));

        try (MockedStatic<RespChkTxnBuilder> mocked = mockStatic(RespChkTxnBuilder.class)) {
            mocked.when(RespChkTxnBuilder::create).thenReturn(builder);
            service.prepareRespChkTxn(data);
        }

        verify(connector, never()).sendRespChkTxn(any());
    }

    @Test
    void prepareUdirRespChkTxnReturnsWhenDisabled() {
        ReflectionTestUtils.setField(service, "udirdisputediasable", true);
        data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("SUCCESS"));

        service.prepareUdirRespChkTxn(data);

        verify(connector, never()).sendRespChkTxn(any());
    }

    @Test
    void prepareUdirRespChkTxnSendsWhenEnabled() {
        data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("SUCCESS"));

        service.prepareUdirRespChkTxn(data);

        verify(autoService).updateUdirReqInTranLogAuto(any(), any());
        verify(updateTranLog).updateTranlog(any(), any(),any());
        verify(connector).sendRespChkTxn(any());
    }

    @Test
    void prepareUdirRespChkTxnSkipsSendForIssuerInoperative() {
        data.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.ISSUER_INOPERATIVE);
        data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("FAILURE"));

        service.prepareUdirRespChkTxn(data);

        verify(connector, never()).sendRespChkTxn(any());
    }

    @Test
    void prepareUdirRespChkTxnLogsBuilderFailure() throws Exception {
        data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("SUCCESS"));
        RespChkTxnBuilder builder = mock(RespChkTxnBuilder.class);
        when(builder.withHead(any(), any())).thenReturn(builder);
        when(builder.withUdirResp(any(), any(), any())).thenReturn(builder);
        when(builder.withTxn(any())).thenReturn(builder);
        when(builder.build()).thenThrow(new MessageBuilderException("bad"));

        try (MockedStatic<RespChkTxnBuilder> mocked = mockStatic(RespChkTxnBuilder.class)) {
            mocked.when(RespChkTxnBuilder::create).thenReturn(builder);
            service.prepareUdirRespChkTxn(data);
        }

        verify(connector, never()).sendRespChkTxn(any());
    }

    @Test
    void prepareUdirTxnDisputeRespChkTxnSavesAutoLogAndSends() {
        ReqChkTxnData disputeData = TestDataFactory.reqChkTxnData(PayConstant.DISPUTE.name());
        disputeData.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("SUCCESS"));
        disputeData.impsReqTrace.contextMap.put("TRANLOG_AUTO", new TranLogAuto());
        when(connector.send(any(olivecrypto.imps.udir.RespChkTxn.class))).thenReturn(new olivecrypto.imps.udir.Ack());

        service.prepareUdirTxnDisputeRespChkTxn(disputeData);

        verify(logAutoService).save(any(TranLogAuto.class));
        verify(connector).send(any(olivecrypto.imps.udir.RespChkTxn.class));
    }

    @Test
    void prepareUdirTxnDisputeRespChkTxnContinuesWhenAutoLogUpdateFails() {
        ReqChkTxnData disputeData = TestDataFactory.reqChkTxnData(PayConstant.DISPUTE.name());
        disputeData.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("SUCCESS"));
        when(connector.send(any(olivecrypto.imps.udir.RespChkTxn.class))).thenReturn(null);

        service.prepareUdirTxnDisputeRespChkTxn(disputeData);

        verify(logAutoService, never()).save(any(TranLogAuto.class));
        verify(connector).send(any(olivecrypto.imps.udir.RespChkTxn.class));
    }

    @Test
    void prepareUdirTxnDisputeRespChkTxnLogsBuilderFailure() throws Exception {
        ReqChkTxnData disputeData = TestDataFactory.reqChkTxnData(PayConstant.DISPUTE.name());
        disputeData.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("SUCCESS"));
        RespChkTxnBuilderDispute builder = mock(RespChkTxnBuilderDispute.class);
        when(builder.withHead(any(), any())).thenReturn(builder);
        when(builder.withResp(any(), any())).thenReturn(builder);
        when(builder.withTxn(any())).thenReturn(builder);
        when(builder.build()).thenThrow(new MessageBuilderException("bad"));

        try (MockedStatic<RespChkTxnBuilderDispute> mocked = mockStatic(RespChkTxnBuilderDispute.class)) {
            mocked.when(RespChkTxnBuilderDispute::create).thenReturn(builder);
            service.prepareUdirTxnDisputeRespChkTxn(disputeData);
        }

        verify(connector, never()).send(any(olivecrypto.imps.udir.RespChkTxn.class));
    }

    @Test
    void prepareUdirTxnDisputeRespChkTxnSkipsSendForIssuerInoperative() {
        ReqChkTxnData disputeData = TestDataFactory.reqChkTxnData(PayConstant.DISPUTE.name());
        disputeData.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.ISSUER_INOPERATIVE);
        disputeData.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("FAILURE"));

        service.prepareUdirTxnDisputeRespChkTxn(disputeData);

        verify(connector, never()).send(any(olivecrypto.imps.udir.RespChkTxn.class));
    }
    
	@Test
	void prepareUdirRespChkTxnConverts52RcTo12AndUpdatesFailureStatus() {
		data.impsReqTrace.contextMap.put(ReqTraceFields.RC, "52");
		data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("FAILURE"));
		service.prepareUdirRespChkTxn(data);
		ArgumentCaptor<String> rcCaptor = ArgumentCaptor.forClass(String.class);
		verify(updateTranLog).updateTranlog(any(), any(), org.mockito.ArgumentMatchers.eq(ResultType.FAILURE.name()),
				rcCaptor.capture());
		assertEquals("12", rcCaptor.getValue());
		verify(connector).sendRespChkTxn(any());
	}

	@Test
	void prepareUdirRespChkTxnInvalidMasCallsM1To12RcConversion() {
		data.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.INVALID_MAS);
		data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("FAILURE"));
		when(inwardUtil.m1To12RcChanges(any(), any(), any())).thenReturn("12");
		service.prepareUdirRespChkTxn(data);
		verify(inwardUtil).m1To12RcChanges(any(), any(), org.mockito.ArgumentMatchers.eq(ResultCode.INVALID_MAS));
		ArgumentCaptor<String> rcCaptor = ArgumentCaptor.forClass(String.class);
		verify(updateTranLog).updateTranlog(any(), any(), org.mockito.ArgumentMatchers.eq(ResultType.FAILURE.name()),
				rcCaptor.capture());
		System.out.println("Converted RC : " + rcCaptor.getValue());
		assertEquals("12", rcCaptor.getValue());
	}

	@Test
	void prepareUdirRespChkTxnTimeoutRcUpdatesNullTranlogResult() {
		data.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.TIMEOUT);
		data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("FAILURE"));
		service.prepareUdirRespChkTxn(data);
		ArgumentCaptor<String> resultCaptor = ArgumentCaptor.forClass(String.class);
		ArgumentCaptor<String> rcCaptor = ArgumentCaptor.forClass(String.class);
		verify(updateTranLog).updateTranlog(any(), any(), resultCaptor.capture(), rcCaptor.capture());
		System.out.println("Timeout RC : " + rcCaptor.getValue());
		System.out.println("Tranlog Result : " + resultCaptor.getValue());
		assertEquals(ResultCode.TIMEOUT, rcCaptor.getValue());
		assertNull(resultCaptor.getValue());
		verify(connector).sendRespChkTxn(any());
	}

	@Test
	void prepareUdirRespChkTxnApprovedRcUpdatesSuccessStatus() {
		data.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.APPROVED);
		data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("SUCCESS"));
		service.prepareUdirRespChkTxn(data);
		ArgumentCaptor<String> resultCaptor = ArgumentCaptor.forClass(String.class);
		ArgumentCaptor<String> rcCaptor = ArgumentCaptor.forClass(String.class);
		verify(updateTranLog).updateTranlog(any(), any(), resultCaptor.capture(), rcCaptor.capture());
		System.out.println("RC : " + rcCaptor.getValue());
		System.out.println("Tranlog Result : " + resultCaptor.getValue());
		assertEquals(ResultCode.APPROVED, rcCaptor.getValue());
		assertEquals(ReqTraceFields.SUCCESS, resultCaptor.getValue());
		verify(connector).sendRespChkTxn(any());
	}

	@Test
	void prepareUdirRespChkTxnNullRcUpdatesNullTranlogResult() {
		data.impsReqTrace.contextMap.put(ReqTraceFields.RC, null);
		data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("FAILURE"));
		service.prepareUdirRespChkTxn(data);
		ArgumentCaptor<String> resultCaptor = ArgumentCaptor.forClass(String.class);
		ArgumentCaptor<String> rcCaptor = ArgumentCaptor.forClass(String.class);
		verify(updateTranLog).updateTranlog(any(), any(), resultCaptor.capture(), rcCaptor.capture());
		System.out.println("RC : " + rcCaptor.getValue());
		System.out.println("Tranlog Result : " + resultCaptor.getValue());
		assertNull(rcCaptor.getValue());
		assertNull(resultCaptor.getValue());
	}
}
