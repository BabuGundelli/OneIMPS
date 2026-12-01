package olivecrypto.imps.common;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class FResult<T> {
  public String code;
  public String result;
  public T data;
  public String request_id;
  public String rrn; 
  public String txndate;
  public String respadjflag;
  public String respadjcode;
  public String respadjamount;
  public String crn;
  public String adjremarks;
  public String txnid;
  public String payload;
  
  public String getTxnid() {
	return txnid;
}
public void setTxnid(String txnid) {
	this.txnid = txnid;
}
public String getRequest_id() {
	return request_id;
}
public void setRequest_id(String request_id) {
	this.request_id = request_id;
}
public String getRrn() {
	return rrn;
}
public void setRrn(String rrn) {
	this.rrn = rrn;
}
public String getTxndate() {
	return txndate;
}
public void setTxndate(String txndate) {
	this.txndate = txndate;
}
public String getRespadjflag() {
	return respadjflag;
}
public void setRespadjflag(String respadjflag) {
	this.respadjflag = respadjflag;
}
public String getRespadjcode() {
	return respadjcode;
}
public void setRespadjcode(String respadjcode) {
	this.respadjcode = respadjcode;
}
public String getRespadjamount() {
	return respadjamount;
}
public void setRespadjamount(String respadjamount) {
	this.respadjamount = respadjamount;
}
public String getCrn() {
	return crn;
}
public void setCrn(String crn) {
	this.crn = crn;
}

  
 
public T getData() {
	return data;
}
public void setData(T data) {
	this.data = data;
}
 
public String getCode() {
	return code;
}
public void setCode(String code) {
	this.code = code;
}
public String getResult() {
	return result;
}
public void setResult(String result) {
	this.result = result;
}
public String getAdjremarks() {
	return adjremarks;
}
public void setAdjremarks(String adjremarks) {
	this.adjremarks = adjremarks;
}

}