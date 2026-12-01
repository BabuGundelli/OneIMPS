package olivecrypto.imps.reqpay;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.common.TestDataFactory;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.msg.AccountDetailType;
import olivecrypto.imps.msg.AccountType;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.msg.PayConstant;
import olivecrypto.imps.msg.RespPay;
import olivecrypto.imps.msg.ResultType;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

class RespPayCreditBuilderTest {

    @Test
    void buildsSuccessAccountRespPay() throws Exception {
        ReqPayData data = TestDataFactory.reqPayData(AddressType.ACCOUNT.name());

        RespPay respPay = RespPayCreditBuilder.create()
                .withHead("MSG-OUT", "ORG001")
                .withResp(data, ResultCode.TXN_SUCESS)
                .withTxn(data.txn, data.head.ts)
                .build();

        assertEquals(ResultType.SUCCESS, respPay.getResp().getResult());
        assertEquals(ResultCode.APPROVED, respPay.getResp().getRef().get(0).getRespCode());
        assertNotNull(respPay.getResp().getRef().get(0).getApprovalNum());
    }

    @Test
    void buildsFailureAndDeemedMobileRespPay() throws Exception {
        ReqPayData data = TestDataFactory.reqPayData(AddressType.MOBILE.name());
        data.impsReqTrace.contextMap.put(ReqTraceFields.BENEACCOUNT, "9999999999");
        data.impsReqTrace.contextMap.remove(ReqTraceFields.BENEFICIARYACCTYPE);

        RespPay failure = RespPayCreditBuilder.create()
                .withHead("MSG-OUT", "ORG001")
                .withResp(data, "12")
                .withTxn(data.txn, data.head.ts)
                .build();
        RespPay deemed = RespPayCreditBuilder.create()
                .withHead("MSG-OUT", "ORG001")
                .withResp(data, ResultCode.ISSUER_INOPERATIVE)
                .withTxn(data.txn, data.head.ts)
                .build();

        assertEquals(ResultType.FAILURE, failure.getResp().getResult());
        assertEquals(ResultType.DEEMED, deemed.getResp().getResult());
        assertEquals("0.00", failure.getResp().getRef().get(0).getSettAmount());
        assertEquals("9999999999", failure.getResp().getRef().get(0).getAcNum());
    }

    @Test
    void buildsReversalAndAutoReversalResponses() throws Exception {
        ReqPayData reversal = TestDataFactory.reqPayData(AddressType.ACCOUNT.name());
        reversal.txn.type = PayConstant.AUTOUPDATE.name();
        reversal.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("SUCCESS"));

        RespPay success = RespPayCreditBuilder.create()
                .withHead("MSG-OUT", "ORG001")
                .withReversalResp(reversal, ResultCode.TXN_SUCESS)
                .withTxn(reversal.txn, reversal.head.ts)
                .build();
        RespPay auto = RespPayCreditBuilder.create()
                .withHead("MSG-OUT", "ORG001")
                .withAutoReversalResp(reversal, ResultCode.TXN_SUCESS, TestDataFactory.udirVo("SUCCESS"))
                .withTxn(reversal.txn, reversal.head.ts)
                .build();

        assertEquals(ResultType.SUCCESS, success.getResp().getResult());
        assertEquals(ResultType.SUCCESS, auto.getResp().getResult());
    }

    @Test
    void buildsFailedMobileReversalWithDefaultAccountTypeAndAdjustment() throws Exception {
        ReqPayData data = TestDataFactory.reqPayData(AddressType.MOBILE.name());
        data.txn.type = PayConstant.DISPUTE.name();
        data.impsReqTrace.contextMap.remove(ReqTraceFields.BENEFICIARYACCTYPE);

        RespPay response = RespPayCreditBuilder.create()
                .withHead("MSG-OUT", "ORG001")
                .withReversalResp(data, "12")
                .withTxn(data.txn, data.head.ts)
                .build();

        assertEquals(ResultType.FAILURE, response.getResp().getResult());
        assertEquals("UR", response.getResp().getRef().get(0).getRespCode());
        assertEquals("502", response.getResp().getRef().get(0).getAdjCode());
    }

    @Test
    void buildsFailedMobileAutoReversalWithDefaultAccountType() throws Exception {
        ReqPayData data = TestDataFactory.reqPayData(AddressType.MOBILE.name());
        data.txn.type = PayConstant.DISPUTE.name();
        data.impsReqTrace.contextMap.remove(ReqTraceFields.BENEFICIARYACCTYPE);

        RespPay response = RespPayCreditBuilder.create()
                .withHead("MSG-OUT", "ORG001")
                .withAutoReversalResp(data, "12", TestDataFactory.udirVo("FAILURE"))
                .withTxn(data.txn, data.head.ts)
                .build();

        assertEquals(ResultType.FAILURE, response.getResp().getResult());
        assertNull(response.getResp().getRef().get(0).getApprovalNum());
        assertEquals("0.00", response.getResp().getRef().get(0).getSettAmount());
    }

    @Test
    void buildRejectsInvalidSuccessAndFailurePayloads() {
        ReqPayData successData = TestDataFactory.reqPayData(AddressType.ACCOUNT.name());
        successData.payee.amountValue = "0.00";
        assertThrows(MessageBuilderException.class, () -> RespPayCreditBuilder.create()
                .withHead("MSG-OUT", "ORG001")
                .withResp(successData, ResultCode.TXN_SUCESS)
                .withTxn(successData.txn, successData.head.ts)
                .build());

        ReqPayData failureData = TestDataFactory.reqPayData(AddressType.ACCOUNT.name());
        assertThrows(MessageBuilderException.class, () -> RespPayCreditBuilder.create()
                .withHead("MSG-OUT", "ORG001")
                .withReversalResp(failureData, "12")
                .withTxn(failureData.txn, failureData.head.ts)
                .build());
    }

    @Test
    void buildRejectsMissingLegacyTwoPointZeroTags() throws Exception {
        ReqPayData data = TestDataFactory.reqPayData(AddressType.ACCOUNT.name());
        RespPayCreditBuilder builder = RespPayCreditBuilder.create()
                .withHead("MSG-OUT", "ORG001")
                .withResp(data, ResultCode.TXN_SUCESS)
                .withTxn(data.txn, data.head.ts);
        RespPay response = (RespPay) ReflectionTestUtils.getField(builder, "resp");
        response.getHead().setVer("1.0");
        response.getResp().getRef().get(0).setAcNum(null);

        assertThrows(MessageBuilderException.class, builder::build);
    }

    @Test
    void buildRejectsIncompleteBuilder() {
        assertThrows(MessageBuilderException.class, () -> RespPayCreditBuilder.create().build());
    }

    @Test
    void getAccountDetailsReturnsMatchingValueOrNull() {
        AccountType.Detail detail = new AccountType.Detail();
        detail.setName(AccountDetailType.IFSC);
        detail.setValue("UBIN0000001");

        assertEquals("UBIN0000001", RespPayCreditBuilder.getAccountDetails(List.of(detail), AccountDetailType.IFSC));
        assertNull(RespPayCreditBuilder.getAccountDetails(List.of(detail), AccountDetailType.ACTYPE));
    }
    
    @Test
    void withRespSetsReqMsgIdFromHead() throws Exception {
        ReqPayData data = TestDataFactory.reqPayData(AddressType.ACCOUNT.name());

        RespPay respPay = RespPayCreditBuilder.create()
                .withHead("MSG-OUT", "ORG001")
                .withResp(data, ResultCode.TXN_SUCESS)
                .withTxn(data.txn, data.head.ts)
                .build();

        assertEquals(data.head.msgId, respPay.getResp().getReqMsgId());
    }
    
    @Test
    void withRespLeavesRegNameNullWhenBeneNameNotPresent() throws Exception {
        ReqPayData data = TestDataFactory.reqPayData(AddressType.ACCOUNT.name());

        data.impsReqTrace.contextMap.remove(ReqTraceFields.BENENAME);

        RespPay respPay = RespPayCreditBuilder.create()
                .withHead("MSG-OUT", "ORG001")
                .withResp(data, ResultCode.TXN_SUCESS)
                .withTxn(data.txn, data.head.ts)
                .build();

        assertNull(respPay.getResp().getRef().get(0).getRegName());
    }
    
    @Test
    void withRespSetsRegNameWhenBeneNamePresent() throws Exception {
        ReqPayData data = TestDataFactory.reqPayData(AddressType.ACCOUNT.name());

        data.impsReqTrace.contextMap.put(ReqTraceFields.BENENAME, "TEST USER");

        RespPay respPay = RespPayCreditBuilder.create()
                .withHead("MSG-OUT", "ORG001")
                .withResp(data, ResultCode.TXN_SUCESS)
                .withTxn(data.txn, data.head.ts)
                .build();

        assertEquals("TEST USER",
                respPay.getResp().getRef().get(0).getRegName());
    }
}
