package olivecrypto.imps.domain;

import java.io.Serializable;
import java.util.Date;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class ResultCode implements Serializable{
	private static final long serialVersionUID = 7181921421039310799L;

	private String code;

	private String description;

	private String created_by;

	private Date created_date;

	private String updated_by;

	private Date updated_date;

}
