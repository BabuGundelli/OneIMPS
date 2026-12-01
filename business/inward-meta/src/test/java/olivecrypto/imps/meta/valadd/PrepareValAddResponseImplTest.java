package olivecrypto.imps.meta.valadd;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import com.google.gson.Gson;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.connector.ImpsConnector;
import olivecrypto.imps.dao.service.NameEnqTranlogService;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.ReqValAddData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.domain.NameEnqTranlog;
import olivecrypto.imps.msg.AccountDetailType;
import olivecrypto.imps.msg.AccountType;
import olivecrypto.imps.msg.AccountType.Detail;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.RespTypeValAddr;
import olivecrypto.imps.msg.RespValAdd;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class PrepareValAddResponseImplTest {

    @Mock
    private ImpsConnector impsConnector;
    @Mock
    private NameEnqTranlogService enqTranlogService;
    @Mock
    private ImpsProperties impsProperties;

    @InjectMocks
    private PrepareValAddResponseImpl prepareValAddResponse;

    private ReqValAddData reqValAddData;
    private NameEnqTranlog tranlog;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        tranlog = new NameEnqTranlog();
        IMPSReqTrace trace = new IMPSReqTrace();
        trace.apiName = "API";
        trace.txnId = "TXN123";
        trace.contextMap = new HashMap<>();
        trace.contextMap.put("DB_OBJECT", tranlog);
        trace.contextMap.put("BENE_NAME", "siva");
        trace.contextMap.put("BENE_ACNUM", "123456");
        trace.contextMap.put("CBSRESPONSE", "CBS_OK");

        Txn txn = new Txn();
        txn.setId("T1");
        txn.setNote("note");
        txn.setCustRef("custRef");
        txn.setRefId("refId");

        reqValAddData = new ReqValAddData();
        reqValAddData.impsReqTrace = trace;
        reqValAddData.setTxn(txn);

        Payee payee = new Payee();
        payee.acnum = "12345";
        payee.setAcAddrType("ACNUM"); 
       
        List<Detail> details = new ArrayList<>();
        Detail acnumDetail = new Detail();
        acnumDetail.setName(AccountDetailType.ACNUM);
        acnumDetail.setValue("12345");
        details.add(acnumDetail);
        Detail ifscDetail = new Detail();
        ifscDetail.setName(AccountDetailType.IFSC);
        ifscDetail.setValue("IFSC001");
        details.add(ifscDetail);
        payee.acnum="IFSC001";
        payee.acifsc="IFSC001";
        reqValAddData.payee = payee;

        when(impsProperties.bankCode()).thenReturn("BANK1");
        when(impsProperties.orgId()).thenReturn("ORG1");
        when(impsConnector.sendRespValAdd(any())).thenReturn(new Ack());
    }

    @Test
    void testApprovedFlow() {
        reqValAddData.impsReqTrace.responsecode = ResultCode.APPROVED;

        prepareValAddResponse.prepareRespValAdd(reqValAddData);

        verify(enqTranlogService, times(1)).save(tranlog);
        assertEquals("COMPLETED", tranlog.getStatus());
        assertEquals(ResultCode.APPROVED, tranlog.getResponseCode());
    }

    @Test
    void testIssuerInoperativeFlow() {
        reqValAddData.impsReqTrace.responsecode = ResultCode.ISSUER_INOPERATIVE;

        prepareValAddResponse.prepareRespValAdd(reqValAddData);

        verify(enqTranlogService).save(tranlog);
        assertEquals("PENDING", tranlog.getStatus());
    }

    @Test
    void testFailureFlow() {
        reqValAddData.impsReqTrace.responsecode = "99";

        prepareValAddResponse.prepareRespValAdd(reqValAddData);

        verify(enqTranlogService).save(tranlog);
        assertEquals("FAILURE", tranlog.getStatus());
        assertEquals("99", tranlog.getResponseCode());
    }

    @Test
    void testExceptionHandling() {
        reqValAddData.impsReqTrace.contextMap.put("DB_OBJECT", null); // will cause NPE
        assertDoesNotThrow(() -> prepareValAddResponse.prepareRespValAdd(reqValAddData));
    }

    // --- NEW TESTS for RespValAddBuilder coverage ---

    @Test
    void testRespValAddBuilderSuccess_ACCOUNT() throws Exception {
        RespValAdd resp = RespValAddBuilder.create()
                .withHead("BANK", "ORG")
                .withTxn(reqValAddData.getTxn())
                .withResp(reqValAddData, "00", "12345", "John")
                .build();

        assertNotNull(resp.getHead());
        assertNotNull(resp.getTxn());
        assertNotNull(resp.getResp());
        assertEquals("SUCCESS", resp.getResp().getResult());
        assertEquals("John", resp.getResp().getMaskName());
        assertEquals("12345", resp.getResp().getAcNum());
        assertEquals("IFSC001", resp.getResp().getIFSC());
    }

    @Test
    void testRespValAddBuilderFailure_ACCOUNT() throws Exception {
        RespValAdd resp = RespValAddBuilder.create()
                .withHead("BANK", "ORG")
                .withTxn(reqValAddData.getTxn())
                .withResp(reqValAddData, "99", "12345", "John")
                .build();

        assertEquals("FAILURE", resp.getResp().getResult());
        assertEquals("99", resp.getResp().getErrCode());
    }

    @Test
    void testRespValAddBuilderSuccess_MOBILE() throws Exception {
        reqValAddData.getPayee().setAcAddrType("MOBILE");
        List<Detail> mobDetails = new ArrayList<>();
        Detail mobnumDetail = new Detail();
        mobnumDetail.setName(AccountDetailType.MOBNUM);
        mobnumDetail.setValue("9999999999");
        mobDetails.add(mobnumDetail);

        RespValAdd resp = RespValAddBuilder.create()
                .withHead("BANK", "ORG")
                .withTxn(reqValAddData.getTxn())
                .withResp(reqValAddData, "00", "12345", "John")
                .build();

        assertEquals("SUCCESS", resp.getResp().getResult());
        assertEquals("12345", resp.getResp().getAcNum());
        assertEquals("9999999999", resp.getResp().getIFSC());
    }

    @Test
    void testGetAccountDetailsReturnsNull() {
        List<Detail> emptyDetails = new ArrayList<>();
        String result = RespValAddBuilder.getAccountDetails(emptyDetails, AccountDetailType.ACNUM);
        assertNull(result);
    }
    
    public static void main(String[] args) {
    	try {
    		RespTypeValAddr respType = new RespTypeValAddr();
    		String rc = "00";
    		if ("00".equals(rc)) {
    			respType.setResult("SUCCESS");
    		    respType.setApprovalNum("hkgfjsfs");
    			respType.setMaskName(null);
    			
    		} else {
    			respType.setResult("FAILURE");
    			respType.setErrCode(rc);
    		}
			  System.out.println("RespValAdd built successfully: " + new Gson().toJson(respType));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
