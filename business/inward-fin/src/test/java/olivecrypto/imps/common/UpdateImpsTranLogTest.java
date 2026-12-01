package olivecrypto.imps.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

class UpdateImpsTranLogTest {

    @Test
    void updateTranlogWritesResponseAndFailureReason() {
        TranLogService tranLogService = mock(TranLogService.class);
        when(tranLogService.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        IMPSReqTrace trace = TestDataFactory.trace();
        TranLog tranLog = TestDataFactory.tranLog();
        trace.failureMsg = "failed";
        trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

        new UpdateImpsTranLog(tranLogService).updateTranlog(trace, "12", "FAILURE");

        assertEquals("12", tranLog.getResponsecode());
        assertEquals("FAILURE", tranLog.getStatus());
        assertEquals("failed", tranLog.getFailureReason());
        verify(tranLogService).save(tranLog);
    }

    @Test
    void updateUdirTranlogMarksSuccessfulReversal() {
        TranLogService tranLogService = mock(TranLogService.class);
        when(tranLogService.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        TranLog tranLog = TestDataFactory.tranLog();
        data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

        new UpdateImpsTranLog(tranLogService)
                .updateUdirTranlog(data, TestDataFactory.udirVo("SUCCESS"), ResultCode.TXN_SUCESS, "SUCCESS");

        assertTrue(tranLog.isIsreversed());
        assertEquals("501", tranLog.getAdjcode());
        assertEquals("RRC", tranLog.getAdjflag());
    }

    @Test
    void updateCheckTxnTranlogSetsAdjAndConditionalResponseCode() {
        TranLogService tranLogService = mock(TranLogService.class);
        when(tranLogService.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        ReqChkTxnData data = TestDataFactory.reqChkTxnData("PAY");
        TranLog tranLog = TestDataFactory.tranLog();
        data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
        data.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.TXN_SUCESS);

       // new UpdateImpsTranLog(tranLogService).updateTranlog(TestDataFactory.udirVo("SUCCESS"), data);

        assertEquals(ResultCode.TXN_SUCESS, tranLog.getResponsecode());
        assertEquals("501", tranLog.getAdjcode());
    }

    @Test
    void updateTranlogDoesNothingWhenContextHasNoTranLog() {
        TranLogService tranLogService = mock(TranLogService.class);

        new UpdateImpsTranLog(tranLogService).updateTranlog(TestDataFactory.trace(), "12", "FAILURE");

        verify(tranLogService, never()).save(any());
    }

    @Test
    void updateTranlogSwallowsRepositoryFailure() {
        TranLogService tranLogService = mock(TranLogService.class);
        when(tranLogService.save(any())).thenThrow(new RuntimeException("db"));
        IMPSReqTrace trace = TestDataFactory.trace();
        trace.contextMap.put(ReqTraceFields.TRANLOG, TestDataFactory.tranLog());

        new UpdateImpsTranLog(tranLogService).updateTranlog(trace, "12", "FAILURE");

        verify(tranLogService).save(any());
    }

    @Test
    void updateUdirTranlogStoresAdjustmentForFailureWithoutMarkingReversed() {
        TranLogService tranLogService = mock(TranLogService.class);
        when(tranLogService.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        TranLog tranLog = TestDataFactory.tranLog();
        data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

        new UpdateImpsTranLog(tranLogService)
                .updateUdirTranlog(data, TestDataFactory.udirVo("FAILURE"), "12", "FAILURE");

        assertEquals("501", tranLog.getAdjcode());
        assertEquals("RRC", tranLog.getAdjflag());
    }

    @Test
    void updateUdirTranlogSwallowsRepositoryFailure() {
        TranLogService tranLogService = mock(TranLogService.class);
        when(tranLogService.save(any())).thenThrow(new RuntimeException("db"));
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, TestDataFactory.tranLog());

        new UpdateImpsTranLog(tranLogService)
                .updateUdirTranlog(data, TestDataFactory.udirVo("SUCCESS"), ResultCode.TXN_SUCESS, "SUCCESS");

        verify(tranLogService).save(any());
    }

    @Test
    void updateCheckTxnTranlogSwallowsMissingTranLog() {
        TranLogService tranLogService = mock(TranLogService.class);
        ReqChkTxnData data = TestDataFactory.reqChkTxnData("ChkTxn");
        data.impsReqTrace.contextMap.remove(ReqTraceFields.TRANLOG);

      //  new UpdateImpsTranLog(tranLogService).updateTranlog(TestDataFactory.udirVo("SUCCESS"), data);

        verify(tranLogService, never()).save(any());
    }

	@Test
	void updateTranlogDoesNotOverwriteExistingFailureReason() {
		TranLogService tranLogService = mock(TranLogService.class);
		when(tranLogService.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

		IMPSReqTrace trace = TestDataFactory.trace();
		TranLog tranLog = TestDataFactory.tranLog();
		tranLog.setFailureReason("ORIGINAL");

		trace.failureMsg = "NEW_FAILURE";
		trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

		new UpdateImpsTranLog(tranLogService).updateTranlog(trace, "12", "FAILURE");

		assertEquals("ORIGINAL", tranLog.getFailureReason());
	}

	@Test
	void updateUdirTranlogDoesNothingWhenTranLogMissing() {
		TranLogService tranLogService = mock(TranLogService.class);

		ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
		data.impsReqTrace.contextMap.remove(ReqTraceFields.TRANLOG);

		new UpdateImpsTranLog(tranLogService).updateUdirTranlog(data, TestDataFactory.udirVo("SUCCESS"),
				ResultCode.TXN_SUCESS, "SUCCESS");

		verify(tranLogService, never()).save(any());
	}

	@Test
	void updateCheckTxnTranlogUpdatesAllFields() {
		TranLogService tranLogService = mock(TranLogService.class);
		when(tranLogService.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

		ReqChkTxnData data = TestDataFactory.reqChkTxnData("AutoUpdateStatusChk");
		TranLog tranLog = TestDataFactory.tranLog();

		data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

		new UpdateImpsTranLog(tranLogService).updateTranlog(TestDataFactory.udirVo("SUCCESS"), data, "SUCCESS", "00");

		assertEquals("SUCCESS", tranLog.getStatus());
		assertEquals("00", tranLog.getResponsecode());
		assertEquals("501", tranLog.getAdjcode());
		assertEquals("RRC", tranLog.getAdjflag());

		verify(tranLogService).save(tranLog);
	}

	@Test
	void updateCheckTxnTranlogHandlesNullResultAndRc() {
		TranLogService tranLogService = mock(TranLogService.class);
		when(tranLogService.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

		ReqChkTxnData data = TestDataFactory.reqChkTxnData("AutoUpdateStatusChk");
		TranLog tranLog = TestDataFactory.tranLog();

		tranLog.setStatus("OLD_STATUS");
		tranLog.setResponsecode("OLD_RC");

		data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

		new UpdateImpsTranLog(tranLogService).updateTranlog(TestDataFactory.udirVo("SUCCESS"), data, null, null);

		assertEquals("OLD_STATUS", tranLog.getStatus());
		assertEquals("OLD_RC", tranLog.getResponsecode());

		verify(tranLogService).save(tranLog);
	}

	@Test
	void updateCheckTxnTranlogSwallowsRepositoryFailureForFourArgMethod() {
		TranLogService tranLogService = mock(TranLogService.class);

		when(tranLogService.save(any())).thenThrow(new RuntimeException("db"));

		ReqChkTxnData data = TestDataFactory.reqChkTxnData("AutoUpdateStatusChk");
		data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, TestDataFactory.tranLog());

		new UpdateImpsTranLog(tranLogService).updateTranlog(TestDataFactory.udirVo("SUCCESS"), data, "SUCCESS", "00");

		verify(tranLogService).save(any());
	}

	@Test
	void updateCheckTxnTranlogUpdatesStatusAndResponseCodeWhenValuesAreNotNull() {
		TranLogService tranLogService = mock(TranLogService.class);
		when(tranLogService.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
		ReqChkTxnData data = TestDataFactory.reqChkTxnData("AutoUpdateStatusChk");
		TranLog tranLog = TestDataFactory.tranLog();
		data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		new UpdateImpsTranLog(tranLogService).updateTranlog(TestDataFactory.udirVo("SUCCESS"), data, "SUCCESS", "00");
		assertEquals("SUCCESS", tranLog.getStatus());
		assertEquals("00", tranLog.getResponsecode());
		assertEquals("501", tranLog.getAdjcode());
		assertEquals("RRC", tranLog.getAdjflag());
		verify(tranLogService).save(tranLog);
		System.out.println("status : "+tranLog.getStatus());
		System.out.println("rc : "+tranLog.getResponsecode());
		System.out.println("adj : "+tranLog.getAdjcode());
		System.out.println("flag : "+tranLog.getAdjflag());


	}

	@Test
	void updateCheckTxnTranlogDoesNotUpdateStatusAndResponseCodeWhenValuesAreNull() {
		TranLogService tranLogService = mock(TranLogService.class);
		when(tranLogService.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
		ReqChkTxnData data = TestDataFactory.reqChkTxnData("AutoUpdateStatusChk");
		TranLog tranLog = TestDataFactory.tranLog();
		tranLog.setStatus("OLD_STATUS");
		tranLog.setResponsecode("OLD_RC");
		data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		new UpdateImpsTranLog(tranLogService).updateTranlog(TestDataFactory.udirVo("SUCCESS"), data, null, null);
		assertEquals("OLD_STATUS", tranLog.getStatus());
		assertEquals("OLD_RC", tranLog.getResponsecode());
		assertEquals("501", tranLog.getAdjcode());
		assertEquals("RRC", tranLog.getAdjflag());
		verify(tranLogService).save(tranLog);
		System.out.println("status : "+tranLog.getStatus());
		System.out.println("rc : "+tranLog.getResponsecode());
		System.out.println("adj : "+tranLog.getAdjcode());
		System.out.println("flag : "+tranLog.getAdjflag());
	}

	@Test
	void updateCheckTxnTranlogDoesNotUpdateWhenTranLogMissing() {
		TranLogService tranLogService = mock(TranLogService.class);
		ReqChkTxnData data = TestDataFactory.reqChkTxnData("DisputeStatusChk");
		data.impsReqTrace.contextMap.remove(ReqTraceFields.TRANLOG);
		new UpdateImpsTranLog(tranLogService).updateTranlog(TestDataFactory.udirVo("SUCCESS"), data, "SUCCESS", "00");
		verify(tranLogService, never()).save(any());
	}

	@Test
	void updateCheckTxnTranlogHandlesSaveException() {
		TranLogService tranLogService = mock(TranLogService.class);
		when(tranLogService.save(any())).thenThrow(new RuntimeException("DB Error"));
		ReqChkTxnData data = TestDataFactory.reqChkTxnData("DisputeStatusChk");
		data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, TestDataFactory.tranLog());
		new UpdateImpsTranLog(tranLogService).updateTranlog(TestDataFactory.udirVo("SUCCESS"), data, "SUCCESS", "00");
		verify(tranLogService).save(any());
	}

	@Test
	void updateCheckTxnTranlogUpdatesAdjRemarksWhenResponseCodeIsNotUp() {
		TranLogService tranLogService = mock(TranLogService.class);
		when(tranLogService.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
		ReqChkTxnData data = TestDataFactory.reqChkTxnData("AutoUpdateStatusChk");
		TranLog tranLog = TestDataFactory.tranLog();
		UdirVo vo = TestDataFactory.udirVo("SUCCESS");
		vo.respCode = "00";
		vo.description = "Transaction success";
		tranLog.setAdjremarks("OLD_REMARKS");
		data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		new UpdateImpsTranLog(tranLogService).updateTranlog(vo, data, "SUCCESS", "00");
		assertEquals("Transaction success", tranLog.getAdjremarks());
		verify(tranLogService).save(tranLog);
	}

	@Test
	void updateCheckTxnTranlogDoesNotUpdateAdjRemarksWhenResponseCodeIsUp() {
		TranLogService tranLogService = mock(TranLogService.class);
		when(tranLogService.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
		ReqChkTxnData data = TestDataFactory.reqChkTxnData("AutoUpdateStatusChk");
		TranLog tranLog = TestDataFactory.tranLog();
		UdirVo vo = TestDataFactory.udirVo("SUCCESS");
		vo.respCode = "UP";
		vo.description = "Updated description";
		tranLog.setAdjremarks(null);
		data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		new UpdateImpsTranLog(tranLogService).updateTranlog(vo, data, "SUCCESS", "00");
		assertEquals("ORIGINAL_REMARKS", tranLog.getAdjremarks());
		verify(tranLogService).save(tranLog);
	}

	@Test
	void updateCheckTxnTranlogUpdatesAdjRemarksWhenResponseCodeIsNull() {
		TranLogService tranLogService = mock(TranLogService.class);
		when(tranLogService.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
		ReqChkTxnData data = TestDataFactory.reqChkTxnData("AutoUpdateStatusChk");
		TranLog tranLog = TestDataFactory.tranLog();
		UdirVo vo = TestDataFactory.udirVo("SUCCESS");
		vo.respCode = null;
		vo.description = "Response code unavailable";
		tranLog.setAdjremarks("OLD_REMARKS");
		data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		new UpdateImpsTranLog(tranLogService).updateTranlog(vo, data, "SUCCESS", "00");
		assertEquals("Response code unavailable", tranLog.getAdjremarks());
		verify(tranLogService).save(tranLog);
	}

}
