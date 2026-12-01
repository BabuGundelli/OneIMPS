package olivecrypto.imps.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.service.NamingEnquiryService;

@ExtendWith(MockitoExtension.class)
class NamingEnquiryControllerTest {

    @Mock
    private NamingEnquiryService namingInquiryService;

    @InjectMocks
    private NamingEnquiryController controller;

    private P2ANamingInquiryRequest p2aRequest;
    private P2PNamingEnquiryRequest p2pRequest;

    @BeforeEach
    void setUp() {
        // P2A request
        p2aRequest = new P2ANamingInquiryRequest();
        p2aRequest.reqTrace = new IMPSReqTrace("OLD_TXN", "OLD_API");

        // P2P request
        p2pRequest = new P2PNamingEnquiryRequest();
        p2pRequest.reqTrace = new IMPSReqTrace("OLD_TXN", "OLD_API");
    }

    //  P2A Naming Enquiry Test
    @Test
    void testProcessP2ANamingEnquiry_Success() {
        String txnId = "TXN123";

        doNothing().when(namingInquiryService).processP2ANamingInquiry(p2aRequest);

        P2AResponse response = controller.processP2ANamingEnquiry(p2aRequest, txnId);

        // Assertions
        assertNotNull(response);
        assertEquals("Y", response.getAck());
        assertEquals(txnId, response.getTxnId());

        // Verify service call
        verify(namingInquiryService).processP2ANamingInquiry(p2aRequest);

        // Verify reqTrace updated
        assertNotNull(p2aRequest.reqTrace);
        assertEquals(txnId, p2aRequest.reqTrace.getTxnId());
        assertEquals("P2AReqValAdd", p2aRequest.reqTrace.getApiName());

        // Verify contextMap
        assertNotNull(p2aRequest.reqTrace.contextMap);
        assertEquals(p2aRequest, p2aRequest.reqTrace.contextMap.get("P2AREQUEST"));
    }

    //  P2P Naming Enquiry Test
    @Test
    void testProcessP2PNamingEnquiry_Success() {
        String txnId = "TXN456";

        doNothing().when(namingInquiryService).processP2PNamingInquiry(p2pRequest);

        P2PResponse response = controller.processP2PNamingEnquiry(p2pRequest, txnId);

        // Assertions
        assertNotNull(response);
        assertEquals("Y", response.getAck());
        assertEquals(txnId, response.getTxnId());

        // Verify service call
        verify(namingInquiryService).processP2PNamingInquiry(p2pRequest);

        // Verify reqTrace updated
        assertNotNull(p2pRequest.reqTrace);
        assertEquals(txnId, p2pRequest.reqTrace.getTxnId());
        assertEquals("P2PReqValAdd", p2pRequest.reqTrace.getApiName());

        // Verify contextMap
        assertNotNull(p2pRequest.reqTrace.contextMap);
        assertEquals(p2pRequest, p2pRequest.reqTrace.contextMap.get("P2PNAMINGENQUIRYREQUEST"));
    }
}