package olivecrypto.imps.data;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class Head {
  public String msgId;
  
  public String orgId;
  
  public String ts;
  
  public String ver;
  
  public String prodType;
  
  public String callbackEndpointIP;
  
  
  public boolean equals(Object o) {
    if (o == this)
      return true; 
    if (!(o instanceof Head))
      return false; 
    Head other = (Head)o;
    if (!other.canEqual(this))
      return false; 
    Object this$msgId = getMsgId(), other$msgId = other.getMsgId();
    if ((this$msgId == null) ? (other$msgId != null) : !this$msgId.equals(other$msgId))
      return false; 
    Object this$orgId = getOrgId(), other$orgId = other.getOrgId();
    if ((this$orgId == null) ? (other$orgId != null) : !this$orgId.equals(other$orgId))
      return false; 
    Object this$ts = getTs(), other$ts = other.getTs();
    if ((this$ts == null) ? (other$ts != null) : !this$ts.equals(other$ts))
      return false; 
    Object this$ver = getVer(), other$ver = other.getVer();
    if ((this$ver == null) ? (other$ver != null) : !this$ver.equals(other$ver))
      return false; 
    Object this$callbackEndpointIP = getCallbackEndpointIP(), other$callbackEndpointIP = other.getCallbackEndpointIP();
    if ((this$callbackEndpointIP == null) ? (other$callbackEndpointIP != null) : !this$callbackEndpointIP.equals(other$callbackEndpointIP))
      return false; 
    Object this$prodType = getProdType(), other$prodType = other.getProdType();
    return !((this$prodType == null) ? (other$prodType != null) : !this$prodType.equals(other$prodType));
  }
  
  @Override
  public int hashCode() {
      final int prime = 31;
      int result = 1;

      result = prime * result + (msgId == null ? 0 : msgId.hashCode());
      result = prime * result + (orgId == null ? 0 : orgId.hashCode());
      result = prime * result + (ts == null ? 0 : ts.hashCode());
      result = prime * result + (ver == null ? 0 : ver.hashCode());
      result = prime * result + (prodType == null ? 0 : prodType.hashCode());
      result = prime * result + (callbackEndpointIP == null ? 0 : callbackEndpointIP.hashCode());

      return result;
  }
  
  protected boolean canEqual(Object other) {
    return other instanceof Head;
  }
  
  public String toString() {
    return "Head(msgId=" + getMsgId() + ", orgId=" + getOrgId() + ", ts=" + getTs() + ", ver=" + getVer() + ", prodType=" + getProdType() +", callbackEndpointIP="+getCallbackEndpointIP()+ ")";
  }
  
}
