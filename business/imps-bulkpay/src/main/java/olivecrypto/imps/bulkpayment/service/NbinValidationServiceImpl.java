package olivecrypto.imps.bulkpayment.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import olivecrypto.imps.bulkpayment.exception.IMPSResponseCode;
import olivecrypto.imps.bulkpayment.exception.ValidationException;
import olivecrypto.imps.bulkpayment.model.NBin;
import olivecrypto.imps.bulkpayment.repository.NbinRepository;

@Service
public class NbinValidationServiceImpl implements NbinValidationService {

	Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private NbinRepository nbinRepository;

	@Override
	public String validateNbinorIFSC(String beneIfsc) throws ValidationException {
		
		if(null!=beneIfsc) {
			//P2A
			log.info("For P2A Transactions Finging BeneIfsc ::{}",beneIfsc);
			NBin nbin=nbinRepository.findByIfscAndStatus(beneIfsc.toUpperCase(), "A");//Checking with 11 digit IFSC 
		    
		    if(nbin==null) {
		    	log.info("IFSC Not Found with bene ifsc 11 digits {}, checking with 4 digits {}",beneIfsc,beneIfsc.substring(0,4));
		    	nbin=nbinRepository.findByIfscAndStatus(beneIfsc.substring(0,4).toUpperCase(), "A");//checking with 4 digit IFSC
		    }
		    
		    if(nbin==null) {
		    	log.info("::NBIN Not Configured/Invalid IFSC Code");
		       throw new ValidationException(IMPSResponseCode.INVALID_IFSC.getCode(),IMPSResponseCode.INVALID_IFSC.getDesc());
		    }
		    return nbin.getNbin();
		}
		return null;
	}

}
