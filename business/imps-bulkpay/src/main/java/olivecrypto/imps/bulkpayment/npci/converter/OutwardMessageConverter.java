package olivecrypto.imps.bulkpayment.npci.converter;

import org.npci.upi.schema.ReqChkTxn;
import org.npci.upi.schema.ReqPay;

import olivecrypto.imps.bulkpayment.api.ChkTxnReqData;
import olivecrypto.imps.bulkpayment.api.PayReqData;
import olivecrypto.imps.bulkpayment.xml.builder.outward.ReqChkTxnBuilder;
import olivecrypto.imps.bulkpayment.xml.builder.outward.ReqPayBuilder;

public class OutwardMessageConverter {
	
	public static ReqPay convert(PayReqData request) {
		 return	ReqPayBuilder.create()
					.withHead(request)
					.withTxn(request)
					.withPayer(request)
					.withPayee(request).build();
	}
	
	public static ReqChkTxn convert(ChkTxnReqData request) {
		 return	ReqChkTxnBuilder.create()
			.withHead(request)
			.withTxn(request).build();		
		}
}
