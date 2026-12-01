package olivecrypto.imps.dao.service;

import java.util.List;

import olivecrypto.imps.domain.CBSResponseCode;

public interface CBSResponseCodeService {
	//axis
	CBSResponseCode findByCbsrc(String cbsRc);
    //axis
	void save(CBSResponseCode cbsResponseCode);
	//axis
	List<CBSResponseCode> findAll();
	
}
