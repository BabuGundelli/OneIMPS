package olivecrypto.imps.domain;

import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Setter
@NoArgsConstructor
@Getter
public class Messages  implements java.io.Serializable {

	 private static final long serialVersionUID = -4934975246051601039L;
	 private Long id;
	 
     private String group;
	 
     private String name;
	 
     private String value;
	 
     private Date createdDate;
	 
     private String createdBy;
     
     private Date modifiedDate;
     
     private String modifiedBy;
     // PNB
     private String alertId;
}


