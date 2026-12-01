package olivecrypto.imps.bulkpayment.vo;

import java.util.List;

public class PaymentResponseP2P {
	
	String MessageHeader;
	String RequestId;
	String cbsStatus;
	String cbsResponseCode;
	String rrn;
	String txnDate;
	String remiMMID;
	
	List<ResponseBeneDetailsP2P> responseBeneficiaryDetails; 
}
