package olivecrypto.imps.RespMetaService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.core.env.Environment;
import org.springframework.test.util.ReflectionTestUtils;

import com.google.gson.Gson;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.dao.service.NameEnqTranlogService;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.dao.service.TranRequestLogService;
import olivecrypto.imps.data.RespValAddData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.NameEnqTranlog;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.ResultCode;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranRequestLog;
import olivecrypto.imps.meta.resp.service.NameInquiryDbService;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import olivecrypto.imps.util.ReqTraceFields;

public class NameInquiryDbServiceTest {

    @InjectMocks
    private NameInquiryDbService service;

    @Mock
    private NameEnqTranlogService nameEnqTranlogService;
    @Mock
    private TranRequestLogService requestLogService;
    @Mock
    private ResultCodeService resultCodeService;
    @Mock
    private PropertyService propertyService;
    @Mock
    private Environment env;
    @Mock
    private Gson gson;
    @Mock
    ImpsProperties impsProperties;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        MockitoAnnotations.openMocks(this);
        ReflectionTestUtils.setField(service, "resultCodeService", resultCodeService);

        when(impsProperties.remitterIfsc()).thenReturn("IFSC001");
    }

    @Test
    void testSaveinTranlogP2PReq() {
        // Arrange
        P2PNamingEnquiryRequest req = new P2PNamingEnquiryRequest();
        req.txnid = "TXN123";
        req.requestid = "REQ123";
        req.mspid = "MSP01";
        req.remitteraccntnum = "123456789";
        req.remittermmid = "654321";
        req.remittermobilenumber = "919876543210";
        req.remittername = "John";
        req.remarks = "test";
        req.benemmid = "9211123456";
        req.benemobilenumber = "9876543210";
        req.traninitchannelname = "WEB";
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.txnId = "TXN123";
        req.reqTrace.contextMap = new HashMap<>();
        req.reqTrace.contextMap.put("BENENAME", "Jane Doe");
        req.reqTrace.contextMap.put("RC", "00");
        req.reqTrace.contextMap.put("RRN", "123456789012");
        req.reqTrace.contextMap.put("STAN", "000123");

        ServiceProvider sp = new ServiceProvider();
        sp.setMcc("MCC001");
        req.reqTrace.contextMap.put("SERVICEPROVIDER", sp);

        PropertyConfiguration bankProp = new PropertyConfiguration();
        bankProp.setPropertyValue("BANK");

        when(propertyService.findBySourceAndPropertyName("imps", "bankname")).thenReturn(bankProp);

        // Act
        NameEnqTranlog result = service.saveinTranlogP2PReq(null, req);

        // Assert
        assert result != null;
        assert result.getTxnid().equals("TXN123");
        assert result.getBeneName().equals("Jane Doe");
        assert result.getStatus().equals("Pending");
        assert result.getTranInfo().equals("P2P");
    }

    @Test
    void testReason_successCode() {
        ResultCode rc = new ResultCode();
        rc.setDescription("Approved");
        when(resultCodeService.findResultCode("00")).thenReturn(rc);

        String reason = service.reason("00");
        assert reason.equals("Approved");
    }

    @Test
    void testReason_unknownCode() {
        when(resultCodeService.findResultCode("91")).thenReturn(null);
        String reason = service.reason("91");
        assert reason.equals("System Malfunction");
    }
    @Test
    void testSaveP2AReqValAddData_Success() throws Exception {

        P2ANamingInquiryRequest req = new P2ANamingInquiryRequest();
        req.requestid = "REQ1";
        req.mspid = "MSP";
        req.remittermmid ="821092 ";
        req.reqTrace = new IMPSReqTrace();

        when(requestLogService.findByRequestId("REQ1")).thenReturn(null);

        service.saveP2AReqValAddData(req);

        verify(requestLogService).save(any());
    }

    @Test
    void testSaveP2AReqValAddData_Duplicate() {

        P2ANamingInquiryRequest req = new P2ANamingInquiryRequest();
        req.requestid = "REQ1";
        req.reqTrace = new IMPSReqTrace();

        when(requestLogService.findByRequestId("REQ1")).thenReturn(new TranRequestLog());

        assertThrows(Exception.class, () ->
                service.saveP2AReqValAddData(req));
    }

    // =========================
    // saveinTranlog (P2A)
    // =========================
    @Test
    void testSaveinTranlog_Success() {

        P2ANamingInquiryRequest req = new P2ANamingInquiryRequest();
        req.requestid = "REQ1";
        req.mspid = "MSP";
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();
        req.reqTrace.contextMap.put(ReqTraceFields.STAN, "123");
        req.reqTrace.contextMap.put(ReqTraceFields.RRN, "RRN");
        req.reqTrace.contextMap.put(ReqTraceFields.RC, "00");

        ServiceProvider sp = new ServiceProvider();
        sp.setMcc("MCC");
        req.reqTrace.contextMap.put(ReqTraceFields.SERVICEPROVIDER, sp);

        PropertyConfiguration prop = new PropertyConfiguration();
        prop.setPropertyValue("BANK");

        when(propertyService.findBySourceAndPropertyName(any(), any())).thenReturn(prop);

        NameEnqTranlog result = service.saveinTranlog(req);

        assertNotNull(result);
        assertEquals("30", result.getTranType());
    }

    @Test
    void testSaveinTranlog_Exception() {

        P2ANamingInquiryRequest req = new P2ANamingInquiryRequest();
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = null; // force exception

        NameEnqTranlog result = service.saveinTranlog(req);

        assertNull(result);
    }

    // =========================
    // saveP2PReqValAddData
    // =========================
    @Test
    void testSaveP2PReqValAddData_Success() throws Exception {

        P2PNamingEnquiryRequest req = new P2PNamingEnquiryRequest();
        req.requestid = "REQ2";
        req.reqTrace = new IMPSReqTrace();

        when(requestLogService.findByRequestId("REQ2")).thenReturn(null);

        boolean result = service.saveP2PReqValAddData(req);

        assertTrue(result);
    }

    @Test
    void testSaveP2PReqValAddData_Duplicate() {

        P2PNamingEnquiryRequest req = new P2PNamingEnquiryRequest();
        req.requestid = "REQ2";
        req.reqTrace = new IMPSReqTrace();

        when(requestLogService.findByRequestId("REQ2")).thenReturn(new TranRequestLog());

        assertThrows(Exception.class, () ->
                service.saveP2PReqValAddData(req));
    }

    // =========================
    // saveinTranlogP2PReq
    // =========================
    @Test
    void testSaveinTranlogP2PReq_P2P() {

        P2PNamingEnquiryRequest req = buildP2PReq("9211XXXX");

        NameEnqTranlog result = service.saveinTranlogP2PReq(null, req);

        assertEquals("P2P", result.getTranInfo());
    }

    @Test
    void testSaveinTranlogP2PReq_P2PO() {

        P2PNamingEnquiryRequest req = buildP2PReq("9999XXXX");

        NameEnqTranlog result = service.saveinTranlogP2PReq(null, req);

        assertEquals("P2PO", result.getTranInfo());
    }

    @Test
    void testSaveinTranlogP2PReq_Exception() {

        P2PNamingEnquiryRequest req = new P2PNamingEnquiryRequest();
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = null;

        NameEnqTranlog result = service.saveinTranlogP2PReq(null, req);

        assertNull(result);
    }

    // =========================
    // updateNameEnqTranLog
    // =========================
    @Test
    void testUpdateNameEnqTranLog_Success() {

        RespValAddData resp = mockResp("SUCCESS");
        NameEnqTranlog log = new NameEnqTranlog();

        NameEnqTranlog result = service.updateNameEnqTranLog(resp, log);

        assertEquals(olivecrypto.imps.util.ResultCode.APPROVED, result.getResponseCode());
    }

    @Test
    void testUpdateNameEnqTranLog_Failure() {

        RespValAddData resp = mockResp("FAILURE");
        when(resp.getResp().getErrCode()).thenReturn("05");

        NameEnqTranlog log = new NameEnqTranlog();

        NameEnqTranlog result = service.updateNameEnqTranLog(resp, log);

        assertEquals("05", result.getResponseCode());
    }

    @Test
    void testUpdateNameEnqTranLog_Exception() {

        NameEnqTranlog result = service.updateNameEnqTranLog(null, null);

        assertNull(result);
    }

    // =========================
    // reason()
    // =========================
    @Test
    void testReason_DBValue() {

        ResultCode rc = new ResultCode();
        rc.setDescription("Approved");

        when(resultCodeService.findResultCode("00")).thenReturn(rc);

        assertEquals("Approved", service.reason("00"));
    }

    @Test
    void testReason_APPROVED_Fallback() {

        when(resultCodeService.findResultCode(any())).thenReturn(null);

        assertEquals(ReqTraceFields.SUCCESS, service.reason(olivecrypto.imps.util.ResultCode.APPROVED));
    }

    @Test
    void testReason_Other_Fallback() {

        when(resultCodeService.findResultCode(any())).thenReturn(null);

        assertEquals(ReqTraceFields.SYSTEM_MALFUNCTION, service.reason("91"));
    }

    // =========================
    // Helpers
    // =========================
    private P2PNamingEnquiryRequest buildP2PReq(String mmid) {

        P2PNamingEnquiryRequest req = new P2PNamingEnquiryRequest();
        req.benemmid = mmid;
        req.requestid = "REQ";
        req.mspid = "MSP";
        req.txnid = "TXN";
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();

        ServiceProvider sp = new ServiceProvider();
        sp.setMcc("MCC");

        req.reqTrace.contextMap.put(ReqTraceFields.SERVICEPROVIDER, sp);

        PropertyConfiguration prop = new PropertyConfiguration();
        prop.setPropertyValue("BANK");

        when(propertyService.findBySourceAndPropertyName(any(), any())).thenReturn(prop);

        return req;
    }

    private RespValAddData mockResp(String status) {

        RespValAddData resp = mock(RespValAddData.class);
        IMPSReqTrace trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();
        resp.impsReqTrace = trace;

        var inner = mock(olivecrypto.imps.data.RespTypeValAddrData.class);

        when(inner.getResult()).thenReturn(Enum.valueOf(
                olivecrypto.imps.msg.ResultType.class, status));

        resp.resp = inner;
        when(resp.getResp()).thenReturn(inner);

        return resp;
    }
}
