package olivecrypto.imps.domain;

import java.io.Serializable;
import java.util.Date;

import lombok.Data;

@Data
public class ExternalResultCode implements Serializable {

	private static final long serialVersionUID = 2258646884199821792L;

	private String id;

	private String description;

	private ResultCode irc;
	
    private ResultCode rrc;
	
	private String created_by;
	
	private Date created_date;
	
	private String modified_by;
	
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

	public ResultCode getRrc() {
		return rrc;
	}

	public void setRrc(ResultCode rrc) {
		this.rrc = rrc;
	}

}
