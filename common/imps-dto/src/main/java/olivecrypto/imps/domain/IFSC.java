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
public class IFSC implements Serializable{
	private static final long serialVersionUID = -6103497324515139071L;

	private Long id;
	private String ifsc;
	private String nbin;
	private String name;
	private String createdBy;
	private Date createdDate;
	private String modifiedBy;
	private Date modifiedDate;

}
