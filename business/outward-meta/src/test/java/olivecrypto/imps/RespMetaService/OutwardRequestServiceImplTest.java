package olivecrypto.imps.RespMetaService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.env.Environment;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.context.request.async.DeferredResult;

import com.google.gson.Gson;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.connector.ImpsConnector;
import olivecrypto.imps.dao.service.ImpsErrorCodeService;
import olivecrypto.imps.dao.service.NameEnqTranlogService;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.data.DeviceInfo;
import olivecrypto.imps.data.Head;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.Payer;
import olivecrypto.imps.data.ReqValAddData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.ImpsErrorCode;
import olivecrypto.imps.domain.NameEnqTranlog;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.ResultCode;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.meta.resp.service.ChannelConnector;
import olivecrypto.imps.meta.resp.service.NameInquiryDbService;
import olivecrypto.imps.meta.resp.service.OutwardRequestServiceImpl;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.ErrorMessage;
import olivecrypto.imps.msg.ReqValAdd;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
@ExtendWith(MockitoExtension.class)
class OutwardRequestServiceImplTest {

    @InjectMocks
    OutwardRequestServiceImpl outwardRequestService;

    @Mock
    ImpsConnector impsConnector;

    @Mock
    NameInquiryDbService dbService;

    @Mock
    NameEnqTranlogService enqTranlogService;
    

    @Mock
    ImpsErrorCodeService errorCodeService;

    @Mock
    PropertyService propertyservice;
    @Mock
    ResultCodeService resultCodeService;
    @Mock
    ChannelConnector channelConnector;
    
    @Mock
    Gson gson;
    @Mock
    Environment env;
    ReqValAddData data=req();
    DeferredResult<P2AResponse> dr= new DeferredResult<>();
    P2PNamingEnquiryRequest p2pRequest;
    P2ANamingInquiryRequest p2aRequest;
    NameEnqTranlog tranlog = new NameEnqTranlog();
    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        this.p2aRequest = mock(P2ANamingInquiryRequest.class);
        p2aRequest.reqTrace= new IMPSReqTrace("API_NAME", "TXN123");
        p2aRequest.reqTrace.contextMap.put("P2AREQUEST", p2aRequest);
        p2aRequest.reqTrace.contextMap.put("BENENAME", "TestBene");
        p2aRequest.reqTrace.contextMap.put("DEFERREDRESULT", dr);
        
        this.p2pRequest = mock(P2PNamingEnquiryRequest.class);
        p2pRequest.reqTrace= new IMPSReqTrace("API_NAME", "TXN123");
        p2pRequest.reqTrace.contextMap.put("P2PNAMINGENQUIRYREQUEST", p2pRequest);
        p2pRequest.reqTrace.contextMap.put("BENENAME", "TestBene");
        p2pRequest.reqTrace.contextMap.put("DEFERREDRESULT", dr);
        
        ServiceProvider provider= new ServiceProvider();
        provider.setMcc("4211");
        provider.setCheckSumKey("23456789876543");
        
        p2aRequest.reqTrace.contextMap.put("SERVICEPROVIDER", provider);
        p2pRequest.reqTrace.contextMap.put("SERVICEPROVIDER", provider);
        
        ReqValAdd reqValAdd = mock(ReqValAdd.class);
        Ack ack = new Ack();
        when(impsConnector.sendReqValAdd(any())).thenReturn(ack);
        ReflectionTestUtils.setField(outwardRequestService, "resultCodeService", resultCodeService);
        ResultCode rc = new ResultCode();
        rc.setDescription("poyinai");
        lenient().when(resultCodeService.findResultCode(anyString())).thenReturn(rc);

    }
    
    @Test
    void testProcessNamingEnquiry_p2a_success() {
        p2aRequest.reqTrace.contextMap.put("TRANINFO", "P2AO");
    	data.impsReqTrace = p2aRequest.reqTrace;
    	when(dbService.saveinTranlog(any())).thenReturn(tranlog);

        outwardRequestService.processNamingEnquiry(data);
        verify(impsConnector, times(1)).sendReqValAdd(any());
        verify(enqTranlogService, times(1)).save(any());
    }
    
    @Test
    void testProcessNamingEnquiry_p2p_success() {
    	p2pRequest.reqTrace.contextMap.put("NAMEENQTRANLOG", tranlog);
        p2pRequest.reqTrace.contextMap.put("TRANINFO", "P2PO");
        p2pRequest.benemmid="9211";
        Ack ack = new Ack();
        ErrorMessage error = new ErrorMessage();
        ack.getErrorMessages().add(error);
        error.setErrorCd("ERR01");
        error.setErrorDtl("Invalid");
        ImpsErrorCode errCode = new ImpsErrorCode();
        errCode.setChannelRc("01");
        errCode.setDescription("Invalid Bene");
        when(impsConnector.sendReqValAdd(any())).thenReturn(ack);
        when(errorCodeService.findByNpciRc(ack.getErrorMessages().get(0).getErrorCd())).thenReturn(errCode);
        PropertyConfiguration configuration=new PropertyConfiguration();
        configuration.setPropertyName("axisbin");
        configuration.setPropertyValue("9211");
        configuration.setSource("imps");
        when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);
//        when(propertyservice.findBySourceAndPropertyName("imps", "axisbin")).thenReturn(configuration);
        data.impsReqTrace=p2pRequest.reqTrace;
        outwardRequestService.processNamingEnquiry(data);
        verify(impsConnector, times(1)).sendReqValAdd(any());
        verify(enqTranlogService, times(1)).save(any());
    }

    @Test
    void testProcessNamingEnquiry_p2a_ack_with_error() {
        p2aRequest.reqTrace.contextMap.put("TRANINFO", "P2AO");
    	when(dbService.saveinTranlog(any())).thenReturn(tranlog);
    	data.impsReqTrace = p2aRequest.reqTrace;
    	data.payee.acAddrType = "MOBILE";
        Ack ack = new Ack();
        ErrorMessage error = new ErrorMessage();
        ack.getErrorMessages().add(error);
        error.setErrorCd("ERR01");
        error.setErrorDtl("Invalid");
        ack.getErrorMessages().add(error);
        ImpsErrorCode errCode = new ImpsErrorCode();
        errCode.setChannelRc("01");
        errCode.setDescription("Invalid Bene");
        when(impsConnector.sendReqValAdd(any())).thenReturn(ack);
        PropertyConfiguration configuration=new PropertyConfiguration();
        configuration.setPropertyName("axisbin");
        configuration.setPropertyValue("9211");
        configuration.setSource("imps");
        when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);
//        when(propertyservice.findBySourceAndPropertyName("imps", "axisbin")).thenReturn(configuration);
        when(errorCodeService.findByNpciRc(ack.getErrorMessages().get(0).getErrorCd())).thenReturn(errCode);
        outwardRequestService.processNamingEnquiry(data);
        verify(errorCodeService, times(1)).findByNpciRc("ERR01");
    }

    ReqValAddData req() {
    	ReqValAddData data = new ReqValAddData();
        
    	Head head = new Head();
        head.orgId = "TestOrg";
        head.setMsgId("MSG123");

        Txn txn = new Txn();
        txn.id = "TXN123";
        txn.note = "Note";
        txn.custRef = "CustRef";
        txn.refId = "Ref123";

        Payer payer = new Payer();
        payer.setAddr("payer@bank");
        payer.setName("Payer Name");
        payer.setType("PERSON");
        payer.setCode("Code123");
        payer.seqNum = "001";
        payer.setIdentityId("ID123");
        payer.setIdentityVerifiedName("Verified Name");
        payer.acAddrType = "ACCOUNT";
        payer.setActype("SAVINGS");
        payer.setAcnum("1234567890");
        payer.setAcifsc("BANK0001");

        DeviceInfo device = new DeviceInfo();
        device.mobile = "9999999999";
        device.location = "IN";
        device.type = "MOBILE";
        device.cardAccTrId = "TRID123";
        device.cardAccIdCode = "CIDCODE123";
        payer.device = device;

        Payee payee = new Payee();
        payee.setCode("Code999");
        payee.setIdentityId("PID123");
        payee.setIdentityVerifiedName("Payee Name");
        payee.setActype("SAVINGS");
        payee.setAcnum("0987654321");
        payee.acAddrType = "ACCOUNT";
        payee.setAcifsc("BANK9999");
        data.head=head;
        data.payee=payee;
        data.payer=payer;
        data.txn=txn;
        return data;
    }
    
    @Test
    void testProcessNamingEnquiry_MessageBuilderException() {

        p2aRequest.reqTrace.contextMap.put("TRANINFO", "P2AO");
        data.impsReqTrace = p2aRequest.reqTrace;

        when(dbService.saveinTranlog(any())).thenReturn(tranlog);

        when(impsConnector.sendReqValAdd(any()))
                .thenThrow(new RuntimeException("Builder Error"));

        outwardRequestService.processNamingEnquiry(data);

        // just verify flow didn't break
        verify(dbService).saveinTranlog(any());
    }
    
    @Test
    void testProcessNamingEnquiry_SystemFailure_P2A() {

        p2aRequest.reqTrace.contextMap.put("TRANINFO", "P2AO");
        data.impsReqTrace = p2aRequest.reqTrace;

        when(dbService.saveinTranlog(any()))
                .thenThrow(new RuntimeException("DB error"));
        outwardRequestService.processNamingEnquiry(data);
        verify(dbService).saveinTranlog(any());
    }
    
    @Test
    void testProcessNamingEnquiry_SystemFailure_P2P() {

        p2pRequest.reqTrace.contextMap.put("TRANINFO", "P2PO");
        data.impsReqTrace = p2pRequest.reqTrace;

        when(dbService.saveinTranlogP2PReq(any(), any()))
                .thenThrow(new RuntimeException("DB error"));

        outwardRequestService.processNamingEnquiry(data);

        verify(dbService).saveinTranlogP2PReq(any(), any());
    }
    @Test
    void testSystemFailureResponse_InvalidTranInfo() {

        p2aRequest.reqTrace.contextMap.put("TRANINFO", "UNKNOWN");
        data.impsReqTrace = p2aRequest.reqTrace;

        outwardRequestService.processNamingEnquiry(data);

    }
    
    @Test
    void testProcessNamingEnquiry_AckNull_P2A() {

        p2aRequest.reqTrace.contextMap.put("TRANINFO", "P2AO");
        data.impsReqTrace = p2aRequest.reqTrace;

        when(dbService.saveinTranlog(any())).thenReturn(tranlog);

        when(impsConnector.sendReqValAdd(any())).thenReturn(null);

        outwardRequestService.processNamingEnquiry(data);

        verify(impsConnector).sendReqValAdd(any());
    }
    
    @Test
    void testProcessNamingEnquiry_AckNull_P2P() {

        p2pRequest.reqTrace.contextMap.put("TRANINFO", "P2PO");
        data.impsReqTrace = p2pRequest.reqTrace;
        data.payer.acAddrType="MOBILE";
        data.payee.acAddrType="MOBILE";
        when(dbService.saveinTranlogP2PReq(any(), any())).thenReturn(tranlog);
        when(impsConnector.sendReqValAdd(any())).thenReturn(null);

        outwardRequestService.processNamingEnquiry(data);

        verify(impsConnector).sendReqValAdd(any());
    }
    @Test
    void testProcessNamingEnquiry_AckWithErrField() {

        p2aRequest.reqTrace.contextMap.put("TRANINFO", "P2AO");
        data.impsReqTrace = p2aRequest.reqTrace;

        when(dbService.saveinTranlog(any())).thenReturn(tranlog);

        Ack ack = new Ack();
        ack.setErr("ERR99");

        ImpsErrorCode err = new ImpsErrorCode();
        err.setChannelRc("99");
        err.setDescription("Error");

        when(impsConnector.sendReqValAdd(any())).thenReturn(ack);
        when(errorCodeService.findByNpciRc("ERR99")).thenReturn(err);

        outwardRequestService.processNamingEnquiry(data);

        verify(errorCodeService).findByNpciRc("ERR99");
    }
    @Test
    void testProcessNamingEnquiry_P2P_ErrorMessages() {

        p2pRequest.reqTrace.contextMap.put("TRANINFO", "P2PO");
        data.impsReqTrace = p2pRequest.reqTrace;

        when(dbService.saveinTranlogP2PReq(any(), any())).thenReturn(tranlog);

        ErrorMessage errorMessage = new ErrorMessage();
        errorMessage.setErrorCd("E01");
        errorMessage.setErrorDtl("Invalid Account");

        List<ErrorMessage> errorList = new ArrayList<>();
        errorList.add(errorMessage);

        Ack ack = mock(Ack.class);
        when(ack.getErrorMessages()).thenReturn(errorList);

        when(impsConnector.sendReqValAdd(any())).thenReturn(ack);

        outwardRequestService.processNamingEnquiry(data);

        // verify flow reached publishP2PResponse indirectly
        verify(impsConnector).sendReqValAdd(any());
    }
    
    @Test
    void testProcessNamingEnquiry_P2A_ErrorMessages() {

        p2aRequest.reqTrace.contextMap.put("TRANINFO", "P2AO");
        data.impsReqTrace = p2aRequest.reqTrace;

        when(dbService.saveinTranlog(any())).thenReturn(tranlog);

        ErrorMessage errorMessage = new ErrorMessage();
        errorMessage.setErrorCd("E02");
        errorMessage.setErrorDtl("Invalid IFSC");

        List<ErrorMessage> errorList = new ArrayList<>();
        errorList.add(errorMessage);

        Ack ack = mock(Ack.class);
        when(ack.getErrorMessages()).thenReturn(errorList);

        when(impsConnector.sendReqValAdd(any())).thenReturn(ack);

        outwardRequestService.processNamingEnquiry(data);

        verify(impsConnector).sendReqValAdd(any());
    }
    @Test
    void testProcessNamingEnquiry_ExceptionInAckProcessing() {

        p2aRequest.reqTrace.contextMap.put("TRANINFO", "P2AO");
        data.impsReqTrace = p2aRequest.reqTrace;

        when(dbService.saveinTranlog(any())).thenReturn(tranlog);

        Ack ack = mock(Ack.class);

        when(ack.getErrorMessages()).thenThrow(new RuntimeException("Boom"));

        when(impsConnector.sendReqValAdd(any())).thenReturn(ack);

        outwardRequestService.processNamingEnquiry(data);

        verify(impsConnector).sendReqValAdd(any());
    }
}
