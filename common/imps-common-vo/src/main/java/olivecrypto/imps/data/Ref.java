package olivecrypto.imps.data;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class Ref {
	public String IFSC, acNum, accType, addr, approvalNum, code, orgAmount,  regName,
	respCode, seqNum, settAmount, settCurrency, type,
	adjCode, adjFlag, adjRemarks, procStatus, adjAmt, adjTs,//udir fields
	// Added for Bulk Payments (NPCI Bulk Payments TSD 4.2.2/4.4.2) - per-credit correlation and
	// error fields on the consolidated response's Ref block. Optional/unused by existing callers.
	payeeTxnId, payeeRef, errCode, respMsg;
//	public  Type type = Type.PAYER;
//	
//		public enum Type{
//		PAYER,PAYEE;
//		public String value() {
//	        return name();
//	    }
//
//	    public static Type fromValue(String v) {
//	        return valueOf(v);
//	    }
//	}
}
