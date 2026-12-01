package olivecrypto.imps.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccTypeTest {

    @Test
    void fromCodeReturnsFirstMappedAccountType() {
        assertEquals(AccType.SAVINGS, AccType.fromCode("00").orElseThrow());
        assertEquals(AccType.OVERDRAFT, AccType.fromCode("12").orElseThrow());
        assertTrue(AccType.fromCode("99").isEmpty());
    }
}
