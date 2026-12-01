package olivecrypto.imps.serviceImpl;

import static org.mockito.ArgumentMatchers.any;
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
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.meta.resp.service.ChannelConnector;
import olivecrypto.imps.meta.resp.service.NameInquiryDbService;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.service.FindNbinService;
import olivecrypto.imps.service.ParameterValidationService;
import olivecrypto.imps.service.ProcessNamingInquiryReqService;
import olivecrypto.imps.util.LogReqServerIpAndport;
@ExtendWith(MockitoExtension.class)
class NamingEnquiryServiceImplTest {

    @InjectMocks
    NamingEnquiryServiceImpl namingEnquiryService;

    @Mock
    ParameterValidationService parameterValidationService;

    @Mock
    FindNbinService findNbinService;

    @Mock
    NameInquiryDbService dbService;
    @Mock
    ChannelConnector channelConnector;
    
    @Mock
    ResultCodeService resultCodeService;
    @Mock
    LogReqServerIpAndport reqServerIpAndport;

    @Mock
    ProcessNamingInquiryReqService processNamingInquiryReqService;

    @Mock
    olivecrypto.imps.dao.service.ServiceProviderService serviceProviderService;
    
    @Mock
    Environment env;
    
    @Mock
    Gson gson;
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    private P2PNamingEnquiryRequest buildValidP2PRequest() {
        P2PNamingEnquiryRequest req = new P2PNamingEnquiryRequest();
        req.mspid = "MSP123";
        req.requestid = "REQ001";
        req.requesttype = "P2P";
        req.remittermobilenumber = "9999999999";
        req.remittermmid = "1111111";
        req.remitteraccntnum = "1234567890";
        req.remittername = "John";
        req.benemobilenumber = "8888888888";
        req.benemmid = "2222222";
        req.amount = "100";
        req.remarks = "Test";
        req.traninitchannelname = "MOBILE";
        req.CUSTOMER_ID = "CUST123";
        req.EXTERNAL_TRANSACTION_ID = "EXT123";
        req.DEBIT_CUSTOMER_ID = "DEBIT123";
        req.CREDIT_PAYER_NAME = "Payer";
        req.CREDIT_MESSAGE = "Message";
        req.DEVICE_ID = "Device1";
        req.userdata = "data";
        req.checksum = "checksum";
        req.reqTrace = new IMPSReqTrace("TXN123", "P2P");
        return req;
    }

    private P2ANamingInquiryRequest buildValidP2ARequest() {
        P2ANamingInquiryRequest req = new P2ANamingInquiryRequest();
        req.mspid = "MSP123";
        req.requestid = "REQ001";
        req.requesttype = "P2A";
        req.tranchannel = "MOBILE";
        req.remittername = "John";
        req.remitteraccno = "123456789";
        req.remittermmid = "1111111";
        req.remittermobilenumber = "9999999999";
        req.benename = "Jane";
        req.beneaccno = "987654321";
        req.beneifsc = "IFSC001";
        req.remitterifsc = "IFSC002";
        req.remarks = "Test";
        req.txnid = "TXN123";
        req.amount = "1000";
        req.checksum = "XYZ123";
        req.rptcode = "RPT001";
        req.reqTrace = new IMPSReqTrace("TXN123", "P2A");
        return req;
    }

    @Test
    void testProcessP2PNamingInquiry_success() throws IMPSException {
        P2PNamingEnquiryRequest req = buildValidP2PRequest();
        DeferredResult<P2PResponse> dr = new DeferredResult<>();
        ServiceProvider provider= new ServiceProvider();
        provider.setMcc("4211");
        provider.setCheckSumKey("23456789876543");
        when(serviceProviderService.getByMSPId("MSP123")).thenReturn(provider);

        namingEnquiryService.processP2PNamingInquiry(req);

        verify(dbService).saveP2PReqValAddData(req);
    }

    @Test
    void testProcessP2PNamingInquiry_failure() {
        P2PNamingEnquiryRequest req = buildValidP2PRequest();
        DeferredResult<P2PResponse> dr = new DeferredResult<>();
        ServiceProvider provider= new ServiceProvider();
        provider.setMcc("4211");
        provider.setCheckSumKey("23456789876543");
        when(serviceProviderService.getByMSPId("MSP123")).thenReturn(provider);

        namingEnquiryService.processP2PNamingInquiry(req);
    }

    @Test
    void testProcessP2ANamingInquiry_success() throws IMPSException {
        P2ANamingInquiryRequest req = buildValidP2ARequest();
        DeferredResult<P2AResponse> dr = new DeferredResult<>();
        ServiceProvider provider= new ServiceProvider();
        provider.setMcc("4211");
        provider.setCheckSumKey("23456789876543");
        when(serviceProviderService.getByMSPId("MSP123")).thenReturn(provider);

        namingEnquiryService.processP2ANamingInquiry(req);

        verify(dbService).saveP2AReqValAddData(req);
    }

    @Test
    void testProcessP2ANamingInquiry_failure() {
        P2ANamingInquiryRequest req = buildValidP2ARequest();
        DeferredResult<P2AResponse> dr = new DeferredResult<>();
        ServiceProvider provider= new ServiceProvider();
        provider.setMcc("4211");
        provider.setCheckSumKey("23456789876543");
        when(serviceProviderService.getByMSPId("MSP123")).thenReturn(provider);

        namingEnquiryService.processP2ANamingInquiry(req);

    }
    
    @Test
    void testProcessP2ANamingInquiry_exception() {
        P2ANamingInquiryRequest req = buildValidP2ARequest();
        DeferredResult<P2AResponse> dr = new DeferredResult<>();
        req.reqTrace.contextMap.put("DEFERREDRESULT",dr);
        doThrow(new RuntimeException("Test Exception"))
        .when(serviceProviderService).getByMSPId(any());
        when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);
        namingEnquiryService.processP2ANamingInquiry(req);
    }
    
    @Test
    void testProcessP2PNamingInquiry_exception() {
        P2PNamingEnquiryRequest req = buildValidP2PRequest();
        DeferredResult<P2PResponse> dr = new DeferredResult<>();
        req.reqTrace.contextMap.put("DEFERREDRESULT",dr);
        ServiceProvider provider= new ServiceProvider();
        provider.setMcc("4211");
        provider.setCheckSumKey("23456789876543");
        req.reqTrace.contextMap.put("SERVICEPROVIDER",provider);
        doThrow(new RuntimeException("Test Exception"))
        .when(serviceProviderService).getByMSPId(any());
        when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);
        namingEnquiryService.processP2PNamingInquiry(req);
    }
    @Test
    void testProcessP2PNamingInquiry_paramValidationFalse() throws IMPSException {

        P2PNamingEnquiryRequest req = buildValidP2PRequest();

        when(serviceProviderService.getByMSPId(any()))
                .thenReturn(new ServiceProvider());

        when(parameterValidationService.parameterValidationP2PNameEnq(req))
                .thenReturn(false);

        namingEnquiryService.processP2PNamingInquiry(req);

    }
    @Test
    void testProcessP2ANamingInquiry_paramValidationFalse() throws IMPSException {

        P2ANamingInquiryRequest req = buildValidP2ARequest();

        when(serviceProviderService.getByMSPId(any()))
                .thenReturn(new ServiceProvider());

        when(parameterValidationService.parameterValidationP2ANameEnq(req))
                .thenReturn(false);

        namingEnquiryService.processP2ANamingInquiry(req);

    }
    
    @Test
    void testProcessP2ANamingInquiry_findNbinFalse() throws IMPSException {

        P2ANamingInquiryRequest req = buildValidP2ARequest();

        when(serviceProviderService.getByMSPId(any()))
                .thenReturn(new ServiceProvider());

        when(parameterValidationService.parameterValidationP2ANameEnq(req))
                .thenReturn(true);

        when(findNbinService.findNbin(req))
                .thenReturn(false);

        namingEnquiryService.processP2ANamingInquiry(req);

    }
    @Test
    void testProcessP2ANamingInquiry_fullSuccess() throws IMPSException {

        P2ANamingInquiryRequest req = buildValidP2ARequest();

        when(serviceProviderService.getByMSPId(any()))
                .thenReturn(new ServiceProvider());

        when(parameterValidationService.parameterValidationP2ANameEnq(req))
                .thenReturn(true);

        when(findNbinService.findNbin(req))
                .thenReturn(true);

        namingEnquiryService.processP2ANamingInquiry(req);

        verify(processNamingInquiryReqService)
                .processNamingInquiryRequest(req);
    }
    @Test
    void testProcessP2PNamingInquiry_IMPSException() throws IMPSException {

        P2PNamingEnquiryRequest req = buildValidP2PRequest();

        when(serviceProviderService.getByMSPId(any()))
                .thenReturn(new ServiceProvider());

        when(parameterValidationService.parameterValidationP2PNameEnq(req))
                .thenThrow(new IMPSException("01", "Failure"));

        namingEnquiryService.processP2PNamingInquiry(req);

        verify(parameterValidationService)
                .parameterValidationP2PNameEnq(req);
    }
    @Test
    void testProcessP2ANamingInquiry_IMPSException() throws IMPSException {

        P2ANamingInquiryRequest req = buildValidP2ARequest();

        when(serviceProviderService.getByMSPId(any()))
                .thenReturn(new ServiceProvider());

        when(parameterValidationService.parameterValidationP2ANameEnq(req))
                .thenThrow(new IMPSException("02", "Declined"));

        namingEnquiryService.processP2ANamingInquiry(req);

        verify(parameterValidationService)
                .parameterValidationP2ANameEnq(req);
    }
}
