package olivecrypto.imps.reqchktxn;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.common.TestDataFactory;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.msg.PayConstant;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

class RespChkTxnBuilderDisputeTest {

    @Test
    void buildsSuccessfulDisputeResponse() throws Exception {
        ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.DISPUTE.name());
        data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("SUCCESS"));

        olivecrypto.imps.udir.RespChkTxn response = RespChkTxnBuilderDispute.create()
                .withHead("MSG-OUT", "ORG001")
                .withResp(data, ResultCode.TXN_SUCESS)
                .withTxn(data)
                .build();

        assertEquals("SUCCESS", response.getResp().getResult());
        assertEquals(ResultCode.TXN_SUCESS, response.getResp().getTxnRespCode());
    }

    @Test
    void buildsFailureDisputeResponse() throws Exception {
        ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.DISPUTE.name());
        data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("FAILURE"));

        olivecrypto.imps.udir.RespChkTxn response = RespChkTxnBuilderDispute.create()
                .withHead("MSG-OUT", "ORG001")
                .withResp(data, "91")
                .withTxn(data)
                .build();

        assertEquals("FAILURE", response.getResp().getResult());
    }

    @Test
    void buildsMobileFailureDisputeResponseWithAdjustmentFromUdirVo() throws Exception {
        ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.AUTOUPDATE.name());
        data.payee = TestDataFactory.payee(AddressType.MOBILE.name());
        data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, TestDataFactory.udirVo("FAILURE"));

        olivecrypto.imps.udir.RespChkTxn response = RespChkTxnBuilderDispute.create()
                .withHead("MSG-OUT", "ORG001")
                .withResp(data, "12")
                .withTxn(data)
                .build();

        assertEquals("8888888888", response.getResp().getRef().get(0).getMobileNumber());
        assertEquals("RRC", response.getResp().getRef().get(0).getAdjFlag());
    }

    @Test
    void buildRejectsIncompleteBuilder() {
        assertThrows(MessageBuilderException.class, () -> RespChkTxnBuilderDispute.create().build());
    }

    @Test
    void buildRejectsSuccessWithEmptyRefs() {
        ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.DISPUTE.name());
        RespChkTxnBuilderDispute builder = RespChkTxnBuilderDispute.create()
                .withHead("MSG-OUT", "ORG001")
                .withTxn(data);
        olivecrypto.imps.udir.RespChkTxn response =
                (olivecrypto.imps.udir.RespChkTxn) ReflectionTestUtils.getField(builder, "respChkTxn");
        olivecrypto.imps.udir.RespChkTxn.Resp resp = new olivecrypto.imps.udir.RespChkTxn.Resp();
        resp.setResult("SUCCESS");
        response.setResp(resp);

        assertThrows(MessageBuilderException.class, builder::build);
    }
}
