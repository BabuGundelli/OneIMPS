package olivecrypto.imps.RespMetaService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.slf4j.Logger;
import org.springframework.core.env.Environment;
import org.springframework.web.context.request.async.DeferredResult;

import com.google.gson.Gson;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.NameEnqTranlogService;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.NameEnqTranlog;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.meta.resp.service.NameInquiryDbService;
import olivecrypto.imps.meta.resp.service.ProcessOnUsP2ACbsResponse;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.service.AccTypeValidationService;

@ExtendWith(MockitoExtension.class)
class ProcessOnUsP2ACbsResponseTest {

    @InjectMocks
    @Spy 
    private ProcessOnUsP2ACbsResponse processOnUsP2ACbsResponse;

    @Mock
    private NameInquiryDbService dbService;

    @Mock
    private ResultCodeService resultCodeService;

    @Mock
    private NameEnqTranlogService nameEnqTranlogService;

    @Mock
    private Gson gson;
    
    @Mock
    Logger log;

    @Mock
    private Environment env;

    @Mock
    private AccTypeValidationService accTypeValidationService;

    @Mock
    private PropertyService propertyService;

    @Test
    void testProcessOnusP2ACbsNameInquiryResponse_success() {
        P2ANamingInquiryRequest req = new P2ANamingInquiryRequest();
        DeferredResult<P2AResponse> deferredResult = new DeferredResult<>();
        req.reqTrace = new IMPSReqTrace();
        ServiceProvider provider= new ServiceProvider();
        provider.setCheckSumKey("1234567890");
        req.reqTrace.contextMap.put("SERVICEPROVIDER", provider);
        req.reqTrace.contextMap.put("DEFERREDRESULT", deferredResult);
        req.reqTrace.contextMap.put("RRN", "123456");
        req.reqTrace.contextMap.put("RC", "00");
        req.reqTrace.contextMap.put("TRANINFO", "P2AO");

        req.requestid = "REQ123";
        req.txnid = "TXN456";
        req.remitteraccno = "111122223333";
        req.remitterifsc = "ABCD0123456";
        req.remittername = "John Doe";

        NameEnqTranlog enqTranlog = new NameEnqTranlog();

        String response = "ABCDEF12345XXXXXXXXXXXXXXXXXXXXXXXXXXXX            qwertyuiopasdfghjklzxcvbnm,qwertyuiop`1234567890-=asdfghjkl;zxcvbnm,qwertyuiop      12345678901234567890"; 

        when(dbService.saveinTranlog(req)).thenReturn(enqTranlog);
        PropertyConfiguration configuration=new PropertyConfiguration();
        configuration.setPropertyValue("91");
        when(propertyService.find("imps", "timeoutresponserodes")).thenReturn(configuration);
        when(accTypeValidationService.accountTypeValidations(any(), any())).thenReturn("SAV");
        doNothing().when(processOnUsP2ACbsResponse).successPublishP2AResponse(any(), any(), any());

        processOnUsP2ACbsResponse.processOnusP2ACbsNameInquiryResponse(response, req);
    }
    
    @Test
    void testProcessOnusP2ACbsNameInquiryResponse_null() {
        P2ANamingInquiryRequest req = new P2ANamingInquiryRequest();
        DeferredResult<P2AResponse> deferredResult = new DeferredResult<>();
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap.put("DEFERREDRESULT", deferredResult);
        req.reqTrace.contextMap.put("RRN", "123456");
        req.reqTrace.contextMap.put("RC", "00");
        req.reqTrace.contextMap.put("TRANINFO", "P2AO");

        req.requestid = "REQ123";
        req.txnid = "TXN456";
        req.remitteraccno = "111122223333";
        req.remitterifsc = "ABCD0123456";
        req.remittername = "John Doe";

        NameEnqTranlog enqTranlog = new NameEnqTranlog();

        String response = null;

        when(dbService.saveinTranlog(req)).thenReturn(enqTranlog);
        doNothing().when(processOnUsP2ACbsResponse).publishP2AResponse(any(), any(), any());
        processOnUsP2ACbsResponse.processOnusP2ACbsNameInquiryResponse(response, req);
    }
    
    @Test
    void testProcessOnusP2ACbsNameInquiryResponse_fail() {
        P2ANamingInquiryRequest req = new P2ANamingInquiryRequest();
        DeferredResult<P2AResponse> deferredResult = new DeferredResult<>();
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap.put("DEFERREDRESULT", deferredResult);
        req.reqTrace.contextMap.put("RRN", "123456");
        req.reqTrace.contextMap.put("RC", "91");
        req.reqTrace.contextMap.put("TRANINFO", "P2AO");

        req.requestid = "REQ123";
        req.txnid = "TXN456";
        req.remitteraccno = "111122223333";
        req.remitterifsc = "ABCD0123456";
        req.remittername = "John Doe";

        NameEnqTranlog enqTranlog = new NameEnqTranlog();

        String response = "ABCDEF12345XXXXXXXXXXXXXXXXXXXXXXXXXXXX            qwertyuiopasdfghjklzxcvbnm,qwertyuiop`1234567890-=asdfghjkl;zxcvbnm,qwertyuiop      12345678901234567890"; 

        when(dbService.saveinTranlog(req)).thenReturn(enqTranlog);
        PropertyConfiguration configuration=new PropertyConfiguration();
        configuration.setPropertyValue("91");
        when(propertyService.find("imps", "timeoutresponserodes")).thenReturn(configuration);

        doNothing().when(processOnUsP2ACbsResponse).publishP2AResponse(any(), any(), any());

        processOnUsP2ACbsResponse.processOnusP2ACbsNameInquiryResponse(response, req);
    }
    
    @Test
    void testProcessOnusP2ACbsNameInquiryResponse_failM1() {
        P2ANamingInquiryRequest req = new P2ANamingInquiryRequest();
        DeferredResult<P2AResponse> deferredResult = new DeferredResult<>();
        req.reqTrace = new IMPSReqTrace();
       
        req.reqTrace.contextMap.put("DEFERREDRESULT", deferredResult);
        req.reqTrace.contextMap.put("RRN", "123456");
        req.reqTrace.contextMap.put("RC", "M1");
        req.reqTrace.contextMap.put("TRANINFO", "P2AO");

        req.requestid = "REQ123";
        req.txnid = "TXN456";
        req.remitteraccno = "111122223333";
        req.remitterifsc = "ABCD0123456";
        req.remittername = "John Doe";

        NameEnqTranlog enqTranlog = new NameEnqTranlog();

        String response = "ABCDEF12345XXXXXXXXXXXXXXXXXXXXXXXXXXXX            qwertyuiopasdfghjklzxcvbnm,qwertyuiop`1234567890-=asdfghjkl;zxcvbnm,qwertyuiop      12345678901234567890"; 

        when(dbService.saveinTranlog(req)).thenReturn(enqTranlog);
        PropertyConfiguration configuration=new PropertyConfiguration();
        configuration.setPropertyValue("91");
        when(propertyService.find("imps", "timeoutresponserodes")).thenReturn(configuration);
        
        doNothing().when(processOnUsP2ACbsResponse).publishP2AResponse(any(), any(), any());

        processOnUsP2ACbsResponse.processOnusP2ACbsNameInquiryResponse(response, req);
    }
}
