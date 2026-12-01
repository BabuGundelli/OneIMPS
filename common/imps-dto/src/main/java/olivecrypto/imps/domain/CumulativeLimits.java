package olivecrypto.imps.domain;

import java.io.Serializable;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Setter
@Getter
@NoArgsConstructor
public class CumulativeLimits implements Serializable{

	private long id;
	private String ide;
	private String accountnumber;
	private String mobilenumber;
	private String txndata;

}
