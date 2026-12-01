package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.CumulativeMccs;

public interface CumulativeMccsService {
	//axis
	CumulativeMccs findByMcc(String mcc);
    //axis
	void save(CumulativeMccs cMccs);
}
