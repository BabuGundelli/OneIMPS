package olivecrypto.imps.bulkpayment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import olivecrypto.imps.bulkpayment.model.ExternalResultCode;

public interface ExternalResultCodeRepository extends JpaRepository<ExternalResultCode, String> {

}
