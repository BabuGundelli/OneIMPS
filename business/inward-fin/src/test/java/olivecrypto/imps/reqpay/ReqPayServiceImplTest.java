package olivecrypto.imps.reqpay;

import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.common.CreateIMPSTranLogService;
import olivecrypto.imps.common.CreateTranLogAutoService;
import olivecrypto.imps.common.ParameterCheckService;
import olivecrypto.imps.common.TestDataFactory;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.msg.TxnSubType;

class ReqPayServiceImplTest {

    private final CreateIMPSTranLogService tranLogService = mock(CreateIMPSTranLogService.class);
    private final FirPaymentService firPaymentService = mock(FirPaymentService.class);
    private final UdirReversalService udirReversalService = mock(UdirReversalService.class);
    private final P2APaymentService p2aPaymentService = mock(P2APaymentService.class);
    private final CreateTranLogAutoService autoService = mock(CreateTranLogAutoService.class);
    private final P2PPaymentService p2pPaymentService = mock(P2PPaymentService.class);
    private final PrepareAndSendRespPayService responseService = mock(PrepareAndSendRespPayService.class);
    private final DuplicateTransactionCheck duplicateCheck = mock(DuplicateTransactionCheck.class);
    private final ParameterCheckService parameterCheck = mock(ParameterCheckService.class);

    @Test
    void processReqPayRoutesAccountPaymentToP2A() throws Exception {
        ReqPayData data = TestDataFactory.reqPayData(AddressType.ACCOUNT.name());

        service().processReqPay(data);

        verify(duplicateCheck).checkDuplicateTxn(data);
        verify(tranLogService).storeInTranLog(data);
        verify(parameterCheck).ifscCheck(data);
        verify(p2aPaymentService).processP2APayment(data);
    }

    @Test
    void processReqPayRoutesMobilePaymentToP2P() throws Exception {
        ReqPayData data = TestDataFactory.reqPayData(AddressType.MOBILE.name());

        service().processReqPay(data);

        verify(parameterCheck).mmidCheck(data);
        verify(p2pPaymentService).processP2PPayment(data);
    }

    @Test
    void processReqPayRoutesFirByInitiationMode() throws Exception {
        ReqPayData data = TestDataFactory.reqPayData(AddressType.ACCOUNT.name());
        data.txn.initiationMode = "12";

        service().processReqPay(data);

        verify(firPaymentService).processFirTransaction(data);
        verifyNoInteractions(p2aPaymentService, p2pPaymentService);
    }

    @Test
    void processReqPaySendsFailureResponseForBusinessException() throws Exception {
        ReqPayData data = TestDataFactory.reqPayData(AddressType.ACCOUNT.name());
        doThrow(new IMPSException("91", "duplicate")).when(duplicateCheck).checkDuplicateTxn(data);

        service().processReqPay(data);

        verify(responseService).prepareRespPay(data);
    }

    @Test
    void disabledDrReversalReturnsWithoutCallingPaymentRails() {
        ReqPayData data = TestDataFactory.reqPayData(AddressType.ACCOUNT.name());
        data.txn.subType = TxnSubType.DR_REVERSAL.name();

        service().processReqPay(data);

        verifyNoInteractions(firPaymentService, p2aPaymentService, p2pPaymentService, responseService);
    }

    @Test
    void enabledDrReversalLogsAutoRecordAndRoutesToUdirReversal() {
        ReqPayData data = TestDataFactory.reqPayData(AddressType.ACCOUNT.name());
        data.txn.subType = TxnSubType.DR_REVERSAL.name();
        ReqPayServiceImpl service = service();
        ReflectionTestUtils.setField(service, "drReversalEnable", true);

        service.processReqPay(data);

        verify(autoService).logUdirReqInTranLogAuto(data.txn, data.amountInPaisa, data.impsReqTrace);
        verify(udirReversalService).processUdirReqPayReversal(data);
    }

    @Test
    void processReqPaySwallowsUnexpectedExceptionAndStops() throws Exception {
        ReqPayData data = TestDataFactory.reqPayData(AddressType.ACCOUNT.name());
        doThrow(new RuntimeException("boom")).when(tranLogService).storeInTranLog(data);

        service().processReqPay(data);

        verify(responseService, org.mockito.Mockito.never()).prepareRespPay(data);
        verifyNoInteractions(p2aPaymentService, p2pPaymentService, firPaymentService);
    }

    private ReqPayServiceImpl service() {
        return new ReqPayServiceImpl(tranLogService, firPaymentService, udirReversalService, p2aPaymentService,
                autoService, p2pPaymentService, responseService, duplicateCheck, parameterCheck);
    }
}
