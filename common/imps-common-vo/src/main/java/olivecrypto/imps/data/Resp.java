package olivecrypto.imps.data;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Resp {
	public String reqMsgId;
	public List<Ref> ref;
	public String result;
	public String errorCode;

	// Added for Bulk Payments (NPCI Bulk Payments TSD 4.2.2) - consolidated counts/amounts across
	// all credit instructions in the bulk transaction. Optional/unused by existing single-payee callers.
	public String totalCount, successCount, failureCount, deemedCount,
			totalAmount, successAmount, failureAmount, deemedAmount;
}
