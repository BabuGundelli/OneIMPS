package olivecrypto.imps.bulkpayment.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import olivecrypto.imps.bulkpayment.model.RequestLog;

public interface RequestLogRepository extends JpaRepository<RequestLog, Long>{
	
	@Query(value = "update tbl_request_log set RESPONSE_CODE=:responseCode, STATUS=:status, FAILUREREASON=:failureReason where requestid=:requestid and BENE_IFSC=:ifsc", nativeQuery = true)
	public void updateTranLog(@Param("requestid") String requestid, @Param("ifsc") String ifsc, @Param("failureReason") String failureReason, @Param("responseCode") String responseCode, @Param("status") String status);
	
	
	public Optional<List<RequestLog>> findByRequestId(String requestId);
}
