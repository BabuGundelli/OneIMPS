package olivecrypto.imps.service.test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.service.DailyMaxLimitsValidation;
import olivecrypto.imps.util.ReqTraceFields;

class DailyMaxLimitsValidationTest {

    @Mock
    private PropertyService propertyService;

    @InjectMocks
    private DailyMaxLimitsValidation service;

    private IMPSReqTrace trace;
    private TranLog tranLog;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();

        tranLog = new TranLog();
        trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
    }

    // =====================================================
    // SUCCESS CASE (amount within limit)
    // =====================================================
    @Test
    void testValidateDailyMaxLimits_withinLimit() throws Exception {

        // Arrange
        tranLog.setAmount(5000);

        when(propertyService.findBySourceAndPropertyName("NPCI", "dailyMaxLimitCheck"))
                .thenReturn(mockProperty("10000"));

        // Act (no exception expected)
        service.validateDailyMaxLimits(trace);

        // Assert
        assertTrue(true); // method executed successfully
    }

    // =====================================================
    // EXCEPTION CASE (amount exceeds limit)
    // =====================================================
    @Test
    void testValidateDailyMaxLimits_exceedsLimit() {

        // Arrange
        tranLog.setAmount(15000);

        when(propertyService.findBySourceAndPropertyName("NPCI", "dailyMaxLimitCheck"))
                .thenReturn(mockProperty("10000"));

        // Act + Assert
        assertThrows(IMPSException.class, () -> {
            service.validateDailyMaxLimits(trace);
        });
    }

    // =====================================================
    // EDGE CASE (amount equal to limit)
    // =====================================================
    @Test
    void testValidateDailyMaxLimits_equalLimit() throws Exception {

        tranLog.setAmount(10000);

        when(propertyService.findBySourceAndPropertyName("NPCI", "dailyMaxLimitCheck"))
                .thenReturn(mockProperty("10000"));

        service.validateDailyMaxLimits(trace);

        //  no exception expected
        assertTrue(true);
    }

    // =====================================================
    // HELPER METHOD
    // =====================================================
    private PropertyConfiguration mockProperty(String value) {
        PropertyConfiguration p = new PropertyConfiguration();
        p.setPropertyValue(value);
        return p;
    }
}