package olivecrypto.imps.bulkpayment.api;

import java.util.List;

import olivecrypto.imps.bulkpayment.vo.ResponseBeneDetails;

public class PayRespData {
	/* From RequestPay Txn*/
	String msgId;
	String txnid;
	
	String stan;
    String rrn;
	
	String reqMsgId;
	String result;
	
    
    String beneName;
    String beneAc;
    String beneAcType;
    String beneIfsc;
    
    String remiName;
    String remiAc;
    String remiAcType;
    String remiIfsc;
    
    String amount;
    String respCode;
    
    String beneApprovalNum;
    
    List<ResponseBeneDetails> responseBeneDetails;

	public String getMsgId() {
		return msgId;
	}

	public void setMsgId(String msgId) {
		this.msgId = msgId;
	}

	public String getTxnid() {
		return txnid;
	}

	public void setTxnid(String txnid) {
		this.txnid = txnid;
	}

	public String getStan() {
		return stan;
	}

	public void setStan(String stan) {
		this.stan = stan;
	}

	public String getRrn() {
		return rrn;
	}

	public void setRrn(String rrn) {
		this.rrn = rrn;
	}

	public String getReqMsgId() {
		return reqMsgId;
	}

	public void setReqMsgId(String reqMsgId) {
		this.reqMsgId = reqMsgId;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public String getBeneName() {
		return beneName;
	}

	public void setBeneName(String beneName) {
		this.beneName = beneName;
	}

	public String getBeneAc() {
		return beneAc;
	}

	public void setBeneAc(String beneAc) {
		this.beneAc = beneAc;
	}

	public String getBeneAcType() {
		return beneAcType;
	}

	public void setBeneAcType(String beneAcType) {
		this.beneAcType = beneAcType;
	}

	public String getBeneIfsc() {
		return beneIfsc;
	}

	public void setBeneIfsc(String beneIfsc) {
		this.beneIfsc = beneIfsc;
	}

	public String getRemiName() {
		return remiName;
	}

	public void setRemiName(String remiName) {
		this.remiName = remiName;
	}

	public String getRemiAc() {
		return remiAc;
	}

	public void setRemiAc(String remiAc) {
		this.remiAc = remiAc;
	}

	public String getRemiAcType() {
		return remiAcType;
	}

	public void setRemiAcType(String remiAcType) {
		this.remiAcType = remiAcType;
	}

	public String getRemiIfsc() {
		return remiIfsc;
	}

	public void setRemiIfsc(String remiIfsc) {
		this.remiIfsc = remiIfsc;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getRespCode() {
		return respCode;
	}

	public void setRespCode(String respCode) {
		this.respCode = respCode;
	}

	public String getBeneApprovalNum() {
		return beneApprovalNum;
	}

	public void setBeneApprovalNum(String beneApprovalNum) {
		this.beneApprovalNum = beneApprovalNum;
	}

	public List<ResponseBeneDetails> getResponseBeneDetails() {
		return responseBeneDetails;
	}

	public void setResponseBeneDetails(List<ResponseBeneDetails> responseBeneDetails) {
		this.responseBeneDetails = responseBeneDetails;
	}
    
    
  
}
