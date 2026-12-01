package olivecrypto.imps.dao.service;

import java.util.List;

import olivecrypto.imps.domain.ImpsErrorCode;

public interface ImpsErrorCodeService {
	//axis & ubi
	ImpsErrorCode findByNpciRc(String npciRc);

	default ImpsErrorCode getRCByErrorCode(String errorCode) {
		return null;
	}

	default ImpsErrorCode getNpciRCByErrorCode(String errorCode) {
		return null;
	}
   
	void save(ImpsErrorCode impsErrCode);
   //ubi
	default ImpsErrorCode getByDescription(String desc) {
		return null;
	}
    //ubi
	default List<ImpsErrorCode> findAll() {
		return null;
	}

}
