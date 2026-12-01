package olivecrypto.imps.domain;

import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class AccountProviders {
	private static final long serialVersionUID = -6103497324515139071L;

	private Long id;
	private String ifsc;
	private String nbin;
	private String name;
	private String iin;
	private String active;
	private String url;
	private String spocName;
	private String spocEmail;
	private String spocPhone;
	private String prods;
	private String createdBy;
	private Date createdDate;
	private String updatedBy;
	private Date updatedDate;
	
	private String bankCode;
	private String lastModifedTs;
	private String featureSupported;
}
