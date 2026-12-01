package olivecrypto.imps.domain;

import java.io.Serializable;
import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class NBin implements Serializable{
	private static final long serialVersionUID = -6103497324515139071L;


	private Long id;
	private String ifsc;
	private String nbin;
	private String name;
	private String createdBy;
	private Date createdDate;
	private String modifiedBy;
	private Date modifiedDate;
	
	private String status;
	public NBin(String ifsc,String nbin,String name) {
        this.ifsc = ifsc;
        this.nbin = nbin;
        this.name = name;
        createdDate = new Date();
        modifiedBy ="system";
        createdBy ="system";
        modifiedDate = new Date();
    }

}
