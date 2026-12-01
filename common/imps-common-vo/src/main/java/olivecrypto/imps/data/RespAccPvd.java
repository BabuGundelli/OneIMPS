package olivecrypto.imps.data;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class RespAccPvd {
	public String name;
	public String bankCode;
	public String iin;
	public String ifsc;
	public String active;
	public String url;
	public String spocName;
	public String spocEmail;
	public String spocPhone;
	public String prods;
	public String lastModifiedTs;
	public String featureSupported;
}
