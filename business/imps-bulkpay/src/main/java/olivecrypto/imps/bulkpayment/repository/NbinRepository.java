package olivecrypto.imps.bulkpayment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import olivecrypto.imps.bulkpayment.model.NBin;

public interface NbinRepository extends JpaRepository<NBin, String>{
	
	NBin findByIfscAndStatus(String beneIfsc, String status);
}
