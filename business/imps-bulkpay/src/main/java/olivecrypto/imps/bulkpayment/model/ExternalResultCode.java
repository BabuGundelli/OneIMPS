package olivecrypto.imps.bulkpayment.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.ForeignKey;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table; 

@Entity
@Table(name = "tbl_external_resultcode")
public class ExternalResultCode implements Serializable {

	private static final long serialVersionUID = 2258646884199821792L;

	@Id
	private String id;

	@Column(name = "description", length = 70)
	private String description;

	@ManyToOne
	@JoinColumn(foreignKey=@ForeignKey(name = "fk_irc"),name = "irc")
  	//@ForeignKey(name = "fk_irc")
	private ResultCode irc;
	
	@ManyToOne
    @JoinColumn(name = "rrc",foreignKey=@ForeignKey(name = "fk_rrc"))
    //@ForeignKey(name = "fk_rrc")
    private ResultCode rrc;
    
    @Column(name="created_by", length=70)
	private String created_by;
	
	@Column(name="created_date")
	private Date created_date;
	
	@Column(name="updated_by", length=70)
	private String modified_by;
	
	@Column(name="updated_date")
	private Date modified_date;
	
	public String getId() {
		return id;
	}

	public void setId(String rrc) {
		this.id = rrc;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public ResultCode getIrc() {
		return irc;
	}

	public void setIrc(ResultCode irc) {
		this.irc = irc;
	}

    public ResultCode getRrc() {
        return rrc;
    }

    public void setRrc(ResultCode rrc) {
        this.rrc = rrc;
    }
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_date(Date created_date) {
		this.created_date = created_date;
	}

	public Date getCreated_date() {
		return created_date;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	public String getModified_by() {
		return modified_by;
	}

	public void setModified_date(Date modified_date) {
		this.modified_date = modified_date;
	}

	public Date getModified_date() {
		return modified_date;
	}


}
