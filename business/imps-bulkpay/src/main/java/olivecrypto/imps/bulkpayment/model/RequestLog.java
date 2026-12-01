package olivecrypto.imps.bulkpayment.model;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;


@Entity
@Table(name = "tbl_request_log_bulk", uniqueConstraints = { @UniqueConstraint(columnNames = { "REQUEST_ID","REMITTER_ACC_NUM","AMOUNT", "CHANNEL_ID", "BENE_ACC_NUM"} )})
public class RequestLog implements java.io.Serializable, Cloneable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(generator = "idGenerator", strategy = GenerationType.SEQUENCE)
	@SequenceGenerator(allocationSize = 1, initialValue = 1, name = "idGenerator", sequenceName = "ID_SEQ_GEN_RL")
	@Column(name = "ID", nullable = false)
	private Long id;
	
	@Column(name = "REQUEST_ID")
	private String requestId;
	
	@Column(name = "CHANNEL_ID")
	private String channelId;
	
	@Column(name = "REQUEST_TYPE")
	private String requestType;
	
	@Column(name = "REMITTER_MOB_NUM")
	private String remitterMobNum;
	
	@Column(name = "REMITTER_ACC_NUM")
	private String remitterAccNum;
	
	@Column(name = "REMITTER_IFSC")
	private String remitterIFSC;
	
	@Column(name = "REITTER_ACC_TYPE")
	private String remitterAccType;
	
	@Column(name = "TXN_TYPE")
	private String txntype;
	
	@Column(name = "AMOUNT")
	private BigDecimal amount;
	
	@Column(name = "BENE_ACC_NUM")
	private String beneAccNum;
	
	@Column(name = "BENE_NAME")
	private String BeneName;
	
	@Column(name = "BENE_IFSC")
	private String beneIfsc;
	
	@Column(name = "BENE_ACC_TYPE")
	private String beneAccType;
	
	@Column(name = "RESPONSE_CODE")
	private String responseCode;
	
	@Column(name = "STATUS")
	private String status;
	
	@Column(name = "FAILUREREASON")
	private String failureReason;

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

	public String getChannelId() {
		return channelId;
	}

	public void setChannelId(String channelId) {
		this.channelId = channelId;
	}

	public String getRequestType() {
		return requestType;
	}

	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}

	public String getRemitterMobNum() {
		return remitterMobNum;
	}

	public void setRemitterMobNum(String remitterMobNum) {
		this.remitterMobNum = remitterMobNum;
	}

	public String getRemitterAccNum() {
		return remitterAccNum;
	}

	public void setRemitterAccNum(String remitterAccNum) {
		this.remitterAccNum = remitterAccNum;
	}

	public String getRemitterIFSC() {
		return remitterIFSC;
	}

	public void setRemitterIFSC(String remitterIFSC) {
		this.remitterIFSC = remitterIFSC;
	}

	public String getRemitterAccType() {
		return remitterAccType;
	}

	public void setRemitterAccType(String remitterAccType) {
		this.remitterAccType = remitterAccType;
	}

	public String getTxntype() {
		return txntype;
	}

	public void setTxntype(String txntype) {
		this.txntype = txntype;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getBeneAccNum() {
		return beneAccNum;
	}

	public void setBeneAccNum(String beneAccNum) {
		this.beneAccNum = beneAccNum;
	}

	public String getBeneName() {
		return BeneName;
	}

	public void setBeneName(String beneName) {
		BeneName = beneName;
	}

	public String getBeneIfsc() {
		return beneIfsc;
	}

	public void setBeneIfsc(String beneIfsc) {
		this.beneIfsc = beneIfsc;
	}

	public String getBeneAccType() {
		return beneAccType;
	}

	public void setBeneAccType(String beneAccType) {
		this.beneAccType = beneAccType;
	}

	public String getResponseCode() {
		return responseCode;
	}

	public void setResponseCode(String responseCode) {
		this.responseCode = responseCode;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getFailureReason() {
		return failureReason;
	}

	public void setFailureReason(String failureReason) {
		this.failureReason = failureReason;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
}
