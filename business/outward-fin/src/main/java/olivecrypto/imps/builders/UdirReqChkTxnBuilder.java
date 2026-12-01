package olivecrypto.imps.builders;

import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.udir.HeadType;
import olivecrypto.imps.udir.ReqChkTxn;
import olivecrypto.imps.udir.Txn;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.MessageUtil;
import olivecrypto.imps.util.UdirUtil;
import olivecrypto.imps.util.Util;

@Slf4j
@Component
public class UdirReqChkTxnBuilder {
	
	private ReqChkTxn reqChkTxn = new ReqChkTxn();
	
	public UdirReqChkTxnBuilder create() {
		return new UdirReqChkTxnBuilder();
	}

	// preparing head tag
	public UdirReqChkTxnBuilder withHead(String bankName, String txnid, String orgid) {
		try {
			HeadType head = new HeadType();
			head.setVer(MessageUtil.HEAD_VER);
			head.setTs(DateUtil.getDate().toString());
			head.setOrgId(orgid);
			head.setMsgId(Util.getBankMessageId(bankName));
			head.setProdType(MessageUtil.HEAD_PRODTYPE);
			reqChkTxn.setHead(head);
			return this;
		} catch (Exception e) {
			log.error("{}:: Exception while preparing head type:{}",txnid, e);
			return null;
		}
	}
	// preparing txn tag
	public UdirReqChkTxnBuilder withTxn(String txnId, String refUrl,String orgId,TranLog tranlog,String subType) {
		try {
			if ("TXNDISPUTE".equalsIgnoreCase(subType)) {
				Txn txn = new Txn();
				txn.setId(txnId);
				txn.setNote("P2A");
				txn.setRefUrl(refUrl);
				txn.setTs(tranlog.getOriginalTS());
				txn.setType("ChkTxn");
				txn.setSubType(subType);
				txn.setOrgRrn(tranlog.getRrn());
				txn.setOrgTxnAmt(UdirUtil.convertPaisasToRs(String.valueOf(tranlog.getAmount())));
				txn.setOrgTxnDate(tranlog.getOriginalTS().split("T")[0]);
				txn.setOrgTranType("P2A");
				txn.setAcquirerId(tranlog.getAcquirerId());
				txn.setIfscCode(tranlog.getBeneifsc());
				txn.setAccountNumber(tranlog.getBeneaccountnumber());
				reqChkTxn.setTxn(txn);
			} else {
				Txn payTrans = new Txn();
				payTrans.setId(txnId);
				payTrans.setRefUrl(refUrl);
				payTrans.setType("STATUS");
				reqChkTxn.setTxn(payTrans);
			}

			return this;
		} catch (Exception e) {
			log.error("Exception while preparing txn :{}", e);
			return null;
		}
	}
	// validating mandatory fields before building the final object
	public ReqChkTxn build() throws MessageBuilderException {
		if (reqChkTxn.getHead() == null || reqChkTxn.getTxn() == null) {
			throw new MessageBuilderException("Head and Txn sections are mandatory for ReqChkTxn.");
		}

		if (reqChkTxn.getTxn().getId() == null) {
			throw new MessageBuilderException("Txn ID is mandatory.");
		}

		return reqChkTxn;
	}

}
