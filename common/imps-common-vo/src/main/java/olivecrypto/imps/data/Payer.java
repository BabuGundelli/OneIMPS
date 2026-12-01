package olivecrypto.imps.data;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class Payer {
  public String addr;
  
  public String code;
  
  public String name;
  
  public String seqNum;
  
  public String type;
  
  public String amountCurr;
  
  public String amountValue;
  
  public String aadhaarConsent;
  
  public String identityId;
  
  public String identityType;
  
  public String identityVerifiedName;
  
  public String ratingVerifiedAddress;
  
  public DeviceInfo device;
  
  public String acAddrType;
  
  public String actype;
  
  public String acnum;
  
  public String acifsc;
  
  public String mmid;
  
  public String mobnum;

  public String credSubType = "NA";
  
  public String credType = "PreApproved";
  
  protected boolean canEqual(Object other) {
    return other instanceof Payer;
  }
  public String toString() {
    return "Payer(addr=" + getAddr() + ", code=" + getCode() + ", name=" + getName() + ", seqNum=" + getSeqNum() + ", type=" + getType() + ", amountCurr=" + getAmountCurr() + ", amountValue=" + getAmountValue() + ", aadhaarConsent=" + getAadhaarConsent() + ", identityId=" + getIdentityId() + ", identityType=" + getIdentityType() + ", identityVerifiedName=" + getIdentityVerifiedName() + ", ratingVerifiedAddress=" + getRatingVerifiedAddress() +  ", device=" + String.valueOf(getDevice()) + ", acAddrType=" + getAcAddrType() + ", actype=" + getActype() + ", acnum=" + getAcnum() + ", acifsc=" + getAcifsc() + ", credSubType=" + getCredSubType() + ", credType=" + getCredType()  +", mobnum="+getMobnum() +", mmid="+getMmid()+")";
  }
  
}
