package olivecrypto.imps.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import olivecrypto.imps.data.ReqValAddData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.util.ResultCode;

@Service
public class ParameterCheckService {
	
	private final PropertyService propertyService;
	
	public ParameterCheckService(PropertyService propertyService) {
		this.propertyService = propertyService;
	}
	
	public void ifscCheck(ReqValAddData data) throws IMPSException {
		String beneIfsc = getPrefix(data.payee.acifsc, 4).toUpperCase();
		String bankIfsc = propertyService.findBySourceAndPropertyName("BANK", "IFSC").getPropertyValue();
		List<String> bankIfscList = Arrays.stream(bankIfsc.split(","))
	            .map(String::trim)
	            .map(String::toUpperCase)
	            .toList();

	    if (!bankIfscList.contains(beneIfsc)) {
	        throw new IMPSException(ResultCode.INVALID_IFSC, "Invalid IFSC");
	    }
	}

	public void mmidCheck(ReqValAddData data) throws IMPSException {
		String beneMmid = getPrefix(data.payee.mmid, 4).toUpperCase();
		String bankNbin = propertyService.findBySourceAndPropertyName("BANK", "MMID").getPropertyValue();
		List<String> bankNbinList = Arrays.stream(bankNbin.split(","))
	            .map(String::trim)
	            .map(String::toUpperCase)
	            .toList();
		if (!bankNbinList.contains(beneMmid)) {
			throw new IMPSException(ResultCode.INVALID_BENE_NBIN, "Invalid MMID");
	    }
	}
	
	private String getPrefix(String value, int length) throws IMPSException {
	    if (value == null || value.length() <= length) {
	        throw new IMPSException(ResultCode.SYSTEM_MALFUNCTION,  "invalid ifsc/nbin");
	    }
	    return value.substring(0, length);
	}
}
