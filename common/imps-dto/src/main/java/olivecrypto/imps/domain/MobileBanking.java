package olivecrypto.imps.domain;

import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@NoArgsConstructor
@Getter
public class MobileBanking implements java.io.Serializable {

	private static final long serialVersionUID = 1L;

	private Long id;

	private String transationID;

	private String mobileNumber;

	private String accountNumber;

	private String transactionType;

	private String mmid;

	private String userName;

	private String password;

	private String responseCode;

	private String responseDescription;

	private Date requestDate = new Date();

	public MobileBanking(String transationID, String userName) {
		this.transationID = transationID;
		this.userName = userName;
	}
}
