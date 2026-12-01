package olivecrypto.imps.common;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.exception.IMPSException;

class ParameterCheckServiceTest {

    @Mock
    private PropertyService propertyService;

    @Mock
    private PropertyConfiguration propertyConfiguration;

    private ParameterCheckService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new ParameterCheckService(propertyService);
    }

    private ReqPayData getData(String amount, String ifsc, String mmid) {

        ReqPayData data = mock(ReqPayData.class);

        Payee payee = new Payee();
        payee.acifsc = ifsc;
        payee.mmid = mmid;

        data.payee = payee;

        when(data.getAmountInPaisa()).thenReturn(amount);

        data.impsReqTrace = mock(IMPSReqTrace.class);

        return data;
    }

    @Test
    void amountCheckSuccess() throws Exception {

        ReqPayData data = getData("100", "UBIN0001", "12345678");

        service.amountCheck(data);

        verify(data.impsReqTrace).addNewEntry("AMOUNT_CHECKED");
    }

    @Test
    void amountCheckInvalid() {

        ReqPayData data = getData("0", "UBIN0001", "12345678");

        assertThrows(IMPSException.class,
                () -> service.amountCheck(data));
    }

    @Test
    void ifscCheckSuccess() throws Exception {

        ReqPayData data = getData("100", "UBIN0001", "12345678");

        when(propertyService.findBySourceAndPropertyName("BANK", "IFSC"))
                .thenReturn(propertyConfiguration);

        when(propertyConfiguration.getPropertyValue())
                .thenReturn("UBIN,SBIN,HDFC");

        service.ifscCheck(data);
    }

    @Test
    void ifscCheckInvalidIfsc() {

        ReqPayData data = getData("100", "ICIC0001", "12345678");

        when(propertyService.findBySourceAndPropertyName("BANK", "IFSC"))
                .thenReturn(propertyConfiguration);

        when(propertyConfiguration.getPropertyValue())
                .thenReturn("UBIN,SBIN,HDFC");

        assertThrows(IMPSException.class,
                () -> service.ifscCheck(data));
    }

    @Test
    void ifscCheckInvalidPrefix() {

        ReqPayData data = getData("100", "UB", "12345678");

        assertThrows(IMPSException.class,
                () -> service.ifscCheck(data));
    }

    @Test
    void mmidCheckSuccess() throws Exception {

        ReqPayData data = getData("100", "UBIN0001", "12349999");

        when(propertyService.findBySourceAndPropertyName("BANK", "MMID"))
                .thenReturn(propertyConfiguration);

        when(propertyConfiguration.getPropertyValue())
                .thenReturn("1234,5678,9999");

        service.mmidCheck(data);
    }

    @Test
    void mmidCheckInvalid() {

        ReqPayData data = getData("100", "UBIN0001", "88889999");

        when(propertyService.findBySourceAndPropertyName("BANK", "MMID"))
                .thenReturn(propertyConfiguration);

        when(propertyConfiguration.getPropertyValue())
                .thenReturn("1234,5678");

        assertThrows(IMPSException.class,
                () -> service.mmidCheck(data));
    }

    @Test
    void mmidCheckInvalidLength() {

        ReqPayData data = getData("100", "UBIN0001", "12");

        assertThrows(IMPSException.class,
                () -> service.mmidCheck(data));
    }

    @Test
    void mmidCheckNull() {

        ReqPayData data = getData("100", "UBIN0001", null);

        assertThrows(IMPSException.class,
                () -> service.mmidCheck(data));
    }
}