package olivecrypto.imps.domain;

import java.io.Serializable;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class CycleWiseTimeMapping implements Serializable{
	private static final long serialVersionUID = -6103497324515139071L;

	private String id;
	private String cycle;
	private String from;
	private String to;
	private int datefrom;
	private int dateto;

}
