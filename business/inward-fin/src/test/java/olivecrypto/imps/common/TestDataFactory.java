package olivecrypto.imps.common;

import java.util.concurrent.atomic.AtomicInteger;

import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.data.DeviceInfo;
import olivecrypto.imps.data.Head;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.Payer;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.msg.PayConstant;
import olivecrypto.imps.msg.TxnSubType;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

public final class TestDataFactory {

    private TestDataFactory() {
    }

    public static ImpsProperties properties() {
        return new ImpsProperties(
                "UBI", "ORG001", "1234", "mux", "http://npci", "http://udir", "http://bene",
                "ACQ001", "UBIN0000001", "note", "channel", "http://meta", 262144,
                "http://ref", "10", "http://udir-ref");
    }

    public static IMPSReqTrace trace() {
        IMPSReqTrace trace = new IMPSReqTrace("TXN001", "REQ");
        trace.contextMap.put("ASYNC_REMAINING", new AtomicInteger(1));
        return trace;
    }

    public static ReqPayData reqPayData(String addressType) {
        ReqPayData data = new ReqPayData();
        data.impsReqTrace = trace();
        data.head = head();
        data.txn = txn(PayConstant.PAY.name(), TxnSubType.CREDIT.name());
        data.payer = payer();
        data.payee = payee(addressType);
        data.amountInPaisa = "10000";
        data.rrn = data.txn.custRef;
        data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog());
        data.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.TXN_SUCESS);
        data.impsReqTrace.contextMap.put(ReqTraceFields.BENENAME, "Beneficiary");
        data.impsReqTrace.contextMap.put(ReqTraceFields.BENEFICIARYACCTYPE, "SAVINGS");
        return data;
    }

    public static ReqChkTxnData reqChkTxnData(String type) {
        ReqChkTxnData data = new ReqChkTxnData();
        data.impsReqTrace = trace();
        data.head = head();
        data.txn = txn(type, TxnSubType.CREDIT.name());
        data.payer = payer();
        data.payee = payee(AddressType.ACCOUNT.name());
        data.amountInPaisa = "10000";
        data.rrn = data.txn.custRef;
        data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog());
        data.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.TXN_SUCESS);
        data.impsReqTrace.contextMap.put(ReqTraceFields.BENEACCOUNT, data.payee.acnum);
        data.impsReqTrace.contextMap.put(ReqTraceFields.BENEFICIARYACCTYPE, "SAVINGS");
        return data;
    }

    public static Head head() {
        Head head = new Head();
        head.msgId = "MSG001";
        head.orgId = "ORG001";
        head.ts = "2026-05-25T10:00:00+05:30";
        return head;
    }

    public static Txn txn(String type, String subType) {
        Txn txn = new Txn();
        txn.id = "TXN001";
        txn.custRef = "123456789012";
        txn.refId = "REF001";
        txn.refCategory = "00";
        txn.note = "test-note";
        txn.type = type;
        txn.subType = subType;
        txn.purpose = "00";
        txn.initiationMode = "00";
        txn.ts = "2026-05-25T10:00:00+05:30";
        txn.orgTxnDate = "2026-05-24T10:00:00+05:30";
        txn.orgTxnId = "ORG-TXN";
        txn.orgRrn = "999999999999";
        txn.orgTxnAmt = "100.00";
        txn.initiatedBy = "BANK";
        txn.acquirerId = "ACQ001";
        return txn;
    }

    public static Payer payer() {
        Payer payer = new Payer();
        payer.name = "Remitter";
        payer.addr = "123456@bank";
        payer.code = "0000";
        payer.seqNum = "1";
        payer.amountCurr = "INR";
        payer.amountValue = "100.00";
        payer.identityId = "1234567890|UBIN0000001";
        payer.actype = "SAVINGS";
        payer.acnum = "1234567890";
        payer.acifsc = "UBIN0000001";
        payer.mmid = "1234567";
        payer.mobnum = "9999999999";
        payer.device = device();
        return payer;
    }

    public static Payee payee(String addressType) {
        Payee payee = new Payee();
        payee.name = "Beneficiary";
        payee.seqNum = "1";
        payee.acAddrType = addressType;
        payee.actype = "SAVINGS";
        payee.acnum = "9876543210";
        payee.acifsc = "UBIN0000002";
        payee.mmid = "1234567";
        payee.mobileNum = "8888888888";
        payee.amountCurr = "INR";
        payee.amountValue = "100.00";
        return payee;
    }

    public static DeviceInfo device() {
        DeviceInfo device = new DeviceInfo();
        device.type = "MOB";
        device.mobile = "9999999999";
        device.cardAccIdCode = "MID001";
        device.cardAccTrId = "TID001";
        return device;
    }

    public static TranLog tranLog() {
        TranLog tranLog = new TranLog();
        tranLog.setMsgId("MSG001");
        tranLog.setResponsecode(ResultCode.TXN_SUCESS);
        tranLog.setCreditaccountnumber("9876543210");
        tranLog.setBeneaccountnumber("9876543210");
        tranLog.setBenename("Beneficiary");
        tranLog.setOriginalTS("2026-05-24T10:00:00+05:30");
        tranLog.setSourceIp("127.0.0.1:8080");
        return tranLog;
    }

    public static UdirVo udirVo(String description) {
        UdirVo vo = new UdirVo();
        vo.adjFlag = "RRC";
        vo.adjCode = "501";
        vo.adjRemarks = "remarks";
        vo.respCode = ResultCode.TXN_SUCESS;
        vo.description = description;
        vo.cbsrc = ResultCode.TXN_SUCESS;
        return vo;
    }
}
