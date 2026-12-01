package olivecrypto.imps.bulkpayment.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * Mapping of NBIN with IFSC code
 */
@Entity
@Table(name="tbl_nbin")
public class NBin implements java.io.Serializable {

	private static final long serialVersionUID = -6103497324515139071L;
    @Id
    @Column(name="ifsc")
    private String ifsc;
    @Column(name="nbin")
    private String nbin;
    @Column(name="name")
    private String name;
    @Column(name="status")
    private String status;
    
    @Column(name="created_by")
    private String createdBy;
    @Column(name="created_Date")
    private Date createdDate;
    @Column(name="UPDATED_BY")
    private String modifiedBy;
    @Column(name="UPDATED_DATE")
    private Date modifiedDate;

    public NBin() {
    }

    public NBin(String ifsc,String nbin,String name) {
        this.ifsc = ifsc;
        this.nbin = nbin;
        this.name = name;
        createdDate = new Date();
        modifiedBy ="system";
        createdBy ="system";
        modifiedDate = new Date();
        
    }
    public String getCreatedBy() {
        return this.createdBy;
    }
    
    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }
    
  
    public Date getCreatedDate() {
        return this.createdDate;
    }
    
    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }
    
   
    public String getModifiedBy() {
        return this.modifiedBy;
    }
    
    public void setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
    }
    
  
    public Date getModifiedDate() {
        return this.modifiedDate;
    }
    
    public void setModifiedDate(Date modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

	public String getIfsc() {
		return ifsc;
	}

	public void setIfsc(String ifsc) {
		this.ifsc = ifsc;
	}

	public String getNbin() {
		return nbin;
	}

	public void setNbin(String nbin) {
		this.nbin = nbin;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}


}



