package olivecrypto.imps.common;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.util.ReqTraceFields;

class CreateIMPSTranLogServiceTest {

    @Test
    void storeInTranLogPersistsPopulatedP2ATranLog() throws Exception {
        TranLogService tranLogService = mock(TranLogService.class);
        InwardUtil inwardUtil = mock(InwardUtil.class);
        when(inwardUtil.getServerIpPort()).thenReturn("10.0.0.1:9090");
        when(tranLogService.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        data.payee.mmid = null;

        new CreateIMPSTranLogService(tranLogService, mock(PrepareAndSendRespPayService.class), inwardUtil)
                .storeInTranLog(data);

        TranLog saved = (TranLog) data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
        assertEquals("48", saved.getTrantype());
        assertEquals("P2AI", saved.getTraninfo());
        assertEquals("10.0.0.1:9090", saved.getSourceIp());
        assertEquals(10000, saved.getAmount());
        verify(tranLogService).save(any(TranLog.class));
    }

    @Test
    void storeInTranLogPersistsP2PTranLog() throws Exception {
        TranLogService tranLogService = mock(TranLogService.class);
        InwardUtil inwardUtil = mock(InwardUtil.class);
        when(tranLogService.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        ReqPayData data = TestDataFactory.reqPayData("MOBILE");

        new CreateIMPSTranLogService(tranLogService, mock(PrepareAndSendRespPayService.class), inwardUtil)
                .storeInTranLog(data);

        TranLog saved = (TranLog) data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
        assertEquals("45", saved.getTrantype());
        assertEquals("P2PI", saved.getTraninfo());
        assertSame(saved, data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG));
    }

    @Test
    void storeInTranLogSwallowsRepositoryFailure() {
        TranLogService tranLogService = mock(TranLogService.class);
        when(tranLogService.save(any())).thenThrow(new RuntimeException("db"));

        assertDoesNotThrow(() -> new CreateIMPSTranLogService(
                tranLogService, mock(PrepareAndSendRespPayService.class), mock(InwardUtil.class))
                .storeInTranLog(TestDataFactory.reqPayData("ACCOUNT")));
    }

    @Test
    void storeInTranLogHandlesPayerIdentityWithoutIfscAndBlankDeviceFields() throws Exception {
        TranLogService tranLogService = mock(TranLogService.class);
        when(tranLogService.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        data.payer.identityId = "1234567890";
        data.payer.mobnum = null;
        data.payer.device.cardAccTrId = "";
        data.payer.device.cardAccIdCode = "";
        data.payer.device.type = "";

        new CreateIMPSTranLogService(tranLogService, mock(PrepareAndSendRespPayService.class), mock(InwardUtil.class))
                .storeInTranLog(data);

        TranLog saved = (TranLog) data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
        assertEquals("1234567890", saved.getRemittoraccountnumber());
        assertEquals("9999999999", saved.getRemittorMobileNumber());
    }

    @Test
    void storeInTranLogContinuesWhenNestedSectionsThrow() {
        TranLogService tranLogService = mock(TranLogService.class);
        when(tranLogService.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        data.head = null;
        data.txn = null;
        data.payee.amountValue = "not-a-number";
        data.payer = null;

        assertDoesNotThrow(() -> new CreateIMPSTranLogService(
                tranLogService, mock(PrepareAndSendRespPayService.class), mock(InwardUtil.class))
                .storeInTranLog(data));

        verify(tranLogService).save(any(TranLog.class));
    }

	@Test
	void createNewTranLogCreatesP2ATranLog() {
		TranLogService tranLogService = mock(TranLogService.class);
		InwardUtil inwardUtil = mock(InwardUtil.class);

		when(inwardUtil.getServerIpPort()).thenReturn("10.0.0.1:9090");

		CreateIMPSTranLogService service = new CreateIMPSTranLogService(tranLogService,
				mock(PrepareAndSendRespPayService.class), inwardUtil);

		ReqChkTxnData req = TestDataFactory.reqChkTxnData("ACCOUNT");
		req.getPayee().setMmid(null);

		TranLog result = service.createNewTranLog(req);

		assertEquals("48", result.getTrantype());
		assertEquals("P2AI", result.getTraninfo());
		assertEquals(req.getPayee().getAcnum(), result.getBeneaccountnumber());
		assertEquals(req.getPayee().getAcnum(), result.getCreditaccountnumber());
		assertEquals("10.0.0.1:9090", result.getSourceIp());
		assertEquals(ReqTraceFields.PENDING, result.getStatus());
	}

	@Test
	void createNewTranLogCreatesP2PTranLog() {
		TranLogService tranLogService = mock(TranLogService.class);
		InwardUtil inwardUtil = mock(InwardUtil.class);

		CreateIMPSTranLogService service = new CreateIMPSTranLogService(tranLogService,
				mock(PrepareAndSendRespPayService.class), inwardUtil);

		ReqChkTxnData req = TestDataFactory.reqChkTxnData("MOBILE");

		TranLog result = service.createNewTranLog(req);

		assertEquals("45", result.getTrantype());
		assertEquals("P2PI", result.getTraninfo());
		assertEquals(req.getPayee().getMmid(), result.getBenemmid());
		assertEquals(req.getPayee().getMobileNum(), result.getBeneMobileNumber());
	}

	@Test
	void createNewTranLogHandlesExceptionAndReturnsTranLog() {
		TranLogService tranLogService = mock(TranLogService.class);

		CreateIMPSTranLogService service = new CreateIMPSTranLogService(tranLogService,
				mock(PrepareAndSendRespPayService.class), mock(InwardUtil.class));

		ReqChkTxnData req = TestDataFactory.reqChkTxnData("ACCOUNT");

		req.getPayee().amountValue = "INVALID_AMOUNT";

		TranLog result = service.createNewTranLog(req);

		assertNotNull(result);
	}
}
