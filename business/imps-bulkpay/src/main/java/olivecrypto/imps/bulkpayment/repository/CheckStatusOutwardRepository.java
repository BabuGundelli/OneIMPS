package olivecrypto.imps.bulkpayment.repository;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import olivecrypto.imps.bulkpayment.model.CheckStatusOutward;

@Transactional
public interface CheckStatusOutwardRepository extends JpaRepository<CheckStatusOutward, Long> {
	
	@Modifying
	@Query(value = "update tbl_check_status_outward set responsecode=:responseCode, status=:status, failurereason=:failureReason, benename=:beneName where TXNID=:txnId and SEQ_ID=:seqNum", nativeQuery = true)
	public void updateChkTxnOutwardLog(@Param("failureReason") String failureReason, @Param("responseCode") String responseCode, @Param("status") String status,  @Param("beneName") String beneName, @Param("txnId") String txnId, @Param("seqNum") Long seqNum);
}
