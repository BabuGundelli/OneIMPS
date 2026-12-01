package olivecrypto.imps.domain;

import java.io.Serializable;
import java.util.Date;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class CBSResponseCode implements Serializable{
	private static final long serialVersionUID = 2599205308926854346L;

	private long id;
	private String cbsrc;
	private String impsrc;
	private String type;// remitter|benificiary
	private String description;
	private String created_by;
	private Date created_date;
	private String updated_by;
	private Date updated_date;
	private String adjFlag;
	private String adjCode;
	private String adjRemark;

}
