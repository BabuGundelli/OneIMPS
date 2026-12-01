package olivecrypto.imps.reqpay;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import olivecrypto.imps.common.TestDataFactory;
import olivecrypto.imps.exception.IMPSException;

class DuplicateTransactionCheckTest {

    @Test
    void implementationsCanRaiseImpsException() {
        DuplicateTransactionCheck check = data -> {
            throw new IMPSException("94", "duplicate");
        };

        assertThrows(IMPSException.class, () -> check.checkDuplicateTxn(TestDataFactory.reqPayData("ACCOUNT")));
    }
}
