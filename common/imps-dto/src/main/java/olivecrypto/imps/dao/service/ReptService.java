package olivecrypto.imps.dao.service;

import java.util.List;

import olivecrypto.imps.domain.Rept;

public interface ReptService {

	default Rept save(Rept rept) {
		return null;
	}

	default List<Rept> saveAll(List<Rept> rept) {
		return null;
	}

}
