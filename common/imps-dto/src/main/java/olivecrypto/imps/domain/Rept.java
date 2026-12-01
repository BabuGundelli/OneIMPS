package olivecrypto.imps.domain;

import java.util.Date;

import lombok.Data;

@Data
public class Rept {

	private Long DB_TS;
	private String BANK_ID;
	private String EVT_ID;
	private String EVT_GEN_ID;
	private String EVT_HOST_ID;
	private String EVT_TYPE;
	private String EVT_CORRELATION_ID;
	private String CUST_ID;
	private String CORP_ID;
	private String CUST_HOST_ID;
	private String ENTITY_ID;
	private String LANG_CODE;
	private String ALRT_PARAMS;
	private Date EVT_GEN_TIME;
	private String EVT_TIME_ZONE;
	private String FREE_TEXT_1;
	private String FREE_TEXT_2;
	private String FREE_TEXT_3;
	private String R_MOD_USER_ID;
	private Date R_MOD_TIME;
	private Date R_CRE_TIME;
	private String R_CRE_USER_ID;
	private String DEL_FLG;
	private String RELATED_PARTY_ID;
}
