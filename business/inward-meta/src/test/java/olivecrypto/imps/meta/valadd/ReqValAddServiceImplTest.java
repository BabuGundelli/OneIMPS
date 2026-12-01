package olivecrypto.imps.meta.valadd;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.ReqValAddData;
import olivecrypto.imps.domain.NameEnqTranlog;
import olivecrypto.imps.service.CreateImpsDbService;

class ReqValAddServiceImplTest {

    @InjectMocks
    private ReqValAddServiceImpl service;

    @Mock
    private BankValAddService bankValAddService;

    @Mock
    private CreateImpsDbService impsDbService;

    private ReqValAddData reqValAddData;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        IMPSReqTrace trace = new IMPSReqTrace();
        trace.txnId = "T1";
        trace.apiName = "API1";

        Payee payee = new Payee();
        payee.setAcAddrType("ACCOUNT"); // default P2A

        reqValAddData = new ReqValAddData();
        reqValAddData.impsReqTrace = trace;
        reqValAddData.setPayee(payee);
    }

    @Test
    void testProcessP2AFlow() {
        when(impsDbService.create(reqValAddData)).thenReturn(new NameEnqTranlog());

        service.process(reqValAddData);

        verify(bankValAddService, times(1)).processP2A(reqValAddData);
        verify(bankValAddService, never()).processP2P(any());
    }

    @Test
    void testProcessP2PFlow() {
        reqValAddData.getPayee().setAcAddrType("MOBILE");
        when(impsDbService.create(reqValAddData)).thenReturn(new NameEnqTranlog());

        service.process(reqValAddData);

        verify(bankValAddService).processP2P(reqValAddData);
    }

    @Test
    void testProcessWhenTypeNull() {
        reqValAddData.getPayee().setAcAddrType("INVALID_TYPE");

        service.process(reqValAddData);

        verifyNoInteractions(bankValAddService);
    }

    @Test
    void testProcessWhenTranlogNull() {
        when(impsDbService.create(reqValAddData)).thenReturn(null);

        service.process(reqValAddData);

        verifyNoInteractions(bankValAddService);
    }

    @Test
    void testProcessUnexpectedType() {
        reqValAddData.getPayee().setAcAddrType("ACCOUNT");
        when(impsDbService.create(reqValAddData)).thenReturn(new NameEnqTranlog());

        // force getType() to return invalid type
        ReqValAddServiceImpl spyService = spy(service);
        doReturn("UNKNOWN").when(spyService).getType(reqValAddData);

        spyService.process(reqValAddData);

        // It should not call either processP2A or processP2P
        verifyNoInteractions(bankValAddService);
    }

    @Test
    void testProcessExceptionCaught() {
        when(impsDbService.create(reqValAddData)).thenThrow(new RuntimeException("DB error"));

        service.process(reqValAddData);

        verifyNoInteractions(bankValAddService);
    }

    @Test
    void testGetTypeException() {
        reqValAddData.getPayee().setAcAddrType("UNKNOWN"); // not a valid enum, causes exception

        String type = service.getType(reqValAddData);

        verifyNoInteractions(bankValAddService);
        assert type == null;
    }
}
