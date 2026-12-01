package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.IFSC;

public interface IFSCService {
	//axis
	IFSC findByIfsc(String ifsc);
    //axis
	void save(IFSC ifsc);
}
