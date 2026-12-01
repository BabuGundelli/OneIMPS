package olivecrypto.imps.domain;

import java.io.Serializable;
import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class ImpsFalcon implements Serializable{
	private static final long serialVersionUID = -6103497324515139071L;

	private String rrn;

	private String requestid;

	private String isRequestSentToFalcon;

	private String IsFalconDeclined;

	private String remarks;

	private Date createdDate;

	private Date modifiedDate;

}
