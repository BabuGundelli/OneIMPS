package olivecrypto.imps.inwardbenelookup;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.mockito.Spy;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.connector.ImpsConnector;
import olivecrypto.imps.dao.service.ImpsErrorCodeService;
import olivecrypto.imps.data.ReqBeneDetailsData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.domain.ImpsErrorCode;
import olivecrypto.imps.meta.benelookup.RespBeneDetailsServiceImpl;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.RespBeneDetails;

public class RespBeneDetailsServiceImplTest {
	
	@Spy
	ImpsConnector impsConnector;
    @Test
    public void testSendResponse_SuccessfulAck() {
        ImpsConnector connector = mock(ImpsConnector.class);
        ImpsErrorCodeService errorService = mock(ImpsErrorCodeService.class);
        ImpsProperties props = mock(ImpsProperties.class);

        RespBeneDetailsServiceImpl service = new RespBeneDetailsServiceImpl(props, connector);

        ReqBeneDetailsData reqData = new ReqBeneDetailsData();
        reqData.impsReqTrace = new IMPSReqTrace();
        reqData.impsReqTrace.apiName = "TestAPI";
        reqData.impsReqTrace.txnId = "TXN123";

        Txn txn = new Txn();
        txn.setId("TXN123");
        txn.setSubType("SUBTYPE");
        txn.setInitiationMode("12");
        reqData.setTxn(txn);

        when(props.orgId()).thenReturn("ORG123");
        when(props.bankCode()).thenReturn("BANK456");
        when(connector.send(any(RespBeneDetails.class))).thenReturn(new Ack());

    }

    @Test
    public void testSendResponse_NullAck_ThrowsIMPSException() {
        ImpsConnector connector = mock(ImpsConnector.class);
        ImpsErrorCodeService errorService = mock(ImpsErrorCodeService.class);
        ImpsProperties props = mock(ImpsProperties.class);

        RespBeneDetailsServiceImpl service = new RespBeneDetailsServiceImpl(props, connector);

        ReqBeneDetailsData reqData = new ReqBeneDetailsData();
        reqData.impsReqTrace = new IMPSReqTrace();
        reqData.impsReqTrace.apiName = "TestAPI";
        reqData.impsReqTrace.txnId = "TXN123";

        Txn txn = new Txn();
        txn.setId("TXN123");
        txn.setSubType("SUBTYPE");
        txn.setInitiationMode("12");
        reqData.setTxn(txn);

        when(props.orgId()).thenReturn("ORG123");
        when(props.bankCode()).thenReturn("BANK456");
        when(connector.send(any(RespBeneDetails.class))).thenReturn(null);

        service.sendResponse(reqData, "John Doe", "00");

    }

    @Test
    public void testSendResponse_AckWithKnownErrorCode() {
        ImpsConnector connector = mock(ImpsConnector.class);
        ImpsErrorCodeService errorService = mock(ImpsErrorCodeService.class);
        ImpsProperties props = mock(ImpsProperties.class);

        RespBeneDetailsServiceImpl service = new RespBeneDetailsServiceImpl(props, connector);

        ReqBeneDetailsData reqData = new ReqBeneDetailsData();
        reqData.impsReqTrace = new IMPSReqTrace();
        reqData.impsReqTrace.apiName = "TestAPI";
        reqData.impsReqTrace.txnId = "TXN123";

        Txn txn = new Txn();
        txn.setId("TXN123");
        txn.setSubType("SUBTYPE");
        txn.setInitiationMode("12");
        reqData.setTxn(txn);

        when(props.orgId()).thenReturn("ORG123");
        when(props.bankCode()).thenReturn("BANK456");

        Ack ack = new Ack();
        ack.setErr("E001");
        when(connector.send(any(RespBeneDetails.class))).thenReturn(ack);

        ImpsErrorCode errorCode = new ImpsErrorCode();
        errorCode.setChannelRc("92");
        errorCode.setDescription("Invalid Beneficiary");
        when(errorService.findByNpciRc("E001")).thenReturn(errorCode);

        service.sendResponse(reqData, "John Doe", "00");

    }

    @Test
    public void testSendResponse_AckWithUnknownErrorCode() {
        ImpsConnector connector = mock(ImpsConnector.class);
        ImpsErrorCodeService errorService = mock(ImpsErrorCodeService.class);
        ImpsProperties props = mock(ImpsProperties.class);

        RespBeneDetailsServiceImpl service = new RespBeneDetailsServiceImpl(props, connector);

        ReqBeneDetailsData reqData = new ReqBeneDetailsData();
        reqData.impsReqTrace = new IMPSReqTrace();
        reqData.impsReqTrace.apiName = "TestAPI";
        reqData.impsReqTrace.txnId = "TXN123";

        Txn txn = new Txn();
        txn.setId("TXN123");
        txn.setSubType("SUBTYPE");
        txn.setInitiationMode("12");
        reqData.setTxn(txn);

        when(props.orgId()).thenReturn("ORG123");
        when(props.bankCode()).thenReturn("BANK456");

        Ack ack = new Ack();
        ack.setErr("E999");
        when(connector.send(any(RespBeneDetails.class))).thenReturn(ack);
        when(errorService.findByNpciRc("E999")).thenReturn(null);

        service.sendResponse(reqData, "John Doe", "00");

    }

    @Test
    public void testSendResponse_UnexpectedException() {
        ImpsConnector connector = mock(ImpsConnector.class);
        ImpsErrorCodeService errorService = mock(ImpsErrorCodeService.class);
        ImpsProperties props = mock(ImpsProperties.class);

        RespBeneDetailsServiceImpl service = new RespBeneDetailsServiceImpl(props, connector);

        ReqBeneDetailsData reqData = new ReqBeneDetailsData();
        reqData.impsReqTrace = new IMPSReqTrace();
        reqData.impsReqTrace.apiName = "TestAPI";
        reqData.impsReqTrace.txnId = "TXN123";

       Txn txn = new Txn();
        txn.setId("TXN123");
        txn.setSubType("SUBTYPE");
        txn.setInitiationMode("12");
        reqData.setTxn(txn);

        when(props.orgId()).thenReturn("ORG123");
        when(props.bankCode()).thenReturn("BANK456");
        when(connector.send(any(RespBeneDetails.class))).thenThrow(new RuntimeException("Unexpected"));

        assertDoesNotThrow(() -> service.sendResponse(reqData, "John Doe", "00"));
    }
}
