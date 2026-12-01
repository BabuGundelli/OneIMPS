package olivecrypto.imps.domain;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class PropertyConfiguration extends BaseEntity{
	private static final long serialVersionUID = 4480160483958199809L;

	private Long id;
	private String source;
	private String propertyName;
	private String propertyValue; 

}
