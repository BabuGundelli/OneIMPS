package olivecrypto.imps.dao.service;

import java.util.List;

import olivecrypto.imps.domain.NBin;

public interface NBinService {
	// ubi
	default NBin findByIfsc(String ifsc) {
		return null;
	}

	// axis
	NBin findByNbin(String nbin);

	default List<NBin> findByIfscAndStatus(String ifsc, String status) {
		return null;
	}

	default String findNBinNumByIfscAndStatus(String ifsc, String status) {
		return null;
	}

	void save(NBin nBin);

}
