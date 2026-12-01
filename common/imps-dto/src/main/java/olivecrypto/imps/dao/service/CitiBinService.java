package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.CitiBin;

public interface CitiBinService {
    //axis
	CitiBin fingNBin(String ifsc);
    //axis
	CitiBin findByNbin(String nbin);
    //axis
	void save(CitiBin ctBin);

}
