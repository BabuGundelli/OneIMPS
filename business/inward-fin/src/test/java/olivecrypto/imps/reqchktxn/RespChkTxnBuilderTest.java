package olivecrypto.imps.reqchktxn;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.common.TestDataFactory;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.msg.AccountDetailType;
import olivecrypto.imps.msg.AccountType;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.msg.AdjFlagType;
import olivecrypto.imps.msg.PayConstant;
import olivecrypto.imps.msg.RespChkTxn;
import olivecrypto.imps.msg.ResultType;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

class RespChkTxnBuilderTest {

    @Test
    void buildsSuccessfulResponseForAccountCheckStatus() throws Exception {
        ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.PAY.name());

        RespChkTxn response = RespChkTxnBuilder.create()
                .withHead("MSG-OUT", "ORG001")
                .withResp(data, ResultCode.TXN_SUCESS)
                .withTxn(data.txn)
                .build();

        assertEquals(ResultType.SUCCESS.name(), response.getResp().getResult());
        assertEquals(ResultCode.APPROVED, response.getResp().getRef().get(0).getRespCode());
    }

    @Test
    void buildsFailureResponseForMobileCheckStatus() throws Exception {
        ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.PAY.name());
        data.payee = TestDataFactory.payee(AddressType.MOBILE.name());

        RespChkTxn response = RespChkTxnBuilder.create()
                .withHead("MSG-OUT", "ORG001")
                .withResp(data, "12")
                .withTxn(data.txn)
                .build();

        assertEquals(ResultType.FAILURE.name(), response.getResp().getResult());
        assertEquals("0.00", response.getResp().getRef().get(0).getSettAmount());
    }

    @Test
    void buildsUdirResponse() throws Exception {
        ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.AUTOUPDATE.name());

        RespChkTxn response = RespChkTxnBuilder.create()
                .withHead("MSG-OUT", "ORG001")
                .withUdirResp(data, ResultCode.TXN_SUCESS, TestDataFactory.udirVo("SUCCESS"))
                .withTxn(data.txn)
                .build();

        assertEquals("SUCCESS", response.getResp().getResult());
        assertNotNull(response.getResp().getRef().get(0).getApprovalNum());
    }

    @Test
    void buildsResponseWithDefaultAccountTypeAndOrgMessageId() throws Exception {
        ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.DISPUTE_STATUS_CHK.name());
        data.txn.orgMsgId = "ORG-MSG";
        data.impsReqTrace.contextMap.remove(ReqTraceFields.BENEFICIARYACCTYPE);

        RespChkTxn response = RespChkTxnBuilder.create()
                .withHead("MSG-OUT", "ORG001")
                .withResp(data, ResultCode.TXN_SUCESS)
                .withTxn(data.txn)
                .build();

        assertEquals("ORG-MSG", response.getTxn().getOrgMsgId());
        assertEquals("SAVINGS", response.getResp().getRef().get(0).getAccType().name());
    }

    @Test
    void buildsFailedMobileUdirResponseWithDefaultAccountType() throws Exception {
        ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.AUTOUPDATE.name());
        data.payee = TestDataFactory.payee(AddressType.MOBILE.name());
        data.impsReqTrace.contextMap.remove(ReqTraceFields.BENEFICIARYACCTYPE);

        RespChkTxn response = RespChkTxnBuilder.create()
                .withHead("MSG-OUT", "ORG001")
                .withUdirResp(data, "12", TestDataFactory.udirVo("FAILURE"))
                .withTxn(data.txn)
                .build();

        assertEquals("FAILURE", response.getResp().getResult());
        assertEquals(ResultCode.TXN_SUCESS, response.getResp().getErrCode());
        assertEquals("SAVINGS", response.getResp().getRef().get(0).getAccType().name());
    }

    @Test
    void buildRejectsIncompleteBuilder() {
        assertThrows(MessageBuilderException.class, () -> RespChkTxnBuilder.create().build());
    }

    @Test
    void buildRejectsSuccessWithEmptyRefs() {
        ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.PAY.name());
        RespChkTxnBuilder builder = RespChkTxnBuilder.create()
                .withHead("MSG-OUT", "ORG001")
                .withTxn(data.txn);
        RespChkTxn response = (RespChkTxn) ReflectionTestUtils.getField(builder, "respChkTxn");
        RespChkTxn.Resp resp = new RespChkTxn.Resp();
        resp.setResult("SUCCESS");
        response.setResp(resp);

        assertThrows(MessageBuilderException.class, builder::build);
    }

    @Test
    void getAccountDetailsReturnsMatchingValueOrNull() {
        AccountType.Detail detail = new AccountType.Detail();
        detail.setName(AccountDetailType.IFSC);
        detail.setValue("UBIN0000001");

        assertEquals("UBIN0000001", RespChkTxnBuilder.getAccountDetails(List.of(detail), AccountDetailType.IFSC));
        assertNull(RespChkTxnBuilder.getAccountDetails(List.of(detail), AccountDetailType.ACTYPE));
    }

	@Test
	void buildsUdirResponseWithNullAdjFlag() throws Exception {
		ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.AUTOUPDATE.name());
		var vo = TestDataFactory.udirVo("SUCCESS");
		vo.adjFlag = null;
		RespChkTxn response = RespChkTxnBuilder.create().withHead("MSG-OUT", "ORG001").withUdirResp(data, ResultCode.TXN_SUCESS, vo).withTxn(data.txn).build();
		assertEquals(AdjFlagType.BLANK, response.getResp().getRef().get(0).getAdjFlag().value());
	}

	@Test
	void buildsUdirResponseWithEmptyAdjFlag() throws Exception {
		ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.AUTOUPDATE.name());
		var vo = TestDataFactory.udirVo("SUCCESS");
		vo.adjFlag = " ";
		RespChkTxn response = RespChkTxnBuilder.create().withHead("MSG-OUT", "ORG001").withUdirResp(data, ResultCode.TXN_SUCESS, vo).withTxn(data.txn).build();
		assertEquals(AdjFlagType.BLANK, response.getResp().getRef().get(0).getAdjFlag().value());

	}

	@Test
	void buildsUdirResponseWithValidAdjFlag() throws Exception {
		ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.AUTOUPDATE.name());
		var vo = TestDataFactory.udirVo("SUCCESS");
		vo.adjFlag = AdjFlagType.TCC.name();
		RespChkTxn response = RespChkTxnBuilder.create().withHead("MSG-OUT", "ORG001").withUdirResp(data, ResultCode.TXN_SUCESS, vo).withTxn(data.txn).build();
		assertEquals(AdjFlagType.TCC, response.getResp().getRef().get(0).getAdjFlag());
	}
}
