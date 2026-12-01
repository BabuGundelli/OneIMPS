package olivecrypto.imps.domain;

import java.io.Serializable;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class EntityStan implements Serializable {
	private static final long serialVersionUID = -4468127039128432711L;

	private Long id;

	private String entityType;

	private long stan;

}