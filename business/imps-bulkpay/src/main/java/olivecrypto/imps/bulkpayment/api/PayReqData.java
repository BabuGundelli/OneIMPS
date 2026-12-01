package olivecrypto.imps.bulkpayment.api;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import olivecrypto.imps.bulkpayment.vo.BeneDetails;


public class PayReqData {
	/* From RequestPay Txn*/
	String msgId;
	String txnid;
	
	String pcode;
	
	String stan;
    String rrn;
    String channel;
    String acqId;
    String tranType; 
    
    String mid;
    String tid;
    String deviceType;
    String location;
    
    String mcc;
    /*P2P*/ 
    String beneMobileNumber;
    String beneMMID;
    
    String beneAc;
    String beneIfsc;
    String beneAcType; 
    
    String remiAc;
    String remiAcType;
    String remiMMID;
    String remiIfsc;
    String remiMobileNumber;
    
    String remittorName;
     
    
    String amountInRs;
    /*
     * Added these fields for kotak requirements.
     */
    String purposeCode;
    String subType;
    String refCategory;
    
    
    String institution;
    
    String remarks;
    String purpose;

    
    //TranInfo tranInfo;
    /*
     * For FIR Transactions
     * 
     * */
    String firInsRoute;
    String firInsType;
    String firNameValue;
    String firNameAcNum;
    String firNameIfsc;
    String firPCode;
    String firPNote;
    String firOrgName;
    String firOrgType;
    String firOrgrefNum;
    String firLocation;
    String firCity;
    String firCountry;
    String firGeocode;
    String firBeneName;
    
    String orgTs; // For bank Storing Org Txn Ts useful while doing Chk Txn.
    
    private List<BeneficiaryDetails> beneficiaryDetails;
    
    private Long totalBeneCount;
    
    
    
   
    
//    public String getPAN() {
//        
//        if(beneAcType.equals(AddressType.MOBILE.value())) {                        
//                String nbin = beneMMID.substring(0, 3);
//                String beneMobNum = beneMobileNumber.substring(beneMobileNumber.length()-10);
//            return nbin + "00100" + beneMobNum;
//        }
//        else {                                                
//                String nbin = "0000";
//                if(beneAc.length()>10) {
//                        beneAc =  beneAc.substring(beneAc.length()-10);                                
//                }
//            return nbin + "00100" + beneAc; 
//        }
//
//    }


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


	public String getPcode() {
		return pcode;
	}


	public void setPcode(String pcode) {
		this.pcode = pcode;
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


	public String getChannel() {
		return channel;
	}


	public void setChannel(String channel) {
		this.channel = channel;
	}


	public String getAcqId() {
		return acqId;
	}


	public void setAcqId(String acqId) {
		this.acqId = acqId;
	}


	public String getTranType() {
		return tranType;
	}


	public void setTranType(String tranType) {
		this.tranType = tranType;
	}


	public String getMid() {
		return mid;
	}


	public void setMid(String mid) {
		this.mid = mid;
	}


	public String getTid() {
		return tid;
	}


	public void setTid(String tid) {
		this.tid = tid;
	}


	public String getDeviceType() {
		return deviceType;
	}


	public void setDeviceType(String deviceType) {
		this.deviceType = deviceType;
	}


	public String getLocation() {
		return location;
	}


	public void setLocation(String location) {
		this.location = location;
	}


	public String getMcc() {
		return mcc;
	}


	public void setMcc(String mcc) {
		this.mcc = mcc;
	}


	public String getBeneMobileNumber() {
		return beneMobileNumber;
	}


	public void setBeneMobileNumber(String beneMobileNumber) {
		this.beneMobileNumber = beneMobileNumber;
	}


	public String getBeneMMID() {
		return beneMMID;
	}


	public void setBeneMMID(String beneMMID) {
		this.beneMMID = beneMMID;
	}


	public String getBeneAc() {
		return beneAc;
	}


	public void setBeneAc(String beneAc) {
		this.beneAc = beneAc;
	}


	public String getBeneIfsc() {
		return beneIfsc;
	}


	public void setBeneIfsc(String beneIfsc) {
		this.beneIfsc = beneIfsc;
	}


	public String getBeneAcType() {
		return beneAcType;
	}


	public void setBeneAcType(String beneAcType) {
		this.beneAcType = beneAcType;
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


	public String getRemiMMID() {
		return remiMMID;
	}


	public void setRemiMMID(String remiMMID) {
		this.remiMMID = remiMMID;
	}


	public String getRemiIfsc() {
		return remiIfsc;
	}


	public void setRemiIfsc(String remiIfsc) {
		this.remiIfsc = remiIfsc;
	}


	public String getRemiMobileNumber() {
		return remiMobileNumber;
	}


	public void setRemiMobileNumber(String remiMobileNumber) {
		this.remiMobileNumber = remiMobileNumber;
	}


	public String getRemittorName() {
		return remittorName;
	}


	public void setRemittorName(String remittorName) {
		this.remittorName = remittorName;
	}


	public String getAmountInRs() {
		return amountInRs;
	}


	public void setAmountInRs(String amountInRs) {
		this.amountInRs = amountInRs;
	}


	public String getPurposeCode() {
		return purposeCode;
	}


	public void setPurposeCode(String purposeCode) {
		this.purposeCode = purposeCode;
	}


	public String getSubType() {
		return subType;
	}


	public void setSubType(String subType) {
		this.subType = subType;
	}


	public String getRefCategory() {
		return refCategory;
	}


	public void setRefCategory(String refCategory) {
		this.refCategory = refCategory;
	}


	public String getInstitution() {
		return institution;
	}


	public void setInstitution(String institution) {
		this.institution = institution;
	}


	public String getRemarks() {
		return remarks;
	}


	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}


	public String getPurpose() {
		return purpose;
	}


	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}


	public String getFirInsRoute() {
		return firInsRoute;
	}


	public void setFirInsRoute(String firInsRoute) {
		this.firInsRoute = firInsRoute;
	}


	public String getFirInsType() {
		return firInsType;
	}


	public void setFirInsType(String firInsType) {
		this.firInsType = firInsType;
	}


	public String getFirNameValue() {
		return firNameValue;
	}


	public void setFirNameValue(String firNameValue) {
		this.firNameValue = firNameValue;
	}


	public String getFirNameAcNum() {
		return firNameAcNum;
	}


	public void setFirNameAcNum(String firNameAcNum) {
		this.firNameAcNum = firNameAcNum;
	}


	public String getFirNameIfsc() {
		return firNameIfsc;
	}


	public void setFirNameIfsc(String firNameIfsc) {
		this.firNameIfsc = firNameIfsc;
	}


	public String getFirPCode() {
		return firPCode;
	}


	public void setFirPCode(String firPCode) {
		this.firPCode = firPCode;
	}


	public String getFirPNote() {
		return firPNote;
	}


	public void setFirPNote(String firPNote) {
		this.firPNote = firPNote;
	}


	public String getFirOrgName() {
		return firOrgName;
	}


	public void setFirOrgName(String firOrgName) {
		this.firOrgName = firOrgName;
	}


	public String getFirOrgType() {
		return firOrgType;
	}


	public void setFirOrgType(String firOrgType) {
		this.firOrgType = firOrgType;
	}


	public String getFirOrgrefNum() {
		return firOrgrefNum;
	}


	public void setFirOrgrefNum(String firOrgrefNum) {
		this.firOrgrefNum = firOrgrefNum;
	}


	public String getFirLocation() {
		return firLocation;
	}


	public void setFirLocation(String firLocation) {
		this.firLocation = firLocation;
	}


	public String getFirCity() {
		return firCity;
	}


	public void setFirCity(String firCity) {
		this.firCity = firCity;
	}


	public String getFirCountry() {
		return firCountry;
	}


	public void setFirCountry(String firCountry) {
		this.firCountry = firCountry;
	}


	public String getFirGeocode() {
		return firGeocode;
	}


	public void setFirGeocode(String firGeocode) {
		this.firGeocode = firGeocode;
	}


	public String getFirBeneName() {
		return firBeneName;
	}


	public void setFirBeneName(String firBeneName) {
		this.firBeneName = firBeneName;
	}


	public String getOrgTs() {
		return orgTs;
	}


	public void setOrgTs(String orgTs) {
		this.orgTs = orgTs;
	}


	public List<BeneficiaryDetails> getBeneficiaryDetails() {
		return beneficiaryDetails;
	}


	public void setBeneficiaryDetails(List<BeneficiaryDetails> beneficiaryDetails) {
		this.beneficiaryDetails = beneficiaryDetails;
	}


	public Long getTotalBeneCount() {
		return totalBeneCount;
	}


	public void setTotalBeneCount(Long totalBeneCount) {
		this.totalBeneCount = totalBeneCount;
	}


	public String getDateTime() {
    	SimpleDateFormat formatter = new SimpleDateFormat("yyyymmddHHmmss");
    	Date date = new Date();
    	String currDateTime = formatter.format(date);
        return currDateTime;
    }
    

    public String getDate() {
    	SimpleDateFormat formatter = new SimpleDateFormat("yyyymmdd");
    	Date date = new Date();
    	String currDate = formatter.format(date);
        return currDate;
    }
    
//    public String getAmountInPaisa() {
//    	return MoneyUtil.toPaisa(amountInRs);
//    }
    
  
}
