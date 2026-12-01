package olivecrypto.imps.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@NoArgsConstructor
@Getter
public class PaymentUploads implements Serializable {	

	private static final long serialVersionUID = 1599880658448383248L;
	
	private Long id;
  	private String requestType;
	private String senderAccountNo;
	private String benficiaryMobileNo;
	private String mmid;
	private BigDecimal amount;
	
	private String fileName;
	
    private String rrn;
	
	
	private String paymentReference;
	
	private String remarks;
	
	private PaymentUploadsBatch paymentUploadsBatch;
	
	private String status = "NEW";
	
	private String accountNumber;
	
	private String beneAccountType;
	
	private String ifscCode;
	
	private String createdBy;
	
	private Date createdDate;
	
	private String updatedBy;
	
	private Date updatedDate;
	
	private String approvedBy;
	
	private Date approvedDate;
	
	
}