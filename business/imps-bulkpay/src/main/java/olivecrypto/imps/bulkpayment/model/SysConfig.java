package olivecrypto.imps.bulkpayment.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.TableGenerator;
import javax.persistence.UniqueConstraint;

/**
 * SysConfig 
 */
@Entity
@Table(name="tbl_property_configuration",uniqueConstraints = @UniqueConstraint(columnNames = {"source", "property_name","property_value"}))
public class SysConfig  implements java.io.Serializable {

	private static final long serialVersionUID = -6103497324515139071L;
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "tbl_gen")
	@TableGenerator(name = "tbl_gen", table = "tbl_id_gen", pkColumnName = "entity_name", valueColumnName = "sequence_next_hi_value", pkColumnValue = "com.olive.jswitch.imps.model.SysConfig", allocationSize = 1)
	private long id;
    
    @Column(name="source")
    private String group;
    
    @Column(name="property_name")
    private String propertyName;
    
    @Column(name="property_value")
    private String propertyValue;
    
    @Column(name="created_by")
    private String createdBy;
    
    @Column(name="created_date")
    private Date createdDate;
    
    @Column(name="updated_by")
    private String modifiedBy;
    
    @Column(name="updated_date")
    private Date modifiedDate;

    public SysConfig() {
    }


    public long getId() {
        return this.id;
    }
    
    public void setId(long id) {
        this.id = id;
    }
    
  
    public String getGroup() {
        return this.group;
    }
    
    public void setGroup(String group) {
        this.group = group;
    }
    
   
    public String getPropertyName() {
        return this.propertyName;
    }
    
    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }
    
   
    public String getPropertyValue() {
        return this.propertyValue;
    }
    
    public void setPropertyValue(String propertyValue) {
        this.propertyValue = propertyValue;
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

}


