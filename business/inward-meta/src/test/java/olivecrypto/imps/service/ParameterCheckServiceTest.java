package olivecrypto.imps.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.ReqValAddData;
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

    private ReqValAddData getData(String ifsc, String mmid) {

        ReqValAddData data = new ReqValAddData();

        Payee payee = new Payee();
        payee.acifsc = ifsc;
        payee.mmid = mmid;

        data.payee = payee;

        return data;
    }

    @Test
    void ifscCheckSuccess() throws Exception {

        ReqValAddData data = getData("UBIN0001234", "12349999");

        when(propertyService.findBySourceAndPropertyName("BANK", "IFSC"))
                .thenReturn(propertyConfiguration);

        when(propertyConfiguration.getPropertyValue())
                .thenReturn("UBIN,SBIN,HDFC");

        service.ifscCheck(data);
    }

    @Test
    void ifscCheckInvalidIfsc() {

        ReqValAddData data = getData("ICIC0001234", "12349999");

        when(propertyService.findBySourceAndPropertyName("BANK", "IFSC"))
                .thenReturn(propertyConfiguration);

        when(propertyConfiguration.getPropertyValue())
                .thenReturn("UBIN,SBIN");

        assertThrows(IMPSException.class,
                () -> service.ifscCheck(data));
    }

    @Test
    void ifscCheckShortIfsc() {

        ReqValAddData data = getData("UBI", "12349999");

        assertThrows(IMPSException.class,
                () -> service.ifscCheck(data));
    }

    @Test
    void ifscCheckNullIfsc() {

        ReqValAddData data = getData(null, "12349999");

        assertThrows(IMPSException.class,
                () -> service.ifscCheck(data));
    }

    @Test
    void mmidCheckSuccess() throws Exception {

        ReqValAddData data = getData("UBIN0001234", "12349999");

        when(propertyService.findBySourceAndPropertyName("BANK", "MMID"))
                .thenReturn(propertyConfiguration);

        when(propertyConfiguration.getPropertyValue())
                .thenReturn("1234,5678,9999");

        service.mmidCheck(data);
    }

    @Test
    void mmidCheckInvalid() {

        ReqValAddData data = getData("UBIN0001234", "88889999");

        when(propertyService.findBySourceAndPropertyName("BANK", "MMID"))
                .thenReturn(propertyConfiguration);

        when(propertyConfiguration.getPropertyValue())
                .thenReturn("1234,5678");

        assertThrows(IMPSException.class,
                () -> service.mmidCheck(data));
    }

    @Test
    void mmidCheckShortMmid() {

        ReqValAddData data = getData("UBIN0001234", "1234");

        assertThrows(IMPSException.class,
                () -> service.mmidCheck(data));
    }

    @Test
    void mmidCheckNullMmid() {

        ReqValAddData data = getData("UBIN0001234", null);

        assertThrows(IMPSException.class,
                () -> service.mmidCheck(data));
    }
}