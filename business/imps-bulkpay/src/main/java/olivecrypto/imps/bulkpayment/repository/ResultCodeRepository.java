package olivecrypto.imps.bulkpayment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import olivecrypto.imps.bulkpayment.model.ResultCode;


public interface ResultCodeRepository extends JpaRepository<ResultCode, String>{
	
	ResultCode findByCode(String code);
	

}