package olivecrypto.imps.data;

import java.util.HashMap;
import java.util.Map;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Setter
@Getter
@NoArgsConstructor
public class Txn {
  public String custRef;
  
  public String id;
  
  public String initiationMode;
  
  public String note;
  
  public String purpose;
  
  public String refId;
  
  public String refUrl;
  
  public String ts;
  
  public String type;
  
  public String subType;
  
  public String initiatedBy;
  
  public String refCategory;
  
  
  protected boolean canEqual(Object other) {
    return other instanceof Txn;
  }
  
  public String toString() {
    return "Txn(custRef=" + getCustRef() + ", id=" + getId() + ", initiationMode=" + getInitiationMode() + ", note=" + getNote() + ", purpose=" + getPurpose() + ", refId=" + getRefId() + ", refUrl=" + getRefUrl() + ", ts=" + getTs() + ", type=" + getType() + ", initiatedBy=" + getInitiatedBy() + ", refCategory=" + getRefCategory() + ", rules=" + String.valueOf(getRules()) + ", riskScoreProvider=" + getRiskScoreProvider() + ", riskScoreType=" + getRiskScoreType() + ", riskScoreValue=" + getRiskScoreValue() + ", orgTxnId=" + getOrgTxnId() + ", orgMsgId=" + getOrgMsgId() + ", orgTxnAmt=" + getOrgTxnAmt() + ", orgTxnDate=" + getOrgTxnDate() + ", pspOrgId=" + getPspOrgId() + ", subType=" + getSubType() + ", valStart=" + getValStart() + ", valEnd=" + getValEnd() + ", action=" + getAction() + ", status=" + getStatus() + ", orgRespCode=" + getOrgRespCode() + ", orgChkTxnId=" + getOrgChkTxnId() + ", orgRrn=" + getOrgRrn() + ")";
  }
  
  public Map<String, String> rules = new HashMap<>();
  
  public String riskScoreProvider;
  
  public String riskScoreType;
  
  public String riskScoreValue;
  
  public String orgTxnId;
  
  public String orgMsgId;
  
  public String orgTxnAmt;
  
  public String orgTxnDate;
  
  public String pspOrgId;
  
  public String valStart;
  
  public String valEnd;
  
  public String action;
  
  public String status;
  
  public String orgRespCode;
  
  public String orgChkTxnId;
  
  public String orgRrn;
  
  public String orgTranType;
  
  public String accountNumber;
  
  public String mmid;
  
  public String ifsc;
  
  public String mobileNumber;
  
  public String acquirerId;
}
