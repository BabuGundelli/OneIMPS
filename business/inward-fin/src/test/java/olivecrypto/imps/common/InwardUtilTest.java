package olivecrypto.imps.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.when;

import java.net.InetAddress;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.dao.service.ExternalMessageService;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.ExternalMessage;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.util.ResultCode;

class InwardUtilTest {

    @Test
    void staticAmountAndTextHelpersTransformValues() {
        assertEquals("10.50", InwardUtil.convertPaisasToRs("1050"));
        assertEquals("1050", InwardUtil.toPaisa("10.50"));
        assertEquals("abc123", InwardUtil.removeSpecialChar("a-b_c!123"));
    }

    @Test
    void displayMessageFormatsExternalTemplate() {
        ExternalMessageService messageService = mock(ExternalMessageService.class);
        ExternalMessage message = new ExternalMessage();
        message.setMessageText("Hello {0}");
        when(messageService.findMessage("src", "key")).thenReturn(message);

        String value = new InwardUtil(mock(PropertyService.class), messageService)
                .displayMessage("src", "key", new Object[] { "World" });

        assertEquals("Hello World", value);
    }

    @Test
    void ipAccessorsAndPostConstructPopulateServerAddress() {
        InwardUtil util = new InwardUtil(mock(PropertyService.class), null);
        ReflectionTestUtils.setField(util, "port", 9090);

        util.inti();
        assertEquals(util.getIpAddress() + ":9090", util.getServerIpPort());

        util.setIpAddress("10.1.1.1");
        assertEquals("10.1.1.1", util.getIpAddress());
        assertEquals("10.1.1.1:9090", util.getServerIpPort());
    }

    @Test
    void postConstructSwallowsHostLookupFailure() throws Exception {
        InwardUtil util = new InwardUtil(mock(PropertyService.class), null);

        try (MockedStatic<InetAddress> mocked = mockStatic(InetAddress.class)) {
            mocked.when(InetAddress::getLocalHost).thenThrow(new RuntimeException("host"));
            util.inti();
        }

        assertNull(util.getIpAddress());
    }

    @Test
    void m1To12RcChangesConvertsForUnconfiguredIfsc() {
        PropertyService propertyService = mock(PropertyService.class);
        when(propertyService.findBySourceAndPropertyName("m1.to.12.enable", "inward"))
                .thenReturn(property("true"));
        when(propertyService.findBySourceAndPropertyName("m1.to.12.enable", "ifsccodes"))
                .thenReturn(property("UBIN0000001"));

        String rc = new InwardUtil(propertyService, null)
                .m1To12RcChanges("HDFC0000001", TestDataFactory.trace(), ResultCode.INVALID_MAS);

        assertEquals(ResultCode.INVALID_TRANSACTION, rc);
    }

    @Test
    void m1To12RcChangesReturnsOriginalWhenDisabledOrAllowed() {
        IMPSReqTrace trace = TestDataFactory.trace();
        PropertyService disabled = mock(PropertyService.class);
        when(disabled.findBySourceAndPropertyName("m1.to.12.enable", "inward")).thenReturn(property("false"));

        assertEquals(ResultCode.INVALID_MAS,
                new InwardUtil(disabled, null).m1To12RcChanges("UBIN0000001", trace, ResultCode.INVALID_MAS));

        PropertyService allowed = mock(PropertyService.class);
        when(allowed.findBySourceAndPropertyName("m1.to.12.enable", "inward")).thenReturn(property("true"));
        when(allowed.findBySourceAndPropertyName("m1.to.12.enable", "ifsccodes")).thenReturn(property("UBIN0000001"));

        InwardUtil util = new InwardUtil(allowed, null);
        ReflectionTestUtils.setField(util, "enableIfsc", "true");
        ReflectionTestUtils.setField(util, "inwardp2p", "true");

        assertEquals(ResultCode.INVALID_MAS,
                util.m1To12RcChanges("UBIN0000001", trace, ResultCode.INVALID_MAS));
    }

    @Test
    void m1To12RcChangesReturnsOriginalWhenP2PConversionDisabled() {
        IMPSReqTrace trace = TestDataFactory.trace();
        trace.apiName = "P2P-MOB";
        PropertyService propertyService = mock(PropertyService.class);
        when(propertyService.findBySourceAndPropertyName("m1.to.12.enable", "inward"))
                .thenReturn(property("true"));
        InwardUtil util = new InwardUtil(propertyService, null);
        ReflectionTestUtils.setField(util, "inwardp2p", "false");

        assertEquals(ResultCode.INVALID_MAS,
                util.m1To12RcChanges("UBIN0000001", trace, ResultCode.INVALID_MAS));
    }

    @Test
    void m1To12RcChangesReturnsInvalidTransactionWhenIfscConversionDisabled() {
        PropertyService propertyService = mock(PropertyService.class);
        when(propertyService.findBySourceAndPropertyName("m1.to.12.enable", "inward"))
                .thenReturn(property("true"));
        InwardUtil util = new InwardUtil(propertyService, null);
        ReflectionTestUtils.setField(util, "enableIfsc", "false");

        assertEquals(ResultCode.INVALID_TRANSACTION,
                util.m1To12RcChanges("UBIN0000001", TestDataFactory.trace(), ResultCode.INVALID_MAS));
    }

    @Test
    void m1To12RcChangesReturnsOriginalWhenIfscListBlank() {
        PropertyService propertyService = mock(PropertyService.class);
        when(propertyService.findBySourceAndPropertyName("m1.to.12.enable", "inward"))
                .thenReturn(property("true"));
        when(propertyService.findBySourceAndPropertyName("m1.to.12.enable", "ifsccodes"))
                .thenReturn(property(""));

        InwardUtil util = new InwardUtil(propertyService, null);
        ReflectionTestUtils.setField(util, "enableIfsc", "true");
        ReflectionTestUtils.setField(util, "inwardp2p", "true");

        assertEquals(ResultCode.INVALID_MAS,
                util.m1To12RcChanges("UBIN0000001", TestDataFactory.trace(), ResultCode.INVALID_MAS));
    }

    @Test
    void m1To12RcChangesHandlesConfigLookupFailure() {
        PropertyService propertyService = mock(PropertyService.class);
        when(propertyService.findBySourceAndPropertyName("m1.to.12.enable", "inward"))
                .thenThrow(new RuntimeException("config"));

        assertEquals(ResultCode.INVALID_MAS,
                new InwardUtil(propertyService, null).m1To12RcChanges("UBIN0000001", TestDataFactory.trace(),
                        ResultCode.INVALID_MAS));
    }

    @Test
    void markAsyncCompletedWaitsForCounter() {
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        data.impsReqTrace.contextMap.put("ASYNC_REMAINING", new AtomicInteger(2));

        new InwardUtil(mock(PropertyService.class), null).markAsyncCompleted(data);

        assertNull(data.impsReqTrace.responsecode);
    }

    @Test
    void markAsyncCompletedCompletesWhenCounterReachesZeroOrTraceEnabled() {
        InwardUtil util = new InwardUtil(mock(PropertyService.class), null);
        ReqPayData counted = TestDataFactory.reqPayData("ACCOUNT");
        counted.impsReqTrace.contextMap.put("ASYNC_REMAINING", new AtomicInteger(1));

        util.markAsyncCompleted(counted);

        ReqPayData traceEnabled = TestDataFactory.reqPayData("ACCOUNT");
        ReflectionTestUtils.setField(util, "traceEnable", true);
        util.markAsyncCompleted(traceEnabled);
    }

    private static PropertyConfiguration property(String value) {
        PropertyConfiguration property = new PropertyConfiguration();
        property.setPropertyValue(value);
        return property;
    }
}
