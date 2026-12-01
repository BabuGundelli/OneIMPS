package olivecrypto.imps.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.doNothing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.benelookup.service.BeneLookUpService;
import olivecrypto.imps.benenamelookup.BeneLookUpRequest;
import olivecrypto.imps.benenamelookup.BeneLookUpResponse;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.Result;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class BeneLookUpControllerTest {

    @Mock
    private BeneLookUpService beneLookUpService;

    @InjectMocks
    private BeneLookUpController controller;

    private BeneLookUpRequest request;

    @BeforeEach
    void setUp() {
        request = new BeneLookUpRequest();

        // Initial trace (before method overrides it)
        IMPSReqTrace trace = new IMPSReqTrace("OLD_TXN", "OLD_API");
        request.setImpsReqTrace(trace);
    }

    @Test
    void testProcessBeneRequest_Success() {

        String txnId = "TXN123";

        // Mock service behavior
        doNothing().when(beneLookUpService).processRequest(request);

        // Call method
        Result<BeneLookUpResponse> result = controller.processBeneRequest(request, txnId);

        // Assertions
        assertNotNull(result);
        assertNotNull(result.getData());

        BeneLookUpResponse response = (BeneLookUpResponse) result.getData();
        assertEquals("Y", response.getAckflg());
        assertEquals(txnId, response.getTxnid());

        // Verify service call
        verify(beneLookUpService).processRequest(request);

        // Verify trace updated
        assertNotNull(request.getImpsReqTrace());
        assertEquals(txnId, request.getImpsReqTrace().getTxnId());
        assertEquals(ReqTraceFields.REQBENEDETAILS, request.getImpsReqTrace().getApiName());
    }
}