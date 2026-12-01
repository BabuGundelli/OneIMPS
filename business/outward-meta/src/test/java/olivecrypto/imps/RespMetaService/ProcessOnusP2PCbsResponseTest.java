package olivecrypto.imps.RespMetaService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.core.env.Environment;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.context.request.async.DeferredResult;

import com.google.gson.Gson;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.NameEnqTranlogService;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.NameEnqTranlog;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.ResultCode;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.meta.resp.service.ChannelConnector;
import olivecrypto.imps.meta.resp.service.NameInquiryDbService;
import olivecrypto.imps.meta.resp.service.ProcessOnusP2PCbsResponse;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import olivecrypto.imps.service.AccTypeValidationService;

class ProcessOnusP2PCbsResponseTest {

    @InjectMocks
    private ProcessOnusP2PCbsResponse processOnusP2PCbsResponse;

    @Mock
    private NameInquiryDbService dbService;

    @Mock
    ResultCodeService resultCodeService;
    @Mock
    private NameEnqTranlogService enqTranlogService;

    @Mock
    private PropertyService propertyService;
    
    @Mock
    ChannelConnector channelConnector;
    @Mock
    Environment env;

    @Mock
    private AccTypeValidationService accTypeValidationService;

    @Captor
    private ArgumentCaptor<NameEnqTranlog> nameEnqTranlogCaptor;
    @Mock
    Gson gson;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        ReflectionTestUtils.setField(processOnusP2PCbsResponse, "resultCodeService", resultCodeService);
        ReflectionTestUtils.setField(processOnusP2PCbsResponse, "channelConnector", channelConnector);
        ResultCode rc = new ResultCode();
        rc.setDescription("poyinai");
        lenient().when(resultCodeService.findResultCode(anyString())).thenReturn(rc);
    }

    @Test
    void testProcessOnusCbsP2PNameInquiryResponse_successCase() {
        P2PNamingEnquiryRequest req = new P2PNamingEnquiryRequest();
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();
        req.txnid = "TXN001";

        DeferredResult<String> deferredResult = new DeferredResult<>();
        req.reqTrace.contextMap.put("DEFERREDRESULT", deferredResult);
        req.reqTrace.contextMap.put("RRN", "123456");
        req.reqTrace.contextMap.put("RC", "00");
        req.reqTrace.contextMap.put("TRANINFO", "Info");
        ServiceProvider provider= new ServiceProvider();
        provider.setCheckSumKey("1234567890");
        req.reqTrace.contextMap.put("SERVICEPROVIDER", provider);
        String response = "ABCDEF12345XXXXXXXXXXXXXXXXXXXXXXXXXXXX            qwertyuiopasdfghjklzxcvbnm,qwertyuiop`1234567890-=asdfghjkl;zxcvbnm,qwertyuiop      12345678901234567890"; 

        NameEnqTranlog tranlog = new NameEnqTranlog();
        when(dbService.saveinTranlogP2PReq(any(NameEnqTranlog.class), eq(req))).thenReturn(tranlog);

        PropertyConfiguration property = new PropertyConfiguration();
        property.setPropertyValue("91,92");
        when(propertyService.find("imps", "timeoutresponserodes")).thenReturn(property);
        when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);
        when(dbService.reason("00")).thenReturn("Success");
        when(accTypeValidationService.accountTypeValidations(anyString(), eq(req.reqTrace))).thenReturn("SAVINGS");
        processOnusP2PCbsResponse.processOnusCbsP2PNameInquiryResponse(req, response);

    }

    @Test
    void testProcessOnusCbsP2PNameInquiryResponse_timeoutCase() {
        P2PNamingEnquiryRequest req = new P2PNamingEnquiryRequest();
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();
        req.reqTrace.contextMap.put("RC", "91");
        req.reqTrace.contextMap.put("RRN", "123456");
        req.reqTrace.contextMap.put("TRANINFO", "SomeTran");
        req.txnid = "TXN123";
        ServiceProvider provider= new ServiceProvider();
        provider.setCheckSumKey("1234567890");
        req.reqTrace.contextMap.put("SERVICEPROVIDER", provider);
        req.reqTrace.contextMap.put("DEFERREDRESULT", new DeferredResult<>());

        NameEnqTranlog tranlog = new NameEnqTranlog();
        when(dbService.saveinTranlogP2PReq(any(), any())).thenReturn(tranlog);
        when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);

        PropertyConfiguration timeoutProp = new PropertyConfiguration();
        timeoutProp.setPropertyValue("91,92");
        when(propertyService.find("imps", "timeoutresponserodes")).thenReturn(timeoutProp);

        processOnusP2PCbsResponse.processOnusCbsP2PNameInquiryResponse(req, "anything");
    }

    @Test
    void testProcessOnusCbsP2PNameInquiryResponse_invalidBeneCase() {
        P2PNamingEnquiryRequest req = new P2PNamingEnquiryRequest();
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();
        req.reqTrace.contextMap.put("RC", "00");
        req.reqTrace.contextMap.put("RRN", "123456");
        req.reqTrace.contextMap.put("TRANINFO", "SomeTran");
        ServiceProvider provider= new ServiceProvider();
        provider.setCheckSumKey("1234567890");
        req.reqTrace.contextMap.put("SERVICEPROVIDER", provider);
        req.txnid = "TXN123";
        req.reqTrace.contextMap.put("DEFERREDRESULT", new DeferredResult<>());
        when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);

        NameEnqTranlog tranlog = new NameEnqTranlog();
        when(dbService.saveinTranlogP2PReq(any(), any())).thenReturn(tranlog);

        PropertyConfiguration timeoutProp = new PropertyConfiguration();
        timeoutProp.setPropertyValue("91,92");
        when(propertyService.find("imps", "timeoutresponserodes")).thenReturn(timeoutProp);

        processOnusP2PCbsResponse.processOnusCbsP2PNameInquiryResponse(req, null);

    }

    @Test
    void testProcessOnusCbsP2PNameInquiryResponse_exceptionCase() {
        P2PNamingEnquiryRequest req = new P2PNamingEnquiryRequest();
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();
        req.reqTrace.contextMap.put("RC", "00");
        ServiceProvider provider= new ServiceProvider();
        provider.setCheckSumKey("1234567890");
        req.reqTrace.contextMap.put("SERVICEPROVIDER", provider);
        req.reqTrace.contextMap.put("DEFERREDRESULT", new DeferredResult<>());
        when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);

        when(dbService.saveinTranlogP2PReq(any(), any())).thenThrow(new RuntimeException("Simulated failure"));

        processOnusP2PCbsResponse.processOnusCbsP2PNameInquiryResponse(req, "some response");
    }
}
