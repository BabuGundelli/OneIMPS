package olivecrypto.imps.meta.resp.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.APITraceLogService;
import olivecrypto.imps.dao.service.ImpsErrorCodeService;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.data.RespTypeValAddrData;
import olivecrypto.imps.data.RespValAddData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.domain.APITraceLog;
import olivecrypto.imps.domain.ImpsErrorCode;
import olivecrypto.imps.domain.NameEnqTranlog;
import olivecrypto.imps.msg.ResultType;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2P.P2PResponse;

@ExtendWith(MockitoExtension.class)
class ChannelResponseServiceTest {

    @Mock
    private ImpsErrorCodeService errorCodeService;

    @Mock
    private APITraceLogService apiTraceLogService;

    @Mock
    private ChannelConnector channelConnector;

    @InjectMocks
    private ChannelResponseService service;
    
    private APITraceLog apiTraceLog;
    private NameEnqTranlog tranlog;
    private RespValAddData resp;
    @Mock
    ResultCodeService resultCodeService;

    @BeforeEach
    void setup() {
        apiTraceLog = new APITraceLog();
        apiTraceLog.setServeripport("127.0.0.1:8080");

        tranlog = new NameEnqTranlog();
        java.sql.Timestamp ts = mock(java.sql.Timestamp.class);
        when(ts.toString()).thenReturn("2026-03-18 15:27:02");

        tranlog.setTxnDate(ts);
        tranlog.setRequestId("REQ123");
        tranlog.setRemittorName("John");
        tranlog.setBeneName("Doe");

        resp = new RespValAddData();
        resp.impsReqTrace = new IMPSReqTrace("TXN1", "API");

        // Mock txn inside resp
        Txn txn = mock(Txn.class);
        lenient().when(txn.getId()).thenReturn("TXN1");
        when(txn.getCustRef()).thenReturn("RRN123");
        resp.txn = txn;
        ReflectionTestUtils.setField(service, "resultCodeService", resultCodeService);
        // Mock resp object inside resp
        RespTypeValAddrData innerResp = mock(RespTypeValAddrData.class);
        lenient().when(innerResp.getErrCode()).thenReturn("ERR1");
        resp.setResp(innerResp);
        olivecrypto.imps.domain.ResultCode code = new olivecrypto.imps.domain.ResultCode();
        code.setDescription("failed");
        when(resultCodeService.findResultCode(anyString())).thenReturn(code);
    }

    // =========================
    //  P2A SUCCESS
    // =========================
    @Test
    void testPublishNamingEnquiryResponse_P2A_Success() {

        tranlog.setTranInfo("P2AO");

        when(resp.getResp().getResult()).thenReturn(ResultType.SUCCESS);

        service.publishNamingEnquiryResponse(apiTraceLog, tranlog, resp, true, null);

        verify(apiTraceLogService).save(any());
        verify(channelConnector).postRequest(contains("P2ARespValAdd"), any(P2AResponse.class));
    }

    // =========================
    //  P2A FAILURE
    // =========================
    @Test
    void testPublishNamingEnquiryResponse_P2A_Failure() {

        tranlog.setTranInfo("P2AO");

        when(resp.getResp().getResult()).thenReturn(ResultType.FAILURE);

        ImpsErrorCode error = new ImpsErrorCode();
        error.setChannelRc("05");

        when(errorCodeService.findByNpciRc(anyString())).thenReturn(error);

        service.publishNamingEnquiryResponse(apiTraceLog, tranlog, resp, true, null);

        verify(channelConnector).postRequest(anyString(), any(P2AResponse.class));
    }

    // =========================
    //  P2P SUCCESS
    // =========================
    @Test
    void testPublishNamingEnquiryResponse_P2P_Success() {

        tranlog.setTranInfo("P2PO");

        lenient().when(resp.getResp().getResult()).thenReturn(ResultType.SUCCESS);

        service.publishNamingEnquiryResponse(apiTraceLog, tranlog, resp, true, null);

        verify(apiTraceLogService).save(any());
        verify(channelConnector).postRequest(contains("P2PRespValAdd"), any(P2PResponse.class));
    }

    // =========================
    //  P2P FAILURE (errCode null fallback)
    // =========================
    @Test
    void testPublishNamingEnquiryResponse_P2P_Failure_WithFallback() {

        tranlog.setTranInfo("P2PO");

        when(resp.getResp().getResult()).thenReturn(ResultType.FAILURE);

        ImpsErrorCode error = new ImpsErrorCode();
        error.setChannelRc("12");

        when(errorCodeService.findByNpciRc(anyString())).thenReturn(error);

        service.publishNamingEnquiryResponse(apiTraceLog, tranlog, resp, true, null);

        verify(channelConnector).postRequest(anyString(), any(P2PResponse.class));
    }

    // =========================
    //  txnBefore5Mins = false
    // =========================
    @Test
    void testPublishNamingEnquiryResponse_TransactionTooOld() {

        tranlog.setTranInfo("P2AO");

        service.publishNamingEnquiryResponse(apiTraceLog, tranlog, resp, false, null);

        verify(channelConnector, never()).postRequest(anyString(), any());
    }

    // =========================
    //  Invalid TranInfo
    // =========================
    @Test
    void testPublishNamingEnquiryResponse_InvalidTranInfo() {

        tranlog.setTranInfo("UNKNOWN");

        service.publishNamingEnquiryResponse(apiTraceLog, tranlog, resp, true, null);

        verify(channelConnector, never()).postRequest(anyString(), any());
    }
    @Test
    void testPublishNamingEnquiryResponse_P2A_Success_ResultCodeNull() {

        tranlog.setTranInfo("P2AO");

        when(resp.getResp().getResult()).thenReturn(ResultType.SUCCESS);

        when(resultCodeService.findResultCode(anyString())).thenReturn(null);

        service.publishNamingEnquiryResponse(apiTraceLog, tranlog, resp, true, null);

        verify(channelConnector).postRequest(anyString(), any(P2AResponse.class));
    }
    
    @Test
    void testPublishNamingEnquiryResponse_P2A_Failure_ResultCodeNull() {

        tranlog.setTranInfo("P2AO");

        when(resp.getResp().getResult()).thenReturn(ResultType.FAILURE);

        // Force null from both services
        when(errorCodeService.findByNpciRc(anyString())).thenReturn(null);
        when(resultCodeService.findResultCode(anyString())).thenReturn(null);

        service.publishNamingEnquiryResponse(apiTraceLog, tranlog, resp, true, null);

        verify(channelConnector).postRequest(anyString(), any(P2AResponse.class));
    }
    @Test
    void testPublishNamingEnquiryResponse_P2A_ElseBranch() {

        tranlog.setTranInfo("P2AO");

        // Any other enum value (VERY IMPORTANT)
        when(resp.getResp().getResult()).thenReturn(ResultType.DEEMED);

        service.publishNamingEnquiryResponse(apiTraceLog, tranlog, resp, true, null);

        verify(channelConnector).postRequest(anyString(), any(P2AResponse.class));
    }
}