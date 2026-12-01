package olivecrypto.imps.serviceImpl;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.env.Environment;
import org.springframework.web.context.request.async.DeferredResult;

import com.google.gson.Gson;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.dao.service.ServiceProviderService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.dao.service.TranRequestLogService;
import olivecrypto.imps.domain.ResultCode;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.domain.TranRequestLog;
import olivecrypto.imps.meta.resp.service.ChannelConnector;
import olivecrypto.imps.p2A.P2AEnquiryRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2P.P2PEnquiryRequest;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.service.ParameterValidationService;
import olivecrypto.imps.service.ProcessEnquiryReq;
import olivecrypto.imps.util.LogReqServerIpAndport;
@ExtendWith(MockitoExtension.class)
public class EnquiryServiceImplTest {

    @InjectMocks
    private EnquiryServiceImpl enquiryService;

    @Mock
    private ParameterValidationService validationService;

    @Mock
    private TranLogService tranLogService;

    @Mock
    private TranRequestLogService requestLogService;

    @Mock
    private ServiceProviderService providerService;

    @Mock
    private ProcessEnquiryReq processEnquiryReq;
    
    @Mock
    ChannelConnector channelConnector;
    
    @Mock
    ResultCodeService resultCodeService;
    @Mock
    LogReqServerIpAndport reqServerIpAndport;
    
    @Mock
    Environment env;
    
    @Mock
    Gson gson;

    @BeforeEach
    public void init() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testProcessP2AEnquiry_whenTranLogFound() {
        P2AEnquiryRequest req = createP2AReq();
        DeferredResult<P2AResponse> dr = new DeferredResult<>();

        TranLog tranLog = new TranLog();
        ServiceProvider sp = new ServiceProvider();

        when(tranLogService.findByRequestIdAndRemittorMMIDAndRemittorMobileNumberAndTranTypeOrderByRequestIdAsc(
                anyString(), anyString(), anyString(), eq("48"))).thenReturn(tranLog);

        when(providerService.getByMSPId(anyString())).thenReturn(sp);

        enquiryService.processP2AEnquiry(req);

        verify(processEnquiryReq).processP2AEnquiryRequest(req);
    }

    @Test
    public void testProcessP2AEnquiry_whenTranLogNotFoundAndNoRequestLog() {
        P2AEnquiryRequest req = createP2AReq();
        DeferredResult<P2AResponse> dr = new DeferredResult<>();
        req.reqTrace.contextMap.put("DEFERREDRESULT", dr);
        when(tranLogService.findByRequestIdAndRemittorMMIDAndRemittorMobileNumberAndTranTypeOrderByRequestIdAsc(
                anyString(), anyString(), anyString(), eq("48"))).thenReturn(null);

        when(providerService.getByMSPId(anyString())).thenReturn(new ServiceProvider());

        when(requestLogService.findByRequestId(anyString())).thenReturn(null);
        when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);

        enquiryService.processP2AEnquiry(req);

        verify(requestLogService).save(any(TranRequestLog.class));
    }

    @Test
    public void testProcessP2PEnquiry_whenTranLogFound() {
        P2PEnquiryRequest req = createP2PReq();
        DeferredResult<P2PResponse> dr = new DeferredResult<>();

        TranLog tranLog = new TranLog();
        ServiceProvider sp = new ServiceProvider();

        when(tranLogService.findByRequestIdAndRemittorMMIDAndRemittorMobileNumberAndTranTypeOrderByRequestIdAsc(
                anyString(), anyString(), anyString(), eq("45"))).thenReturn(tranLog);

        when(providerService.getByMSPId(anyString())).thenReturn(sp);

        enquiryService.processP2PEnquiry(req);
    }

    @Test
    public void testProcessP2PEnquiry_whenTranLogNotFoundAndNoRequestLog() {
        P2PEnquiryRequest req = createP2PReq();
        DeferredResult<P2PResponse> dr = new DeferredResult<>();

        when(tranLogService.findByRequestIdAndRemittorMMIDAndRemittorMobileNumberAndTranTypeOrderByRequestIdAsc(
                anyString(), anyString(), anyString(), eq("45"))).thenReturn(null);
        req.reqTrace.contextMap.put("DEFERREDRESULT", dr);

        when(providerService.getByMSPId(anyString())).thenReturn(new ServiceProvider());

        when(requestLogService.findByRequestId(anyString())).thenReturn(null);
        ResultCode code=new ResultCode();
        code.setCode("91");
        code.setDescription("no");
        when(resultCodeService.findResultCode(any())).thenReturn(code);
        when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);

        enquiryService.processP2PEnquiry(req);

        verify(requestLogService).save(any(TranRequestLog.class));
    }

    @Test
    public void testProcessP2PEnquiry_whenTranLogNotFound_butRequestLogExists() {
        P2PEnquiryRequest req = createP2PReq();
        DeferredResult<P2PResponse> dr = new DeferredResult<>();
        req.reqTrace.contextMap.put("DEFERREDRESULT", dr);
        when(tranLogService.findByRequestIdAndRemittorMMIDAndRemittorMobileNumberAndTranTypeOrderByRequestIdAsc(
                anyString(), anyString(), anyString(), eq("45"))).thenReturn(null);
        when(providerService.getByMSPId(anyString())).thenReturn(new ServiceProvider());

        TranRequestLog mockRequestLog = new TranRequestLog();
        when(requestLogService.findByRequestId(anyString())).thenReturn(mockRequestLog);
        enquiryService.processP2PEnquiry(req);
    }
    
    @Test
    public void testProcessP2AEnquiry_whenTranLogNotFound_butRequestLogExists() {
        P2AEnquiryRequest req = createP2AReq();
        DeferredResult<P2AResponse> dr = new DeferredResult<>();
        req.reqTrace.contextMap.put("DEFERREDRESULT", dr);
        when(tranLogService.findByRequestIdAndRemittorMMIDAndRemittorMobileNumberAndTranTypeOrderByRequestIdAsc(
                anyString(), anyString(), anyString(), eq("48"))).thenReturn(null);
        when(providerService.getByMSPId(anyString())).thenReturn(new ServiceProvider());

        TranRequestLog mockRequestLog = new TranRequestLog();
        when(requestLogService.findByRequestId(anyString())).thenReturn(mockRequestLog);
        enquiryService.processP2AEnquiry(req);
    }

    
    private P2AEnquiryRequest createP2AReq() {
        P2AEnquiryRequest req = new P2AEnquiryRequest();
        req.requestid = "REQ123";
        req.remittermmid = "1234567";
        req.remittermobilenumber = "9999999999";
        req.mspid = "MSP01";
        req.reqTrace = new IMPSReqTrace();
        return req;
    }

    private P2PEnquiryRequest createP2PReq() {
        P2PEnquiryRequest req = new P2PEnquiryRequest();
        req.requestid = "REQ456";
        req.remittermmid = "7654321";
        req.remittermobilenumber = "8888888888";
        req.mspid = "MSP02";
        req.reqTrace = new IMPSReqTrace();
        return req;
    }
    
    @Test
    void testProcessP2AEnquiry_SaveRequestLog_Exception() {

        P2AEnquiryRequest req = createP2AReq();

        when(tranLogService
            .findByRequestIdAndRemittorMMIDAndRemittorMobileNumberAndTranTypeOrderByRequestIdAsc(
                anyString(), anyString(), anyString(), eq("48")))
            .thenReturn(null);

        when(providerService.getByMSPId(anyString())).thenReturn(new ServiceProvider());
        when(requestLogService.findByRequestId(anyString())).thenReturn(null);

        doThrow(new RuntimeException("DB Error"))
            .when(requestLogService).save(any(TranRequestLog.class));

        enquiryService.processP2AEnquiry(req);

        verify(requestLogService).save(any());
    }
    @Test
    void testProcessP2PEnquiry_SaveRequestLog_Exception() {

        P2PEnquiryRequest req = createP2PReq();

        when(tranLogService
            .findByRequestIdAndRemittorMMIDAndRemittorMobileNumberAndTranTypeOrderByRequestIdAsc(
                anyString(), anyString(), anyString(), eq("45")))
            .thenReturn(null);

        when(providerService.getByMSPId(anyString())).thenReturn(new ServiceProvider());
        when(requestLogService.findByRequestId(anyString())).thenReturn(null);

        doThrow(new RuntimeException("DB Error"))
            .when(requestLogService).save(any(TranRequestLog.class));

        enquiryService.processP2PEnquiry(req);

        verify(requestLogService).save(any());
    }
    @Test
    void testProcessP2AEnquiry_OuterException() {

        P2AEnquiryRequest req = createP2AReq();

        doThrow(new RuntimeException("Validation failed"))
            .when(validationService).parameterValidationP2AEnq(any());

        enquiryService.processP2AEnquiry(req);

        // no crash = catch executed
        verify(validationService).parameterValidationP2AEnq(any());
    }
    @Test
    void testProcessP2PEnquiry_OuterException() {

        P2PEnquiryRequest req = createP2PReq();

        doThrow(new RuntimeException("Validation failed"))
            .when(validationService).parameterValidationP2PEnq(any());

        enquiryService.processP2PEnquiry(req);

        verify(validationService).parameterValidationP2PEnq(any());
    }
}
