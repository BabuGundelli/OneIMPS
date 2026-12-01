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

import olivecrypto.imps.p2A.P2AEnquiryRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2Fir.P2AFirEnquiryRequest;
import olivecrypto.imps.p2Fir.P2FirResponse;
import olivecrypto.imps.p2P.P2PEnquiryRequest;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.service.EnquiryService;
import olivecrypto.imps.service.P2AFirEnquiryService;

@ExtendWith(MockitoExtension.class)
class EnquiryControllerTest {

    @Mock
    private EnquiryService enquiryService;

    @Mock
    private P2AFirEnquiryService p2AFirEnquiryService;

    @InjectMocks
    private EnquiryController controller;

    private P2AEnquiryRequest p2aRequest;
    private P2PEnquiryRequest p2pRequest;
    private P2AFirEnquiryRequest firRequest;

    @BeforeEach
    void setup() {
        // P2A request
        p2aRequest = new P2AEnquiryRequest();
        p2aRequest.txnid="REQ_TXN";
        p2aRequest.requestid="REQ1";

        // P2P request
        p2pRequest = new P2PEnquiryRequest();
        p2pRequest.txnid="REQ_TXN";
        p2pRequest.requestid="REQ2";

        // FIR request
        firRequest = new P2AFirEnquiryRequest();
        firRequest.txnid="REQ_TXN";
        firRequest.requestid="REQ3";
    }

    //  P2A Enquiry Test
    @Test
    void testProcessP2AEnquiry_Success() {
        String txnId = "TXN123";

        doNothing().when(enquiryService).processP2AEnquiry(p2aRequest);

        P2AResponse response = controller.processP2AEnquiry(p2aRequest, txnId);

        assertNotNull(response);
        assertEquals("Y", response.getAck());
        assertEquals(txnId, response.getTxnId());

        verify(enquiryService).processP2AEnquiry(p2aRequest);

    }

    //  P2P Enquiry Test
    @Test
    void testProcessP2PEnquiry_Success() {
        String txnId = "TXN456";

        doNothing().when(enquiryService).processP2PEnquiry(p2pRequest);

        P2PResponse response = controller.processP2AEnquiry(p2pRequest, txnId);

        assertNotNull(response);
        assertEquals("Y", response.getAck());
        assertEquals(txnId, response.getTxnId());

        verify(enquiryService).processP2PEnquiry(p2pRequest);

    }

    //  P2A FIR Enquiry Test
    @Test
    void testProcessP2AFirEnquiry_Success() {
        String txnId = "TXN789";

        doNothing().when(p2AFirEnquiryService).processP2AFirEnquiry(firRequest);

        P2FirResponse response = controller.processP2AFirEnquiry(firRequest, txnId);

        assertNotNull(response);
        assertEquals("Y", response.getResult());
        assertEquals(txnId, response.getTxnId());

        verify(p2AFirEnquiryService).processP2AFirEnquiry(firRequest);

    }
}