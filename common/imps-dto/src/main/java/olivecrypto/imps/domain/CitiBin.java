package olivecrypto.imps.domain;

import java.io.Serializable;
import java.util.Date;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Setter
@Getter
@NoArgsConstructor
public class CitiBin implements Serializable{
	private static final long serialVersionUID = -6103497324515139071L;

	private Long id;
	private String ifsc;
	private String nbin;
	private String name;
	private String logo;
	private String cif;
	private String createdBy;
	private Date createdDate;
	private String modifiedBy;
	private Date modifiedDate;
	private String isaxis;
	private String active;
	private String url;
	private String spocname;
	private String spocemail;
	private String spocphone;
	private String prods;
	private String lastmodifiedts;
	private String iin;
}
