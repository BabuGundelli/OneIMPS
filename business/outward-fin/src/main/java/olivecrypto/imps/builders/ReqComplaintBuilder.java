package olivecrypto.imps.builders;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.udir.Complaint;
import olivecrypto.imps.udir.HeadType;
import olivecrypto.imps.udir.RaiseComplaint;
import olivecrypto.imps.udir.ReqComplaint;
import olivecrypto.imps.udir.Txn;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.MessageUtil;
import olivecrypto.imps.util.UdirUtil;
import olivecrypto.imps.util.Util;

@Slf4j
public class ReqComplaintBuilder {

	private ReqComplaint reqComplaint = new ReqComplaint();

	public ReqComplaintBuilder create() {
		return new ReqComplaintBuilder();
	}

	// preparing head tag
	public ReqComplaintBuilder withHead(String orgid,String bankName) {
		try {
			HeadType head = new HeadType();
			head.setVer(MessageUtil.HEAD_VER);
			head.setTs(DateUtil.getDate().toString());
			head.setOrgId(orgid);
			head.setMsgId(Util.getBankMessageId(bankName));
			head.setProdType(MessageUtil.HEAD_PRODTYPE);
			reqComplaint.setHead(head);
			return this;
		} catch (Exception e) {
			log.error("Exception while preparing head type:", e);
			return null;
		}
	}

	public ReqComplaintBuilder withTxn(String txnId, TranLog tranlog, String refUrl, String type, String orgId) {
		try {
			Txn txn = new Txn();
			txn.setId(txnId);
			txn.setNote("P2AO".equalsIgnoreCase(tranlog.getTraninfo()) ? "P2A" : "P2P");
			txn.setRefUrl(refUrl);
			txn.setType(type != null ? type : "DISPUTE");
			txn.setTs(tranlog.getOriginalTS());
			txn.setOrgTranType("P2AO".equalsIgnoreCase(tranlog.getTraninfo()) ? "P2A" : "P2P");
			txn.setOrgRrn(tranlog.getRrn());
			txn.setOrgTxnAmt(UdirUtil.convertPaisasToRs(tranlog.getAmount().toString()));
			txn.setSubType("PAYER");
			txn.setOrgTxnDate(tranlog.getOriginalTS().split("T")[0]);
			txn.setAcquirerId(tranlog.getAcquirerId() != null ? tranlog.getAcquirerId() : orgId);
			if ("P2A".equalsIgnoreCase(txn.getOrgTranType())) {
				txn.setIfscCode(tranlog.getBeneifsc());
				txn.setAccountNumber(tranlog.getBeneaccountnumber());
			} else {
				txn.setMmid(tranlog.getBenemmid());
				txn.setMobileNumber(tranlog.getBeneMobileNumber());
			}
			reqComplaint.setTxn(txn);
			return this;
		} catch (Exception e) {
			log.error("Exception while preparing Txn error :", e);
		}
		return null;
	}

	public ReqComplaintBuilder withComplaint(RaiseComplaint req, TranLog tranlog) {
		try {
			Complaint complaint = new Complaint();
			complaint.setReqAdjFlag(req.reqadjflag);
			complaint.setReqAdjCode(req.reqadjcode);
			complaint.setReqAdjAmount(UdirUtil.convertPaisasToRs(tranlog.getAmount().toString()));
			reqComplaint.setComplaint(complaint);
			return this;
		} catch (Exception e) {
			log.error("Exception while preparing complaint error :", e);
		}
		return null;
	}

	/*
	 * Validate if all the inputs are set as per the specification
	 */
	public ReqComplaint build() throws MessageBuilderException {

		if (reqComplaint.getHead() == null || reqComplaint.getTxn() == null || reqComplaint.getComplaint() == null) {
			throw new MessageBuilderException("Head, Txn and Complaint sections are mandatory.");
		}
		if (reqComplaint.getTxn().getId() == null || reqComplaint.getComplaint().getReqAdjCode() == null) {
			throw new MessageBuilderException("Txn ID and Complaint adjustment code are mandatory.");
		}
		return reqComplaint;
	}

}
