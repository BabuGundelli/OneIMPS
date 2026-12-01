package olivecrypto.imps.bulkpayment.model;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.TableGenerator;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/*
 * http://blog.eyallupu.com/2011/01/hibernatejpa-identity-generators.html
 */
@Entity
@Table(name = "tbl_tranlog")
public class TranLogOutward implements java.io.Serializable, Cloneable {

	private static final long serialVersionUID = -2330170385304087740L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "tbl-gen")
	@TableGenerator(name = "tbl-gen", pkColumnName = "entity_name", allocationSize = 50, table = "tbl_id_gen")	
//	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id", nullable = false)
	private Long id;
	
	@Column(name = "source")
	private String source;

	@Column(name = "txndate")
	@Temporal(TemporalType.TIMESTAMP)
	private Date txnDate;

	@Column(name = "messagetype")
	private String messageType; //

	@Column(name = "processingcode")
	private String processingCode;
	/*
	 * P2P,P2PO,P2PI P2A,P2AO,P2AI CIP,CIPO,CIPI MIP,MIPO,MIPI
	 */
	@Column(name = "traninfo")
	private String tranInfo;

	@Column(name = "trantype")
	private String tranType;

//	@Column(name = "amount")
//	private Long amount;
	
	@Column(name = "amount")
	private BigDecimal amount;

	@Column(name = "merchantid")
	private String merchantId;

	@Column(name = "mid")
	private String mid;

	@Column(name = "tid")
	private String tid;

	@Column(name = "rrn")
	private String rrn;

	@Column(name = "stan")
	private String stan;

	@Column(name = "responsecode")
	private String responseCode;

	@Column(name = "auxmid")
	private String auxmid;

	@Column(name = "auxtid")
	private String auxtid;

	@Column(name = "auxrrn")
	private String auxrrn;

	@Column(name = "auxstan")
	private String auxstan;

	@Column(name = "auxrc")
	private String auxrc;

	@Column(name = "channel")
	private String tranChannel;
	// Bene Details
	@Column(name = "bene_mobile")
	private String beneMobileNumber;

	@Column(name = "benemmid")
	private String beneMMID;

	@Column(name = "beneaccountnumber")
	private String beneAccountNumber;

	@Column(name = "benename")
	private String beneName;

	@Column(name = "beneifsc")
	private String beneIFSC;
	
	@Column(name = "beneaadhar")
	private String beneAadhar;
	
	@Column(name = "msp_id")
	private String mspId;

	@Column(name = "mcc")
	private String mcc;

	// Remittor Details
	@Column(name = "remittor_mobile")
	private String remittorMobileNumber;

	@Column(name = "remittormmid")
	private String remittorMMID;

	@Column(name = "remittoraccountnumber")
	private String remittorAccountNumber;

	@Column(name = "remittorname")
	private String remittorName;

	@Column(name = "remarks")
	private String remarks;

	@Column(name = "creditaccountnumber")
	private String creditAccountNumber;

	@Column(name = "debitaccountnumber")
	private String debitAccountNumber;

	@Column(name = "merchantrefnumber")
	private String merchantRefNumber;// Could be External Ref number
	
	/* Settlement date for the transaction */
	@Column(name = "settlementdate")
	@Temporal(TemporalType.DATE)
	private Date settlementDate;

	@Column(name = "postingdate")
	@Temporal(TemporalType.DATE)
	private Date postingDate;

	@Column(name = "postingstatus")
	private String postingStatus;

	@Column(name = "postingstatus2")
	private String postingStatus2;

	@Column(name = "reversalrequired")
	private String reversalRequired = "N";

	@Column(name = "isreversed")
	private boolean isReversed = false;

	@Column(name = "prevtranid")
	private Long prevTranId;

	@Column(name = "reconid")
	private Long reconId;

	@Column(name = "duration")
	private long duration;

	@Column(name = "outstanding")
	private long outStanding;

	@Column(name = "status")
	private String status;

	@Column(name = "failurecode")
	private String failureCode;

	@Column(name = "authcode")
	private String authCode;

	@Column(name = "auxauthcode")
	private String auxAuthCode;
	// private String paymentRefNumber;

	@Column(name = "failurereason")
	private String failureReason;

	@Column(name = "requestid")
	private String requestId;

	@Column(name = "beneid")
	private String beneId;

	@Column(name = "remittorid")
	private String remittorId;

	// Foreign Inward Remittance Related stuff
	@Column(name = "correspondent_bank_ifsc")
	private String correspondentBankIfsc;

	@Column(name = "respondent_account_no")
	private String respondentAccountNo;

	@Column(name = "respondent_name")
	private String respondentName;

	@Column(name = "originator_name")
	private String originatorName;

	@Column(name = "originator_id")
	private String originatorId;

	@Column(name = "originator_address")
	private String originatorAddress;

	@Column(name = "beneficiary_customer_name")
	private String beneficiaryCustomerName;

	@Column(name = "purpose_code")
	private String purposeCode;
	
	@Column(name = "sent_to_npci")
	private String sentToNpci = "NO";
	
	@Column(name = "is_late_good")
	private String isLateGood;
	
	@Column(name = "acq_id")
	private String acquirerId;
	
	@Column(name = "tenant")
	private String tenant;
	
	@Column(name = "remittornbin")
	private String remittorNbin;
	
	
	  @Column(name = "modified_date")
	  @Temporal(TemporalType.TIMESTAMP)
	  private Date modifiedDate;
	 
	  @Column(name = "modified_desc")
	  private String modifiedDescription;

	  @Column(name = "TXNID")
      private String txnid;
      @Column(name = "MSGID")
      private String msgId;
      @Column(name = "INITIATION_MODE")
      private String initiationMode;
      @Column(name = "PURPOSE")
      private String purpose;
      @Column(name = "SUB_TYPE")
      private String subType;
      
      @Column(name="ORIGINAL_TS")
      private String originalTS;
      
      @Column(name="REF_CATEGORY")
      private String refCategory;
      
      @Column(name="REMI_IFSC")
      private String remitterIFSC;
      
      @Column(name="REMI_ACC_TYPE")
      private String remitterAcctype;
      
      @Column(name="REMITTER_LOCATION")
      private String remitterLocation;
      
      @Column(name="REMITTER_PINCODE")
      private String remitterPincode;
      
      @Column(name="SERVER_IP")
      private String serverIp;
      
      @Column(name="CreditCard")
      private String isCreditCard;
      
      //Bulk Payments Changes
      @Column(name="SEQ_ID")
      private String seqId;
      
      @Column(name = "parentid")
      private Long parantId;
      
      @Column(name = "totalbenecount")
      private Long totalBeneCount;
      
      @Column(name = "PARENT_RRN")
      private String parentRrn;
	

	public String getTxnid() {
		return txnid;
	}

	public void setTxnid(String txnid) {
		this.txnid = txnid;
	}

	public String getMsgId() {
		return msgId;
	}

	public void setMsgId(String msgId) {
		this.msgId = msgId;
	}

	public String getInitiationMode() {
		return initiationMode;
	}

	public void setInitiationMode(String initiationMode) {
		this.initiationMode = initiationMode;
	}

	public String getPurpose() {
		return purpose;
	}

	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}

	public String getSubType() {
		return subType;
	}

	public void setSubType(String subType) {
		this.subType = subType;
	}

	public String getOriginalTS() {
		return originalTS;
	}

	public void setOriginalTS(String originalTS) {
		this.originalTS = originalTS;
	}

	public String getRefCategory() {
		return refCategory;
	}

	public void setRefCategory(String refCategory) {
		this.refCategory = refCategory;
	}

	public String getRequestId() {
		return requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public String getBeneId() {
		return beneId;
	}

	public void setBeneId(String beneId) {
		this.beneId = beneId;
	}

	public String getRemittorId() {
		return remittorId;
	}

	public void setRemittorId(String remittorId) {
		this.remittorId = remittorId;
	}

	public TranLogOutward() {
	}

	public String getAuthCode() {
		return authCode;
	}

	public void setAuthCode(String authCode) {
		this.authCode = authCode;
	}

	public String getAuxAuthCode() {
		return auxAuthCode;
	}

	public void setAuxAuthCode(String auxAuthCode) {
		this.auxAuthCode = auxAuthCode;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public Date getTxnDate() {
		return txnDate;
	}

	public void setTxnDate(Date txnDate) {
		this.txnDate = txnDate;
	}

	public String getMessageType() {
		return messageType;
	}

	public void setMessageType(String messageType) {
		this.messageType = messageType;
	}

	public String getProcessingCode() {
		return processingCode;
	}

	public void setProcessingCode(String processingCode) {
		this.processingCode = processingCode;
	}

	public String getTranInfo() {
		return tranInfo;
	}

	public void setTranInfo(String tranInfo) {
		this.tranInfo = tranInfo;
	}

	public String getTranType() {
		return tranType;
	}

	public void setTranType(String tranType) {
		this.tranType = tranType;
	}
//
//	public Long getAmount() {
//		return amount;
//	}
//
//	public void setAmount(Long amount) {
//		this.amount = amount;
//	}
	
	
	

	public String getMid() {
		return mid;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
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

	public String getRrn() {
		return rrn;
	}

	public void setRrn(String rrn) {
		this.rrn = rrn;
	}

	public String getStan() {
		return stan;
	}

	public void setStan(String stan) {
		this.stan = stan;
	}

	public String getAuxmid() {
		return auxmid;
	}

	public void setAuxmid(String auxmid) {
		this.auxmid = auxmid;
	}

	public String getAuxtid() {
		return auxtid;
	}

	public void setAuxtid(String auxtid) {
		this.auxtid = auxtid;
	}

	public String getAuxrrn() {
		return auxrrn;
	}

	public void setAuxrrn(String auxrrn) {
		this.auxrrn = auxrrn;
	}

	public String getAuxstan() {
		return auxstan;
	}

	public void setAuxstan(String auxstan) {
		this.auxstan = auxstan;
	}

	public String getAuxrc() {
		return auxrc;
	}

	public void setAuxrc(String auxrc) {
		this.auxrc = auxrc;
	}

	public String getTranChannel() {
		return tranChannel;
	}

	public void setTranChannel(String tranChannel) {
		this.tranChannel = tranChannel;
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

	public String getBeneAccountNumber() {
		return beneAccountNumber;
	}

	public void setBeneAccountNumber(String beneAccountNumber) {
		this.beneAccountNumber = beneAccountNumber;
	}

	public String getBeneName() {
		return beneName;
	}

	public void setBeneName(String beneName) {
		this.beneName = beneName;
	}

	public String getBeneIFSC() {
		return beneIFSC;
	}

	public void setBeneIFSC(String beneIFSC) {
		this.beneIFSC = beneIFSC;
	}

	public String getRemittorMobileNumber() {
		return remittorMobileNumber;
	}

	public void setRemittorMobileNumber(String remittorMobileNumber) {
		this.remittorMobileNumber = remittorMobileNumber;
	}

	public String getRemittorMMID() {
		return remittorMMID;
	}

	public void setRemittorMMID(String remittorMMID) {
		this.remittorMMID = remittorMMID;
	}

	public String getRemittorAccountNumber() {
		return remittorAccountNumber;
	}

	public void setRemittorAccountNumber(String remittorAccountNumber) {
		this.remittorAccountNumber = remittorAccountNumber;
	}

	public String getRemittorName() {
		return remittorName;
	}

	public void setRemittorName(String remittorName) {
		this.remittorName = remittorName;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getCreditAccountNumber() {
		return creditAccountNumber;
	}

	public void setCreditAccountNumber(String creditAccountNumber) {
		this.creditAccountNumber = creditAccountNumber;
	}

	public String getDebitAccountNumber() {
		return debitAccountNumber;
	}

	public void setDebitAccountNumber(String debitAccountNumber) {
		this.debitAccountNumber = debitAccountNumber;
	}

	public String getMerchantRefNumber() {
		return merchantRefNumber;
	}

	public void setMerchantRefNumber(String merchantRefNumber) {
		this.merchantRefNumber = merchantRefNumber;
	}

	public Date getSettlementDate() {
		return settlementDate;
	}

	public void setSettlementDate(Date settlementDate) {
		this.settlementDate = settlementDate;
	}

	public Date getPostingDate() {
		return postingDate;
	}

	public void setPostingDate(Date postingDate) {
		this.postingDate = postingDate;
	}

	public String getPostingStatus() {
		return postingStatus;
	}

	public void setPostingStatus(String postingStatus) {
		this.postingStatus = postingStatus;
	}

	public String getPostingStatus2() {
		return postingStatus2;
	}

	public void setPostingStatus2(String postingStatus2) {
		this.postingStatus2 = postingStatus2;
	}

	public String getReversalRequired() {
		return reversalRequired;
	}

	public void setReversalRequired(String reversalRequired) {
		this.reversalRequired = reversalRequired;
	}

	public boolean isReversed() {
		return isReversed;
	}

	public void setReversed(boolean isReversed) {
		this.isReversed = isReversed;
	}

	public Long getPrevTranId() {
		return prevTranId;
	}

	public void setPrevTranId(Long prevTranId) {
		this.prevTranId = prevTranId;
	}

	public Long getReconId() {
		return reconId;
	}

	public void setReconId(Long reconId) {
		this.reconId = reconId;
	}

	public long getDuration() {
		return duration;
	}

	public void setDuration(long duration) {
		this.duration = duration;
	}

	public long getOutStanding() {
		return outStanding;
	}

	public void setOutStanding(long outStanding) {
		this.outStanding = outStanding;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getFailureCode() {
		return failureCode;
	}

	public void setFailureCode(String failureCode) {
		this.failureCode = failureCode;
	}

	public String getFailureReason() {
		return failureReason;
	}

	public void setFailureReason(String failureReason) {
		this.failureReason = failureReason;
	}

	public String getResponseCode() {
		return responseCode;
	}

	public void setResponseCode(String responseCode) {
		this.responseCode = responseCode;
	}

	public String getMcc() {
		return mcc;
	}

	public void setMcc(String mcc) {
		this.mcc = mcc;
	}

	public String getMerchantId() {
		return merchantId;
	}

	public void setMerchantId(String merchantId) {
		this.merchantId = merchantId;
	}

	public String getCorrespondentBankIfsc() {
		return correspondentBankIfsc;
	}

	public void setCorrespondentBankIfsc(String correspondentBankIfsc) {
		this.correspondentBankIfsc = correspondentBankIfsc;
	}

	public String getRespondentAccountNo() {
		return respondentAccountNo;
	}

	public void setRespondentAccountNo(String respondentAccountNo) {
		this.respondentAccountNo = respondentAccountNo;
	}

	public String getRespondentName() {
		return respondentName;
	}

	public void setRespondentName(String respondentName) {
		this.respondentName = respondentName;
	}

	public String getOriginatorName() {
		return originatorName;
	}

	public void setOriginatorName(String originatorName) {
		this.originatorName = originatorName;
	}

	public String getOriginatorId() {
		return originatorId;
	}

	public void setOriginatorId(String originatorId) {
		this.originatorId = originatorId;
	}

	public String getOriginatorAddress() {
		return originatorAddress;
	}

	public void setOriginatorAddress(String originatorAddress) {
		this.originatorAddress = originatorAddress;
	}

	public String getBeneficiaryCustomerName() {
		return beneficiaryCustomerName;
	}

	public void setBeneficiaryCusotmerName(String beneficiaryCustomerName) {
		this.beneficiaryCustomerName = beneficiaryCustomerName;
	}

	public String getPurposeCode() {
		return purposeCode;
	}

	public void setPurposeCode(String purposeCode) {
		this.purposeCode = purposeCode;
	}

	public String getSentToNpci() {
		return sentToNpci;
	}

	public void setSentToNpci(String sentToNpci) {
		this.sentToNpci = sentToNpci;
	}

	public String getIsLateGood() {
		return isLateGood;
	}

	public void setIsLateGood(String isLateGood) {
		this.isLateGood = isLateGood;
	}

	public String getBeneAadhar() {
		return beneAadhar;
	}

	public void setBeneAadhar(String beneAadhar) {
		this.beneAadhar = beneAadhar;
	}

	public String getMspId() {
		return mspId;
	}

	public void setMspId(String mspId) {
		this.mspId = mspId;
	}

	public String getAcquirerId() {
		return acquirerId;
	}

	public void setAcquirerId(String acquirerId) {
		this.acquirerId = acquirerId;
	}

	public String getTenant() {
		return tenant;
	}

	public void setTenant(String tenant) {
		this.tenant = tenant;
	}

	public String getRemittorNbin() {
		return remittorNbin;
	}

	public void setRemittorNbin(String remittorNbin) {
		this.remittorNbin = remittorNbin;
	}

	public Date getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(Date modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getModifiedDescription() {
		return modifiedDescription;
	}

	public void setModifiedDescription(String modifiedDescription) {
		this.modifiedDescription = modifiedDescription;
	}

	public String getRemitterIFSC() {
		return remitterIFSC;
	}

	public void setRemitterIFSC(String remitterIFSC) {
		this.remitterIFSC = remitterIFSC;
	}

	public String getRemitterAcctype() {
		return remitterAcctype;
	}

	public void setRemitterAcctype(String remitterAcctype) {
		this.remitterAcctype = remitterAcctype;
	}

	public String getRemitterLocation() {
		return remitterLocation;
	}

	public void setRemitterLocation(String remitterLocation) {
		this.remitterLocation = remitterLocation;
	}

	public String getRemitterPincode() {
		return remitterPincode;
	}

	public void setRemitterPincode(String remitterPincode) {
		this.remitterPincode = remitterPincode;
	}

	public String getServerIp() {
		return serverIp;
	}

	public void setServerIp(String serverIp) {
		this.serverIp = serverIp;
	}

	public String getIsCreditCard() {
		return isCreditCard;
	}

	public void setIsCreditCard(String isCreditCard) {
		this.isCreditCard = isCreditCard;
	}

	public String getSeqId() {
		return seqId;
	}

	public void setSeqId(String seqId) {
		this.seqId = seqId;
	}

	public Long getParantId() {
		return parantId;
	}

	public void setParantId(Long parantId) {
		this.parantId = parantId;
	}

	public Long getTotalBeneCount() {
		return totalBeneCount;
	}

	public void setTotalBeneCount(Long totalBeneCount) {
		this.totalBeneCount = totalBeneCount;
	}

	public String getParentRrn() {
		return parentRrn;
	}

	public void setParentRrn(String parentRrn) {
		this.parentRrn = parentRrn;
	}
	
	
	
}
