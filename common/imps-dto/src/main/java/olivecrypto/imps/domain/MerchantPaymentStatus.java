package olivecrypto.imps.domain;

import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class MerchantPaymentStatus {

	private Long id;

	private String transrefguid;
	private String transinvguid;
	private String transreceiptid;
	private String pymttrsfrstatus;
	private String transexedate;
	private String paymentrefno;
	private String policyamount;
	private String policyno;
	private String totalpremium;
	private String latefee;
	private String totalamount;
	private String requestid;
	private String rrn;
	private Date txndate;
	private String status;
	private String resultcode;
	private String resultcodedescription;
	private String instalmentno;
}
