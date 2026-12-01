package olivecrypto.imps.domain;

import java.io.Serializable;
import java.util.Date;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class Token implements Serializable{

	private long id;

	private byte[] token;

	private Date expireDate;

	private Date createdDate;

}
