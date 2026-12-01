package olivecrypto.imps.domain;

import java.io.Serializable;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ImpsErrorCode implements Serializable{
	private static final long serialVersionUID = 2258646884199821792L;

	private String id;

	private String description;

	private String npciRc;

	private String channelRc;

	private String tranType;

	private String created_by;

	private Date created_date;

	private String updated_by;

	private Date updated_date;

}
