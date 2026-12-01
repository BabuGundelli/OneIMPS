package olivecrypto.imps.dao.service;

import java.util.List;

import olivecrypto.imps.domain.CycleWiseTimeMapping;

public interface CycleWiseTimeMappingService {
	//axis
	void save(CycleWiseTimeMapping cwTimeMapping);
	//axis
    List<CycleWiseTimeMapping> findAll();


}
