package olivecrypto.imps.data;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import olivecrypto.imps.msg.AmountType;
import olivecrypto.imps.msg.FeatureSupported;
import olivecrypto.imps.msg.ListedAccountType;
import olivecrypto.imps.msg.MerchantType;
import olivecrypto.imps.msg.RespPType;
import olivecrypto.imps.msg.ResultType;

@Setter
@Getter
@NoArgsConstructor
public class RespTypeValAddrData {
	protected MerchantType merchant;

	protected FeatureSupported featureSupported;

	protected AmountType amount;

	protected String reqMsgId;

	protected ResultType result;

	protected String errCode;

	protected String maskName;

	protected String code;

	protected String type;

	protected String ifsc;

	protected String iin;

	protected RespPType pType;

	protected ListedAccountType accType;

	protected String approvalNum;

	protected String actn;

	protected String authCode;

	protected String vpId;

	protected String addr;

	protected String channel;

	protected String cmId;

	protected String acNum;

}