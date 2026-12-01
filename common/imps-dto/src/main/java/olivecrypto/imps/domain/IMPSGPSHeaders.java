package olivecrypto.imps.domain;

import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
//AXIS
@Setter
@Getter
@NoArgsConstructor
public class IMPSGPSHeaders extends BaseEntity {

	public Long id;
	
	public String clientId;
	
	public String clientKey;
	
	public String clientSecret;
	
	public Date keyExpiry;
	
}