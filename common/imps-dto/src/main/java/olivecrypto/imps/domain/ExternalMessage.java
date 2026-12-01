package olivecrypto.imps.domain;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class ExternalMessage extends BaseEntity{
	private static final long serialVersionUID = 2584739447719805632L;

	private Long id;
	private String messageKey;
	private String messageText;
	private String source;

}
