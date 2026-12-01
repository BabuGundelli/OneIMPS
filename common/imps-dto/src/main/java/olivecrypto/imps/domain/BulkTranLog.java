package olivecrypto.imps.domain;

import java.io.Serializable;
import java.util.Date;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
/***
 * Bulk OC 132
 * */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BulkTranLog implements Serializable {

    private static final long serialVersionUID = 1L;

    private String txnid;
    private String requestid;
    private String mspId;
    private String rrn;
    private String msgId;
    private String purpose;
    private String traninfo;
    private String source;
    private String tranChannel;
    private String remittoraccountnumber;
    private String remittormmid;
    private String remittorMobileNumber;
    private String remittorname;
    private String remarks;
    private String debitaccountnumber;
    private Date txndate;
    private String originalTS;
    private String status;
    private Integer npciTotalAmount;
    private Integer channelTotalAmount;
    private String responsecode;
    private String failureReason;

    private Integer successAmount = 0;
    private Integer failureAmount = 0;
    private Integer deemedAmount = 0;
    private Integer cbsDebitedAmount = 0;
    private Integer validationFailedAmount = 0;

    private int validationFailedCount = 0;
    private int successCount = 0;
    private int failureCount = 0;
    private int deemedCount = 0;
    private int channelTotalCount = 0;
    private int npciTotalCount = 0;

    private String sentToNpci = "NO";

    private String mcc;
}