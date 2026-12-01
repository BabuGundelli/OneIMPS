package olivecrypto.imps.common;
 
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;
 
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
 
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import olivecrypto.imps.util.Util;
 
@Setter
@Getter
@NoArgsConstructor
@SuppressWarnings("squid:S1104")
public class IMPSReqTrace {
 
	public boolean equals(Object o) {
		if (o == this)
			return true;
		if (!(o instanceof IMPSReqTrace))
			return false;
		IMPSReqTrace other = (IMPSReqTrace) o;
		if (!other.canEqual(this))
			return false;
		if (getCounter() != other.getCounter())
			return false;
		if (isPreApproved() != other.isPreApproved())
			return false;
		if (isUsed() != other.isUsed())
			return false;
		Object this$txnId = getTxnId(), other$txnId = other.getTxnId();
		if ((this$txnId == null) ? (other$txnId != null) : !this$txnId.equals(other$txnId))
			return false;
		Object this$custRefId = getCustRefId(), other$custRefId = other.getCustRefId();
		if ((this$custRefId == null) ? (other$custRefId != null) : !this$custRefId.equals(other$custRefId))
			return false;
		Object this$initPurpose = getInitPurpose(), other$initPurpose = other.getInitPurpose();
		if ((this$initPurpose == null) ? (other$initPurpose != null) : !this$initPurpose.equals(other$initPurpose))
			return false;
		Object this$customerid = getCustomerid(), other$customerid = other.getCustomerid();
		if ((this$customerid == null) ? (other$customerid != null) : !this$customerid.equals(other$customerid))
			return false;
		Object this$apiName = getApiName(), other$apiName = other.getApiName();
		if ((this$apiName == null) ? (other$apiName != null) : !this$apiName.equals(other$apiName))
			return false;
		Object this$respApiName = getRespApiName(), other$respApiName = other.getRespApiName();
		if ((this$respApiName == null) ? (other$respApiName != null) : !this$respApiName.equals(other$respApiName))
			return false;
		Object this$responsecode = getResponsecode(), other$responsecode = other.getResponsecode();
		if ((this$responsecode == null) ? (other$responsecode != null) : !this$responsecode.equals(other$responsecode))
			return false;
		Object this$cbsRc = getCbsRc(), other$cbsRc = other.getCbsRc();
		if ((this$cbsRc == null) ? (other$cbsRc != null) : !this$cbsRc.equals(other$cbsRc))
		    return false;
		Object this$approvalNum = getApprovalNum(), other$approvalNum = other.getApprovalNum();
		if ((this$approvalNum == null) ? (other$approvalNum != null) : !this$approvalNum.equals(other$approvalNum))
			return false;
		Object this$cbsIpPort = getCbsIpPort(), other$cbsIpPort = other.getCbsIpPort();
		if ((this$cbsIpPort == null) ? (other$cbsIpPort != null) : !this$cbsIpPort.equals(other$cbsIpPort))
			return false;
		Object this$result = getResult(), other$result = other.getResult();
		if ((this$result == null) ? (other$result != null) : !this$result.equals(other$result))
			return false;
		Object this$failureMsg = getFailureMsg(), other$failureMsg = other.getFailureMsg();
		if ((this$failureMsg == null) ? (other$failureMsg != null) : !this$failureMsg.equals(other$failureMsg))
			return false;
		Object this$auditLog = getAuditLog(), other$auditLog = other.getAuditLog();
		if ((this$auditLog == null) ? (other$auditLog != null) : !this$auditLog.equals(other$auditLog))
			return false;
		Object this$contextMap = (Object) getContextMap(), other$contextMap = (Object) other.getContextMap();
		if ((this$contextMap == null) ? (other$contextMap != null) : !this$contextMap.equals(other$contextMap))
			return false;
		Object this$entryMap = (Object) getEntryMap(), other$entryMap = (Object) other.getEntryMap();
		if ((this$entryMap == null) ? (other$entryMap != null) : !this$entryMap.equals(other$entryMap))
			return false;
		Object this$pto = getPto(), other$pto = other.getPto();
		if ((this$pto == null) ? (other$pto != null) : !this$pto.equals(other$pto))
			return false;
		Object this$account = getAccount(), other$account = other.getAccount();
		if ((this$account == null) ? (other$account != null) : !this$account.equals(other$account))
			return false;
		Object this$initmode = getInitmode(), other$initmode = other.getInitmode();
		if ((this$initmode == null) ? (other$initmode != null) : !this$initmode.equals(other$initmode))
			return false;
		Object this$purposecode = getPurposecode(), other$purposecode = other.getPurposecode();
		return !((this$purposecode == null) ? (other$purposecode != null)
				: !this$purposecode.equals(other$purposecode));
	}
	
	@Override
	public int hashCode() {
	    final int prime = 31;
	    int result = 1;

	    result = prime * result + counter;
	    result = prime * result + (isPreApproved ? 1231 : 1237);
	    result = prime * result + (isUsed ? 1231 : 1237);

	    result = prime * result + (txnId == null ? 0 : txnId.hashCode());
	    result = prime * result + (custRefId == null ? 0 : custRefId.hashCode());
	    result = prime * result + (initPurpose == null ? 0 : initPurpose.hashCode());
	    result = prime * result + (customerid == null ? 0 : customerid.hashCode());
	    result = prime * result + (apiName == null ? 0 : apiName.hashCode());
	    result = prime * result + (respApiName == null ? 0 : respApiName.hashCode());
	    result = prime * result + (responsecode == null ? 0 : responsecode.hashCode());
	    result = prime * result + (cbsRc == null ? 0 : cbsRc.hashCode());
	    result = prime * result + (approvalNum == null ? 0 : approvalNum.hashCode());
	    result = prime * result + (cbsIpPort == null ? 0 : cbsIpPort.hashCode());
	    result = prime * result + (this.result == null ? 0 : this.result.hashCode());
	    result = prime * result + (failureMsg == null ? 0 : failureMsg.hashCode());

	    result = prime * result + (auditLog == null ? 0 : auditLog.hashCode());
	    result = prime * result + (contextMap == null ? 0 : contextMap.hashCode());
	    result = prime * result + (entryMap == null ? 0 : entryMap.hashCode());

	    result = prime * result + (pto == null ? 0 : pto.hashCode());
	    result = prime * result + (account == null ? 0 : account.hashCode());
	    result = prime * result + (initmode == null ? 0 : initmode.hashCode());
	    result = prime * result + (purposecode == null ? 0 : purposecode.hashCode());

	    return result;
	}

 
	static Logger logger = LoggerFactory.getLogger("IMPSREQTRACE");
 
	protected boolean canEqual(Object other) {
		return other instanceof IMPSReqTrace;
	}
 
	public static final String REQ_TAKEN = "REQ_TAKEN";
 
	public static final String REQ_EXP = "REQ_EXP";
 
	public static final String PREPARE_RESPONSE = "PREPARE_RESPONSE";
 
	public static final String SEND_RESPONSE = "SEND_RESPONSE";
 
	public static final String RECEIVED_RESPONSE = "RECEIVED_RESPONSE";
 
	public static final String SEND_REQUEST = "SEND_REQUEST";
 
	public static final String RECEIVED_ACK = "RECEIVED_ACK";
 
	public static final String TRIGGER_SMS = "TRIGGER_SMS";
 
	public static final String PROCESS_START = "PROCESS_START";
 
	public static final String PROCESS_END = "PROCESS_END";
 
	public static final String SUCCESS = "00";
 
	public static final String RECEIVED_RESPONSE_FROM_FIN = "RECEIVED_RESPONSE_FROM_FIN";
 
	public static final String SEND_REQUEST_TO_SWITCH = "SEND_REQUEST_TO_SWITCH";
 
	public static final String RECEIVED_RESPONSE_FROM_META = "RECEIVED_RESPONSE_FROM_META";
 
	public static final String SEND_REQUEST_NPCI = "SEND_REQUEST_NPCI";
 
	public static final String SEND_REQUEST_CBS = "SEND_REQUEST_CBS";
 
	public String txnId;
	
	public String cbsRc;
 
	public String custRefId;
 
	public String initPurpose;
 
	public String customerid;
 
	public String apiName;
 
	public String respApiName;
 
	public String responsecode;
 
	public String approvalNum;
 
	public String cbsIpPort;
	
	public String result;
 
	public int counter;
 
	public String failureMsg;
 
	boolean isPreApproved = false;
 
	public boolean isPreApproved() {
		return this.isPreApproved;
	}
 
	public boolean isUsed = false;
 
	public boolean isUsed() {
		return this.isUsed;
	}
 
	public StringBuffer auditLog = new StringBuffer();
 
	public StringBuffer getAuditLog() {
		return this.auditLog;
	}
 
	public Map<String, Object> contextMap = new TreeMap<>();
 
	public Map<String, Object> getContextMap() {
		return this.contextMap;
	}
 
	 Map<String, Long> entryMap = new TreeMap<>();
 
	 String pto;
 
	public String account;
 
	public String initmode;
 
	public String purposecode;
 
	public synchronized void addNewEntry() {
		this.entryMap.put("E-" + format(this.entryMap.size() + 1), Long.valueOf(System.currentTimeMillis()));
	}
 
	public synchronized void addNewEntry(String eventName) {
		this.entryMap.put("E-" + format(this.entryMap.size() + 1) + "-" + eventName,
				Long.valueOf(System.currentTimeMillis()));
	}
 
	private String format(int i) {
		if (i < 10)
			return "0" + i;
		return "" + i;
	}
 
	public String trace() {
		return "";
	}
 
	public void audit(String className, String message) {
		this.auditLog.append(System.currentTimeMillis());
		this.auditLog.append(">");
		this.auditLog.append(className);
		this.auditLog.append(">");
		this.auditLog.append(message);
		this.auditLog.append('\n');
	}
 
	public String toString() {
		return "IMPSReqTrace [txnId=" + this.txnId + ", customerid=" + this.customerid + ", apiName=" + this.apiName
				+ ", respApiName=" + this.respApiName + ", responsecode=" + this.responsecode + ", cbsRc=" + this.cbsRc + ", initmode="
				+ this.initmode + ", purposecode=" + this.purposecode + ", result=" + this.result + ",failureMsg="
				+ this.failureMsg + ", auditLog=" + this.auditLog
				+ "]";
	}
 
	public long getTimeGap() {
		long entryTime = System.currentTimeMillis();
		if (this.entryMap.containsKey("E-01-1"))
			entryTime = ((Long) this.entryMap.get("E-01-1")).longValue();
		return System.currentTimeMillis() - entryTime;
	}
 
	public void log() {
		logger.info(getDump());
	}
 
	
	public String getDump() {
		StringBuilder sb= new StringBuilder();
		sb.append("{");
		sb.append("apiName:"+apiName).append(", ");
		sb.append("txnId:"+txnId).append(", ");
		sb.append("responsecode:"+responsecode).append(", ");
		if(cbsRc!=null) sb.append("cbsrc:"+cbsRc).append(", ");
		if(custRefId!=null) sb.append("custRefId:"+custRefId).append(", ");
		if(initPurpose!=null) sb.append("initPurpose:"+initPurpose).append(", ");
		sb.append("TimeGap:").append("{");
		long lastValue=0L;
		long initValue=0L;
		for (Entry<String, Long> m : entryMap.entrySet()) {
			if(initValue==0) initValue= m.getValue();
			if(lastValue>0) {
				sb.append(m.getKey()+": "+(m.getValue()-lastValue)).append(", ");
			}
			lastValue=m.getValue();
		}
		sb.append("TotalSpent: "+(lastValue-initValue));
		sb.append(" }");
		if(!Util.isEmpty(cbsIpPort))
			sb.append(", cbsIpPort:"+cbsIpPort);
		if(!Util.isEmpty(account))
			sb.append(", account:"+Util.maskSensitiveData(account));
		if(initmode!=null) sb.append(", initmode:"+initmode);
		if(purposecode!=null) sb.append(", purposecode:"+purposecode);
		if(failureMsg!=null) sb.append(", failureMsg:"+failureMsg);
		sb.append("}");
		return sb.toString();
	}
 
	public IMPSReqTrace(String txnId, String apiName) {
		this.txnId = txnId;
		this.apiName = apiName;
		this.addNewEntry("1");
	}
 
	public void logTrace(String message, String status) {
		if (status.equalsIgnoreCase(IMPSReqTrace.RECEIVED_ACK)) {
			this.setResult(message);
			this.addNewEntry(IMPSReqTrace.RECEIVED_ACK);
		}
		else
			this.setFailureMsg(message);
		this.addNewEntry(IMPSReqTrace.PROCESS_END);
		this.log();
	}
	
	public void logTrace(String message) {
		this.setFailureMsg(message);
		this.log();
	}
}
