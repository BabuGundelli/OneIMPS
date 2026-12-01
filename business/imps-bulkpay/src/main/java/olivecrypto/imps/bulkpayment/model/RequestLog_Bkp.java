package olivecrypto.imps.bulkpayment.model;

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
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;

/*       
 *  Log all incoming messages in this table. Only unique requests are allowed.
 */
@Entity
@Table(name = "tbl_request_log",
 uniqueConstraints = { @UniqueConstraint(columnNames = {"requestid", "sp_id"})}
)
public class RequestLog_Bkp implements java.io.Serializable, Cloneable {

  	private static final long serialVersionUID = 4456564125037622776L;

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "tbl-gen")
	@TableGenerator(name = "tbl-gen", pkColumnName = "entity_name", allocationSize = 50, table = "tbl_id_gen")
	//@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id", nullable = false)
	private Long id;

	@Column(name = "requestid")
	private String requestId;
	
	@Column(name = "request_type")
	private String requestType;

	@Column(name = "sp_id")
	private String serviceProviderId;

	@Column(name = "remittor_mobile")
	private String remittorMobileNumber;

	@Column(name = "remittormmid")
	private String remittorMMID;

	@Column(name = "remittoraccountnumber")
	private String remittorAccountNumber;

	@Column(name = "amount")
	private String amount;

	@Column(name = "bene_mobile")
	private String beneMobileNumber;

	@Column(name = "benemmid")
	private String beneMMID;

	@Column(name = "beneaccountnumber")
	private String beneAccountNumber;

	@Column(name = "aadharno")
	private String aadharNumber;

	@Column(name = "benename")
	private String beneName;

	@Column(name = "beneifsc")
	private String beneIFSC;

	@Column(name = "remarks")
	private String remarks;

	@Column(name = "remittorname")
	private String remittorName;
	
	@Column(name = "channel_name")
	private String channelName;
	
	@Transient
	private String checksum;

	@Column(name = "txndate")
	@Temporal(TemporalType.TIMESTAMP)
	private Date txnDate = new Date();
	
	@Column(name = "additional_info1")
	private String additionalInfo1;
	
	@Column(name = "additional_info2")
	private String additionalInfo2;
	
	@Column(name = "additional_info3")
	private String additionalInfo3;
	
	//added for bulk payment
	@Column(name = "REMITTER_IFSC")
	private String remitterIFSC;
	
	@Column(name = "BENE_ACC_TYPE")
	private String beneAccType;
	
	@Column(name = "REITTER_ACC_TYPE")
	private String remitterAccType;
	
	@Column(name = "REMITTER_MOB_NUM")
	private String remitterMobNum;
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getRequestId() {
		return requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public String getServiceProviderId() {
		return serviceProviderId;
	}

	public void setServiceProviderId(String serviceProviderId) {
		this.serviceProviderId = serviceProviderId;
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

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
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

	public String getAadharNumber() {
		return aadharNumber;
	}

	public void setAadharNumber(String aadharNumber) {
		this.aadharNumber = aadharNumber;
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

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getRemittorName() {
		return remittorName;
	}

	public void setRemittorName(String remittorName) {
		this.remittorName = remittorName;
	}

	public Date getTxnDate() {
		return txnDate;
	}

	public void setTxnDate(Date txnDate) {
		this.txnDate = txnDate;
	}

	public String getRequestType() {
		return requestType;
	}

	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}

	public String getChannelName() {
		return channelName;
	}

	public void setChannelName(String channelName) {
		this.channelName = channelName;
	}

	public String getChecksum() {
		return checksum;
	}

	public void setChecksum(String checksum) {
		this.checksum = checksum;
	}

	public String getAdditionalInfo1() {
		return additionalInfo1;
	}

	public void setAdditionalInfo1(String additionalInfo1) {
		this.additionalInfo1 = additionalInfo1;
	}

	public String getAdditionalInfo2() {
		return additionalInfo2;
	}

	public void setAdditionalInfo2(String additionalInfo2) {
		this.additionalInfo2 = additionalInfo2;
	}

	public String getAdditionalInfo3() {
		return additionalInfo3;
	}

	public void setAdditionalInfo3(String additionalInfo3) {
		this.additionalInfo3 = additionalInfo3;
	}

	public String getRemitterIFSC() {
		return remitterIFSC;
	}

	public void setRemitterIFSC(String remitterIFSC) {
		this.remitterIFSC = remitterIFSC;
	}

	public String getBeneAccType() {
		return beneAccType;
	}

	public void setBeneAccType(String beneAccType) {
		this.beneAccType = beneAccType;
	}

	public String getRemitterAccType() {
		return remitterAccType;
	}

	public void setRemitterAccType(String remitterAccType) {
		this.remitterAccType = remitterAccType;
	}

	public String getRemitterMobNum() {
		return remitterMobNum;
	}

	public void setRemitterMobNum(String remitterMobNum) {
		this.remitterMobNum = remitterMobNum;
	}
	
}
