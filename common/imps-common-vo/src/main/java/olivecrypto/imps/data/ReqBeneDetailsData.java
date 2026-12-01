package olivecrypto.imps.data;

import java.util.Map;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.msg.AccountDetailType;
import olivecrypto.imps.msg.ReqBeneDetails;
@Setter
@Getter
@NoArgsConstructor
public class ReqBeneDetailsData {
  public ReqBeneDetails reqBeneDetails;
  
  public IMPSReqTrace impsReqTrace;
  
  public Head head;
  
  public Txn txn;
  
  public String remitterAddr;
  
  public String remitterName;
  
  public String remittertype;
  
  public String beneAccontNum;
  
  public String beneIFSC;
  
  public String beneAccountType;
  
  public ReqBeneDetailsData(ReqBeneDetails reqBeneDetails, IMPSReqTrace impsReqTrace) {
    this.reqBeneDetails = reqBeneDetails;
    this.impsReqTrace = impsReqTrace;
    this.head = IMPSDataUtil.getHead(reqBeneDetails.getHead());
    this.txn = IMPSDataUtil.getTxn(reqBeneDetails.getTxn());
    if (reqBeneDetails.getRemitter() != null) {
    	this.remitterAddr = reqBeneDetails.getRemitter().getAddr();
    	this.remitterName = reqBeneDetails.getRemitter().getName();
    	this.remittertype = reqBeneDetails.getRemitter().getType();
    }
    if (reqBeneDetails.getBeneficiary() != null) {
    	Map<AccountDetailType, String> map = IMPSDataUtil.getBeneAcDetailMap(reqBeneDetails.getBeneficiary().getAc());

    	this.beneAccontNum = map.get(AccountDetailType.ACNUM);
    	this.beneIFSC = map.get(AccountDetailType.IFSC);
    	this.beneAccountType = map.get(AccountDetailType.ACTYPE);
    } 
  }
  
}
