package olivecrypto.imps.domain;

import java.io.Serializable;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class CumulativeMccs implements Serializable{

	private String id;
	private String mcc;
	private String description;

}
