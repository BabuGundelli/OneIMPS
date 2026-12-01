package olivecrypto.imps.domain;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class ServiceProvider {
	
	private Long id;
	private String ipAddress;
	private String checkSumKey;
	private String mspId;
	private String mobileNo;
	private String mmid;
	private String url;
	private String validateCheckSum;
	private String validateAccNo;
	private String channel;
	private String channelLimit;
	private String isOfficeAcc;
	private String officeAccount;
	private String responseEnabled;
	private String cbsResponseOverride;
	private String targetMux = "";
	private String mcc = "";
	private boolean isFalconServiceDisabled = false;
	private String falconworkflowval = "DDARETAIL                ";
	private String accountNumber;
	
	private String tenantid;
	private String checksumEnabled;
	private boolean validateSource = false;
	private String status;
	//enc key for new api's
	private String apienckey;
}
