package olivecrypto.imps.bulkpayment.vo;

public class IMPSMessage<T> {
private String key;
private T payLoad;
private String rc;
private String desc;

public String payerCode;
public String payeeCode;
public String payerRevCode;
public String payeeRevCode;
public String beneName;


public Object payerRef;
public Object payeeRef;

public Object resp;
public String ackFailFlag;
public String upirc;

public String cbsResp;

public IMPSMessage(String key, T payLoad) {
	this.key=key;
	this.payLoad=payLoad;
}

public String getKey() {
	return key;
}

public void setKey(String key) {
	this.key = key;
}

public T getPayLoad() {
	return payLoad;
}

public void setPayLoad(T payLoad) {
	this.payLoad = payLoad;
}

public String getRc() {
	return rc;
}

public void setRc(String rc) {
	this.rc = rc;
}

public String getDesc() {
	return desc;
}

public void setDesc(String desc) {
	this.desc = desc;
}

public String getPayerCode() {
	return payerCode;
}

public void setPayerCode(String payerCode) {
	this.payerCode = payerCode;
}

public String getPayeeCode() {
	return payeeCode;
}

public void setPayeeCode(String payeeCode) {
	this.payeeCode = payeeCode;
}

public String getPayerRevCode() {
	return payerRevCode;
}

public void setPayerRevCode(String payerRevCode) {
	this.payerRevCode = payerRevCode;
}

public String getPayeeRevCode() {
	return payeeRevCode;
}

public void setPayeeRevCode(String payeeRevCode) {
	this.payeeRevCode = payeeRevCode;
}

public String getBeneName() {
	return beneName;
}

public void setBeneName(String beneName) {
	this.beneName = beneName;
}

public Object getPayerRef() {
	return payerRef;
}

public void setPayerRef(Object payerRef) {
	this.payerRef = payerRef;
}

public Object getPayeeRef() {
	return payeeRef;
}

public void setPayeeRef(Object payeeRef) {
	this.payeeRef = payeeRef;
}

public Object getResp() {
	return resp;
}

public void setResp(Object resp) {
	this.resp = resp;
}

public String getAckFailFlag() {
	return ackFailFlag;
}

public void setAckFailFlag(String ackFailFlag) {
	this.ackFailFlag = ackFailFlag;
}

public String getUpirc() {
	return upirc;
}

public void setUpirc(String upirc) {
	this.upirc = upirc;
}

public String getCbsResp() {
	return cbsResp;
}

public void setCbsResp(String cbsResp) {
	this.cbsResp = cbsResp;
}


}
