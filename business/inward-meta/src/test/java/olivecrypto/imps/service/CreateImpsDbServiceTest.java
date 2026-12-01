package olivecrypto.imps.service;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqValAddData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.data.Payer;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.domain.NameEnqTranlog;
import olivecrypto.imps.data.DeviceInfo;
import olivecrypto.imps.data.Head;
import olivecrypto.imps.data.service.PropertyService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.net.InetAddress;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CreateImpsDbServiceTest {

    @InjectMocks
    private CreateImpsDbService service;

    @Mock
    private PropertyService propertyService;

    private ReqValAddData reqValAddData;

    @BeforeEach
    void setup() throws Exception {
        MockitoAnnotations.openMocks(this);

        IMPSReqTrace trace = new IMPSReqTrace();
        trace.txnId = "TXN1";
        trace.apiName = "API1";

        Payer payer = new Payer();
        payer.acAddrType = "ACCOUNT";
        payer.identityId = "12345|extra";
        payer.identityVerifiedName = "John Doe";
        payer.code = "MCC123";
        payer.mobnum = "9999999999";
        payer.mmid = "MMID123";
        DeviceInfo device = new DeviceInfo();
        device.cardAccTrId = "TID1";
        device.cardAccIdCode = "MID1";
        device.type = "WEB";
        payer.device = device;
        payer.addr = "ADDR123";

        Head head = new Head();
        head.setMsgId("grfdsa");
        head.setOrgId("NPCI");
        head.setProdType("IMPS");
        head.setTs(new Date()+"");
        head.setVer("2.0");
        Payee payee = new Payee();
        payee.acAddrType = "ACCOUNT";
        payee.name = "Jane Doe";
        payee.acnum = "9876543210";
        payee.acifsc = "IFSC001";
        payee.actype = "SAVINGS";
        payee.mmid = null;
        payee.mobileNum = null;

        Txn txn = new Txn();
        txn.setId("TXNID");
        txn.setCustRef("CUSTREF");
        txn.setRefId("REFID");
        txn.setTs("2025-09-23T12:00:00");

        reqValAddData = new ReqValAddData();
        reqValAddData.impsReqTrace = trace;
        reqValAddData.setPayer(payer);
        reqValAddData.setPayee(payee);
        reqValAddData.setTxn(txn);
        reqValAddData.setHead(head);
    }

    @Test
    void testPostConstruct_setsIpAddress() throws Exception {
        CreateImpsDbService spyService = spy(service);
        spyService.inti();
        assertNotNull(spyService.ipAddress);
    }

    @Test
    void testCreateP2AFlow() {
        NameEnqTranlog result = service.create(reqValAddData);

        assertNotNull(result);
        assertEquals("REFID", result.getStan());
        assertEquals("CUSTREF", result.getRrn());
        assertEquals("John Doe", result.getRemittorName());
        assertEquals("9876543210", result.getBeneAccountNumber());
        assertEquals("IFSC001", result.getBeneIFSC());
        assertEquals("30", result.getTranType());
        assertEquals("P2AI", result.getTranInfo());
    }

    @Test
    void testCreateP2PFlow() {
        reqValAddData.getPayee().mmid = "MMID456";
        reqValAddData.getPayee().mobileNum = "8888888888";

        NameEnqTranlog result = service.create(reqValAddData);

        assertNotNull(result);
        assertEquals("MMID456", result.getBeneMMID());
        assertEquals("8888888888", result.getBeneMobileNumber());
        assertEquals("31", result.getTranType());
        assertEquals("P2PI", result.getTranInfo());
    }

    @Test
    void testCreateWithExceptionHandling() {
        ReqValAddData badReq = spy(reqValAddData);
        doThrow(new RuntimeException("error")).when(badReq).getTxn();

        NameEnqTranlog result = service.create(badReq);

        assertNull(result);
        assertTrue(badReq.impsReqTrace.contextMap.isEmpty() || badReq.impsReqTrace.contextMap.containsKey("DB_OBJECT") == false);
    }
}
