package olivecrypto.imps.meta.resp.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;

import olivecrypto.imps.benenamelookup.*;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.dao.service.APITraceLogService;
import olivecrypto.imps.domain.APITraceLog;
import olivecrypto.imps.p2A.*;
import olivecrypto.imps.p2Fir.P2AFirEnquiryRequest;
import olivecrypto.imps.p2Fir.P2FirResponse;
import olivecrypto.imps.p2P.*;
import olivecrypto.imps.util.ReqTraceFields;
import reactor.core.publisher.Mono;

@ExtendWith(MockitoExtension.class)
class ChannelConnectorTest {

    @Mock
    private ImpsProperties impsProperties;

    @Mock
    private APITraceLogService apiTraceLogService;

    @Mock
    private WebClient webClient;

    @InjectMocks
    private ChannelConnector channelConnector;

    // WebClient chain mocks
    @Mock private WebClient.RequestBodyUriSpec uriSpec;
    @Mock private WebClient.RequestBodySpec bodySpec;
    @SuppressWarnings("rawtypes")
    @Mock private WebClient.RequestHeadersSpec headersSpec;
    @Mock private WebClient.ResponseSpec responseSpec;

    @BeforeEach
    void setup() {
        // Mock WebClient chain
        lenient().when(webClient.post()).thenReturn(uriSpec);
        lenient().when(uriSpec.uri(anyString())).thenReturn(bodySpec);
        lenient().when(bodySpec.contentType(MediaType.APPLICATION_JSON)).thenReturn(bodySpec);
        lenient().when(bodySpec.accept(MediaType.APPLICATION_JSON)).thenReturn(bodySpec);
        lenient().when(bodySpec.body(any())).thenReturn(headersSpec);
        lenient().when(headersSpec.retrieve()).thenReturn(responseSpec);
        lenient().when(responseSpec.bodyToMono(String.class)).thenReturn(Mono.just("SUCCESS"));
    }

    // =========================
    //  postRequest SUCCESS
    // =========================
    @Test
    void testPostRequest_Success() {
        String response = channelConnector.postRequest("http://test", "req");

        assertEquals("SUCCESS", response);
    }

    // =========================
    //  postRequest EXCEPTION
    // =========================
    @Test
    void testPostRequest_Exception() {
        when(webClient.post()).thenThrow(new RuntimeException("error"));

        String response = channelConnector.postRequest("http://fail", "req");

        assertNull(response);
    }

    // =========================
    //  getHostAndUpdateApiTraceLog FOUND
    // =========================
    @Test
    void testGetHostAndUpdateApiTraceLog_Found() {
        APITraceLog log = new APITraceLog();
        log.setServeripport("127.0.0.1:8080");

        when(apiTraceLogService.findByApinameAndTxnidAndTxndate(anyList(), anyString(), any()))
                .thenReturn(List.of(log));


        String host = channelConnectorTestHelper_getHost("SUCCESS", "TXN1", "00", "API");

        assertEquals("127.0.0.1:8080", host);
        verify(apiTraceLogService).save(any());
    }

    // helper to call via public flow
    private String channelConnectorTestHelper_getHost(String result, String txn, String rc, String api) {
        APITraceLog log = new APITraceLog();
        log.setServeripport("127.0.0.1:8080");

        when(apiTraceLogService.findByApinameAndTxnidAndTxndate(anyList(), anyString(), any()))
                .thenReturn(List.of(log));

        P2AEnquiryRequest req = new P2AEnquiryRequest();
        req.reqTrace = new IMPSReqTrace(txn, api);
        req.reqTrace.contextMap.put(ReqTraceFields.TXNDATE, "01012025101010");

        P2AResponse resp = new P2AResponse();
        resp.setTxnId(txn);
        resp.setResult(result);
        resp.setRc(rc);

        return channelConnector.sendP2AEnquiryResponse(req, resp);
    }

    // =========================
    //  getHostAndUpdateApiTraceLog NOT FOUND
    // =========================
    @Test
    void testGetHostAndUpdateApiTraceLog_NotFound() {
        when(apiTraceLogService.findByApinameAndTxnidAndTxndate(anyList(), anyString(), any()))
                .thenReturn(Collections.emptyList());

        P2AEnquiryRequest req = new P2AEnquiryRequest();
        req.reqTrace = new IMPSReqTrace("TXN", "API");
        req.reqTrace.contextMap.put(ReqTraceFields.TXNDATE, "01012025101010");

        P2AResponse resp = new P2AResponse();
        resp.setTxnId("TXN");

        String result = channelConnector.sendP2AEnquiryResponse(req, resp);

        assertNull(result);
    }

    // =========================
    //  sendP2AValAddResponse
    // =========================
    @Test
    void testSendP2AValAddResponse() {
        APITraceLog log = new APITraceLog();
        log.setServeripport("127.0.0.1:8080");

        when(apiTraceLogService.findByApinameAndTxnidAndTxndate(anyList(), anyString(), any()))
                .thenReturn(List.of(log));

        P2ANamingInquiryRequest req = new P2ANamingInquiryRequest();
        req.reqTrace = new IMPSReqTrace("TXN", "API");
        req.reqTrace.contextMap.put(ReqTraceFields.TXNDATE, "01012025101010");

        P2AResponse resp = new P2AResponse();
        resp.setTxnId("TXN");
        resp.setResult("SUCCESS");
        resp.setRc("00");

        String result = channelConnector.sendP2AValAddResponse(req, resp);

        assertEquals("SUCCESS", result);
    }

    // =========================
    //  sendP2PValAddResponse
    // =========================
    @Test
    void testSendP2PValAddResponse() {
        APITraceLog log = new APITraceLog();
        log.setServeripport("127.0.0.1:8080");

        when(apiTraceLogService.findByApinameAndTxnidAndTxndate(anyList(), anyString(), any()))
                .thenReturn(List.of(log));

        P2PNamingEnquiryRequest req = new P2PNamingEnquiryRequest();
        req.reqTrace = new IMPSReqTrace("TXN", "API");
        req.reqTrace.contextMap.put(ReqTraceFields.TXNDATE, "01012025101010");

        P2PResponse resp = new P2PResponse();
        resp.setTxnId("TXN");
        resp.setResult("SUCCESS");
        resp.setResponseCode("00");

        String result = channelConnector.sendP2PValAddResponse(req, resp);

        assertEquals("SUCCESS", result);
    }
    
    @Test
    void testSendP2PEnquiryResponse() {
        APITraceLog log = new APITraceLog();
        log.setServeripport("127.0.0.1:8080");

        when(apiTraceLogService.findByApinameAndTxnidAndTxndate(anyList(), anyString(), any()))
                .thenReturn(List.of(log));

        P2PEnquiryRequest req = new P2PEnquiryRequest();
        req.reqTrace = new IMPSReqTrace("TXN", "API");
        req.reqTrace.contextMap.put(ReqTraceFields.TXNDATE, "01012025101010");

        P2PResponse resp = new P2PResponse();
        resp.setTxnId("TXN");
        resp.setResult("SUCCESS");
        resp.setResponseCode("00");

        String result = channelConnector.sendP2PEnquiryResponse(req, resp);

        assertEquals("SUCCESS", result);
    }
    
    @Test
    void testsendP2AFirEnquiryResponse() {
        APITraceLog log = new APITraceLog();
        log.setServeripport("127.0.0.1:8080");

        when(apiTraceLogService.findByApinameAndTxnidAndTxndate(anyList(), anyString(), any()))
                .thenReturn(List.of(log));

        P2AFirEnquiryRequest req = new P2AFirEnquiryRequest();
        req.reqTrace = new IMPSReqTrace("TXN", "API");
        req.reqTrace.contextMap.put(ReqTraceFields.TXNDATE, "01012025101010");

        P2FirResponse resp = new P2FirResponse();
        resp.setTxnId("TXN");
        resp.setResult("SUCCESS");
        resp.setRc("00");

        String result = channelConnector.sendP2AFirEnquiryResponse(req, resp);

        assertEquals("SUCCESS", result);
    }
    
    
    // =========================
    //  sendBeneLookUpResponse
    // =========================
    @Test
    void testSendBeneLookUpResponse() {
        APITraceLog log = new APITraceLog();
        log.setServeripport("127.0.0.1:8080");

        when(apiTraceLogService.findByApinameAndTxnidAndTxndate(anyList(), anyString(), any()))
                .thenReturn(List.of(log));

        BeneLookUpRequest req = new BeneLookUpRequest();
        req.setImpsReqTrace(new IMPSReqTrace("TXN", "API"));
        req.getImpsReqTrace().contextMap.put(ReqTraceFields.TXNDATE, "01012025101010");

        BeneLookUpResponse resp = new BeneLookUpResponse();
        resp.setTxnid("TXN");
        resp.setRespmessage("SUCCESS");
        resp.setRespcode("00");

        String result = channelConnector.sendBeneLookUpResponse(req, resp);

        assertEquals("SUCCESS", result);
    }

    // =========================
    //  getFormattedDate
    // =========================
    @Test
    void testGetFormattedDate() {
        String formatted = ChannelConnector.getFormattedDate("01012025101010");

        assertNotNull(formatted);
        assertTrue(formatted.contains("2025-01-01"));
    }
}