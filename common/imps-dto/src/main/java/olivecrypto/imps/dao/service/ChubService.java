package olivecrypto.imps.dao.service;

import java.util.List;

public interface ChubService {
	// axis
	List<Object[]> findByForAcIdforMobileNo(String foracid);

	// axis
	List<String> findByForAcIdforEmailId(String foracid);

}
