package olivecrypto.imps.domain;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@NoArgsConstructor
@Getter
public class PaymentUploadsBatch implements Serializable {	

	private static final long serialVersionUID = 3682342905834209527L;

	private Long id;
		
	private String channelName;
	
	private String collectionName;
	
	private String noOfRecords = "0"; //can be Long value
	
	private String successCount = "0"; //can be Long value
	
	private String rejectedCount = "0";	//can be Long value
	
	private String status; // not required
	
	private String failureReason; // not required
	
	private String createdBy;
	
	private Date createdDate;
	
	private String updatedBy;
	
	private Date updatedDate;
		
	private Collection<PaymentUploads> paymentUploads = new HashSet<PaymentUploads>(0);

}