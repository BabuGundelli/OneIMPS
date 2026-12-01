package olivecrypto.imps.domain;
 
import java.io.Serializable;
import java.util.Date;
 
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
 
@Setter
@Getter
@NoArgsConstructor
public class NameEnqTranlog implements Serializable {
    private String id;
    private Long ide;
    private String source;
    private String sourceIp;
    private Date txnDate;
    private String messageType;
    private String processingCode;
    private String tranInfo;
    private String tranType;
    private Integer amount;
    private String mid;
    private String tid;
    private String rrn;
    private String stan;
    private String responseCode;
 
    private String auxmid;
    private String auxtid;
    private String auxrrn;
    private String auxstan;
    private String auxrc;
 
    private String tranChannel;
 
    // Beneficiary Details
    private String beneMobileNumber;
    private String beneMMID;
    private String beneAccountNumber;
    private String beneName;
    private String beneIFSC;
    private String beneMcc;
    private String beneficiaryacctype;
 
    // Remitter Details
    private String remittorMobileNumber;
    private String remittorMMID;
    private String remittorAccountNumber;
    private String remittorName;
    private String remitterMcc;
    private String remitteracctype;
    private String remmiterifsc;
    private String remarks;
    private String status;
    private String authCode;
    private String auxAuthCode;
    private String auxRemarks;
    private String requestId;
    private String mspId;
    private String cbsMuxName;
    private String txnid;
    private String msgId;
    private String initiationMode;
    private String purpose;
    private String subType;
    private String refCategory;
    private String acquirerId;
    
    private String mcc;
    private String creditAccountNumber;
    private String debitAccountNumber;
    private String failureCode;
    private String failureReason;
    private String beneId;
    private String remittorId;
    private String sentToNpci = "NO";
    private String isLateGood;
    private String tenant;
    private String originalTS;
    private String serverIp;
}