package olivecrypto.imps.common;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.util.ResultCode;

@Service
public class ParameterCheckService {
	
	private final PropertyService propertyService;
	
	public ParameterCheckService(PropertyService propertyService) {
		this.propertyService = propertyService;
	}
	
	public void amountCheck(String amount,IMPSReqTrace impsReqTrace) throws IMPSException {
		if (Integer.valueOf(amount) == 0 && Integer.valueOf(amount) < 100) {
			throw new IMPSException(ResultCode.INVALID_TXN_AMOUNT, "INVALID_TXN_AMOUNT");
		}
		impsReqTrace.addNewEntry("AMOUNT_CHECKED");
	}

	public void ifscCheck(String ifsc) throws IMPSException {
		String beneIfsc = getPrefix(ifsc, 4);
		String bankIfsc = propertyService.findBySourceAndPropertyName("BANK", "IFSC").getPropertyValue();
		List<String> bankIfscList = Arrays.stream(bankIfsc.split(","))
	            .map(String::trim)
	            .map(String::toUpperCase)
	            .toList();

	    if (!bankIfscList.contains(beneIfsc)) {
			throw new IMPSException(ResultCode.INVALID_IFSC, "Invalid Ifsc");
		}
		
	}
	

	public void mmidCheck(String mmid) throws IMPSException {
		String beneMmid = getPrefix(mmid, 4);
		String bankNbin = propertyService.findBySourceAndPropertyName("BANK", "MMID").getPropertyValue();
		List<String> bankNbinList = Arrays.stream(bankNbin.split(","))
	            .map(String::trim)
	            .map(String::toUpperCase)
	            .toList();
		if (!bankNbinList.contains(beneMmid)) {
			throw new IMPSException(ResultCode.INVALID_BENE_NBIN, "Invalid Nbin");
		}
	}
	
	private String getPrefix(String value, int length) throws IMPSException {
	    if (value == null || value.length() < length) {
	        throw new IMPSException(ResultCode.SYSTEM_MALFUNCTION,  "invalid ifsc/nbin");
	    }
	    return value.substring(0, length);
	}
}
