package olivecrypto.imps.data;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class Payee {
  public String addr;
  
  public String code;
  
  public String name;
  
  public String seqNum;
  
  public String type;
  
  public String identityId;
  
  public String identityType;
  
  public String identityVerifiedName;
  
  public String ratingVerifiedAddress;
  
  public DeviceInfo device;
  
  public String acAddrType;
  
  public String actype;
  
  public String acnum;
  
  public String acifsc;
  
  public String amountCurr;
  
  public String amountValue;
  
  public String mmid;
  
  public String mobileNum;
  
  public String merchantGenre;
  
  public String merchantType;
  
  public String mid;
  
  public String onBoardingType;
  
  public String sid;
  
  public String subCode;
  
  public String tid;
  
  public String brand;
  
  public String franchise;
  
  public String legal;
  
  public String ownershipType;
  
  public boolean equals(Object o) {
    if (o == this)
      return true; 
    if (!(o instanceof Payee))
      return false; 
    Payee other = (Payee)o;
    if (!other.canEqual(this))
      return false; 
    Object this$addr = getAddr(), other$addr = other.getAddr();
    if ((this$addr == null) ? (other$addr != null) : !this$addr.equals(other$addr))
      return false; 
    Object this$code = getCode(), other$code = other.getCode();
    if ((this$code == null) ? (other$code != null) : !this$code.equals(other$code))
      return false; 
    Object this$name = getName(), other$name = other.getName();
    if ((this$name == null) ? (other$name != null) : !this$name.equals(other$name))
      return false; 
    Object this$seqNum = getSeqNum(), other$seqNum = other.getSeqNum();
    if ((this$seqNum == null) ? (other$seqNum != null) : !this$seqNum.equals(other$seqNum))
      return false; 
    Object this$type = getType(), other$type = other.getType();
    if ((this$type == null) ? (other$type != null) : !this$type.equals(other$type))
      return false; 
    Object this$identityId = getIdentityId(), other$identityId = other.getIdentityId();
    if ((this$identityId == null) ? (other$identityId != null) : !this$identityId.equals(other$identityId))
      return false; 
    Object this$identityType = getIdentityType(), other$identityType = other.getIdentityType();
    if ((this$identityType == null) ? (other$identityType != null) : !this$identityType.equals(other$identityType))
      return false; 
    Object this$identityVerifiedName = getIdentityVerifiedName(), other$identityVerifiedName = other.getIdentityVerifiedName();
    if ((this$identityVerifiedName == null) ? (other$identityVerifiedName != null) : !this$identityVerifiedName.equals(other$identityVerifiedName))
      return false; 
    Object this$ratingVerifiedAddress = getRatingVerifiedAddress(), other$ratingVerifiedAddress = other.getRatingVerifiedAddress();
    if ((this$ratingVerifiedAddress == null) ? (other$ratingVerifiedAddress != null) : !this$ratingVerifiedAddress.equals(other$ratingVerifiedAddress))
      return false; 
    Object this$device = getDevice(), other$device = other.getDevice();
    if ((this$device == null) ? (other$device != null) : !this$device.equals(other$device))
      return false; 
    Object this$acAddrType = getAcAddrType(), other$acAddrType = other.getAcAddrType();
    if ((this$acAddrType == null) ? (other$acAddrType != null) : !this$acAddrType.equals(other$acAddrType))
      return false; 
    Object this$actype = getActype(), other$actype = other.getActype();
    if ((this$actype == null) ? (other$actype != null) : !this$actype.equals(other$actype))
      return false; 
    Object this$acnum = getAcnum(), other$acnum = other.getAcnum();
    if ((this$acnum == null) ? (other$acnum != null) : !this$acnum.equals(other$acnum))
      return false; 
    Object this$acifsc = getAcifsc(), other$acifsc = other.getAcifsc();
    if ((this$acifsc == null) ? (other$acifsc != null) : !this$acifsc.equals(other$acifsc))
      return false; 
    Object this$amountCurr = getAmountCurr(), other$amountCurr = other.getAmountCurr();
    if ((this$amountCurr == null) ? (other$amountCurr != null) : !this$amountCurr.equals(other$amountCurr))
      return false; 
    Object this$amountValue = getAmountValue(), other$amountValue = other.getAmountValue();
    if ((this$amountValue == null) ? (other$amountValue != null) : !this$amountValue.equals(other$amountValue))
      return false; 
    Object this$merchantGenre = getMerchantGenre(), other$merchantGenre = other.getMerchantGenre();
    if ((this$merchantGenre == null) ? (other$merchantGenre != null) : !this$merchantGenre.equals(other$merchantGenre))
      return false; 
    Object this$merchantType = getMerchantType(), other$merchantType = other.getMerchantType();
    if ((this$merchantType == null) ? (other$merchantType != null) : !this$merchantType.equals(other$merchantType))
      return false; 
    Object this$mid = getMid(), other$mid = other.getMid();
    if ((this$mid == null) ? (other$mid != null) : !this$mid.equals(other$mid))
      return false; 
    Object this$onBoardingType = getOnBoardingType(), other$onBoardingType = other.getOnBoardingType();
    if ((this$onBoardingType == null) ? (other$onBoardingType != null) : !this$onBoardingType.equals(other$onBoardingType))
      return false; 
    Object this$sid = getSid(), other$sid = other.getSid();
    if ((this$sid == null) ? (other$sid != null) : !this$sid.equals(other$sid))
      return false; 
    Object this$subCode = getSubCode(), other$subCode = other.getSubCode();
    if ((this$subCode == null) ? (other$subCode != null) : !this$subCode.equals(other$subCode))
      return false; 
    Object this$tid = getTid(), other$tid = other.getTid();
    if ((this$tid == null) ? (other$tid != null) : !this$tid.equals(other$tid))
      return false; 
    Object this$brand = getBrand(), other$brand = other.getBrand();
    if ((this$brand == null) ? (other$brand != null) : !this$brand.equals(other$brand))
      return false; 
    Object this$franchise = getFranchise(), other$franchise = other.getFranchise();
    if ((this$franchise == null) ? (other$franchise != null) : !this$franchise.equals(other$franchise))
      return false; 
    Object this$legal = getLegal(), other$legal = other.getLegal();
    if ((this$legal == null) ? (other$legal != null) : !this$legal.equals(other$legal))
      return false; 
    Object this$ownershipType = getOwnershipType(), other$ownershipType = other.getOwnershipType();
    return!(this$ownershipType == null) ? (other$ownershipType != null) : !this$ownershipType.equals(other$ownershipType);
  }
  
  @Override
  public int hashCode() {
      final int prime = 31;
      int result = 1;

      result = prime * result + (addr == null ? 0 : addr.hashCode());
      result = prime * result + (code == null ? 0 : code.hashCode());
      result = prime * result + (name == null ? 0 : name.hashCode());
      result = prime * result + (seqNum == null ? 0 : seqNum.hashCode());
      result = prime * result + (type == null ? 0 : type.hashCode());
      result = prime * result + (identityId == null ? 0 : identityId.hashCode());
      result = prime * result + (identityType == null ? 0 : identityType.hashCode());
      result = prime * result + (identityVerifiedName == null ? 0 : identityVerifiedName.hashCode());
      result = prime * result + (ratingVerifiedAddress == null ? 0 : ratingVerifiedAddress.hashCode());
      result = prime * result + (device == null ? 0 : device.hashCode());
      result = prime * result + (acAddrType == null ? 0 : acAddrType.hashCode());
      result = prime * result + (actype == null ? 0 : actype.hashCode());
      result = prime * result + (acnum == null ? 0 : acnum.hashCode());
      result = prime * result + (acifsc == null ? 0 : acifsc.hashCode());
      result = prime * result + (amountCurr == null ? 0 : amountCurr.hashCode());
      result = prime * result + (amountValue == null ? 0 : amountValue.hashCode());
      result = prime * result + (mmid == null ? 0 : mmid.hashCode());
      result = prime * result + (mobileNum == null ? 0 : mobileNum.hashCode());
      result = prime * result + (merchantGenre == null ? 0 : merchantGenre.hashCode());
      result = prime * result + (merchantType == null ? 0 : merchantType.hashCode());
      result = prime * result + (mid == null ? 0 : mid.hashCode());
      result = prime * result + (onBoardingType == null ? 0 : onBoardingType.hashCode());
      result = prime * result + (sid == null ? 0 : sid.hashCode());
      result = prime * result + (subCode == null ? 0 : subCode.hashCode());
      result = prime * result + (tid == null ? 0 : tid.hashCode());
      result = prime * result + (brand == null ? 0 : brand.hashCode());
      result = prime * result + (franchise == null ? 0 : franchise.hashCode());
      result = prime * result + (legal == null ? 0 : legal.hashCode());
      result = prime * result + (ownershipType == null ? 0 : ownershipType.hashCode());

      return result;
  }

  
  protected boolean canEqual(Object other) {
    return other instanceof Payee;
  }
  
  
  public String toString() {
    return "Payee(addr=" + getAddr() + ", code=" + getCode() + ", name=" + getName() + ", seqNum=" + getSeqNum() + ", type=" + getType() + ", identityId=" + getIdentityId() + ", identityType=" + getIdentityType() + ", identityVerifiedName=" + getIdentityVerifiedName() + ", ratingVerifiedAddress=" + getRatingVerifiedAddress() + ", device=" + String.valueOf(getDevice()) + ", acAddrType=" + getAcAddrType() + ", actype=" + getActype() + ", acnum=" + getAcnum() + ", acifsc=" + getAcifsc() + ", amountCurr=" + getAmountCurr() + ", amountValue=" + getAmountValue() + ", merchantGenre=" + getMerchantGenre() + ", merchantType=" + getMerchantType() + ", mid=" + getMid() + ", onBoardingType=" + getOnBoardingType() + ", sid=" + getSid() + ", subCode=" + getSubCode() + ", tid=" + getTid() + ", brand=" + getBrand() + ", franchise=" + getFranchise() + ", legal=" + getLegal() + ", ownershipType=" + getOwnershipType() + ")";
  }

}
