package olivecrypto.imps.domain;

import java.io.Serializable;
import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class SchemeBlocked implements Serializable{
	private static final long serialVersionUID = 3787320549745444742L;

	private Long id;

	private String scheme;

	private String schemeCode;

	private String schemeName;

	private String createdBy;
	private Date createdDate;
	private String modifiedBy;
	private Date modifiedDate;

}
