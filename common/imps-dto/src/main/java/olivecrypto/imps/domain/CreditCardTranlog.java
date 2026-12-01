package olivecrypto.imps.domain;

import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Setter
@Getter
@NoArgsConstructor
public class CreditCardTranlog {
	private long id;
	private Date createdate;
	private Date updatedate;
	private String rrn;
	private String mobile;
	private String virtualnumber;
	private String postingrc;
	private String verifyrc;
	private String cardnumber;
	private String amount;
	private String txnid;
	private String result;
	private String allow;
	private String responsecode;
    private String respdescription;
	private String cardholdername;
}
