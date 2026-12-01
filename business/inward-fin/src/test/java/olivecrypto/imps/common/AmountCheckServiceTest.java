package olivecrypto.imps.common;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.exception.IMPSException;

class AmountCheckServiceTest {

    @Test
    void amountCheckRejectsZeroAmount() {
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        data.amountInPaisa = "0";

        assertThrows(IMPSException.class, () -> new AmountCheckService().amountCheck(data));
    }

    @Test
    void amountCheckAcceptsPositiveAmounts() {
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");

        assertDoesNotThrow(() -> new AmountCheckService().amountCheck(data));
    }

    @Test
    void amountCheckPropagatesBadNumberFormat() {
        ReqPayData data = TestDataFactory.reqPayData("ACCOUNT");
        data.amountInPaisa = "bad";

        assertThrows(NumberFormatException.class, () -> new AmountCheckService().amountCheck(data));
    }
}
