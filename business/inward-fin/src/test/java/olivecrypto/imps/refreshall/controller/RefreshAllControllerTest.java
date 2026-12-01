package olivecrypto.imps.refreshall.controller;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;

import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;

class RefreshAllControllerTest {

    @Test
    void refreshAllPropertyConfigDelegatesToPropertyService() {
        PropertyService propertyService = mock(PropertyService.class);

        String response = new RefreshAllController(propertyService, mock(CbsResponseCodeMapService.class))
                .refreshAllpropertyconfig();

        assertTrue(response.contains("PROPERTYCONFIGSERVICES"));
        verify(propertyService).refreshAll();
    }

    @Test
    void refreshAllCbsResponseCodesDelegatesToCbsService() {
        CbsResponseCodeMapService cbsService = mock(CbsResponseCodeMapService.class);

        String response = new RefreshAllController(mock(PropertyService.class), cbsService)
                .refreshAllcbsrc();

        assertTrue(response.contains("CBSRESPONSECODEMAPSERVICE"));
        verify(cbsService).refreshAll();
    }
}
