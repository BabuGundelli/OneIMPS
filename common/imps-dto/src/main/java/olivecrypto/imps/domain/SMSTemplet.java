package olivecrypto.imps.domain;

import java.io.Serializable;
import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class SMSTemplet  implements Serializable{
	private static final long serialVersionUID = 3199205308926854346L;

	private Long id;
	private String source;
	private String messagekey;
	private String messagetext;
	private Date createdDate;
	private String createdBy;
	private Date modifiedDate;
	private String modifiedBy;
	private String chebId;

}