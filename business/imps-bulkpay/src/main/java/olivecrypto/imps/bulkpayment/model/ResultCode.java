package olivecrypto.imps.bulkpayment.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
/*
 * For internal Result codes
 */
@Entity
@Table(name="tbl_resultcode")
public class ResultCode implements Serializable{
private static final long serialVersionUID = 7181921421039310799L;

@Id	
@Column(name="code")
private	String code;

@Column(name="description",length=80)
private String description;

@Column(name="created_by",length=80)
private String created_by;

@Column(name="created_date")
private Date created_date;

@Column(name="updated_by",length=80)
private String updated_by;

@Column(name="updated_date")
private Date updated_date;

public String getCode() {
	return code;
}
public void setCode(String code) {
	this.code = code;
}
public String getDescription() {
	return description;
}
public void setDescription(String description) {
	this.description = description;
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
public void setUpdated_by(String updated_by) {
	this.updated_by = updated_by;
}
public String getUpdated_by() {
	return updated_by;
}
public void setUpdated_date(Date updated_date) {
	this.updated_date = updated_date;
}
public Date getUpdated_date() {
	return updated_date;
}
 	
}
