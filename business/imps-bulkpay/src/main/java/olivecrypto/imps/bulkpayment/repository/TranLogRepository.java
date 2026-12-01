package olivecrypto.imps.bulkpayment.repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import olivecrypto.imps.bulkpayment.model.TranLogOutward;

@Transactional
public interface TranLogRepository extends JpaRepository<TranLogOutward, Long> {
	
	@Modifying
	@Query(value = "update tbl_tranlog set responsecode=:responseCode, status=:status, failurereason=:failureReason, benename=:beneName where TXNID=:txnId and SEQ_ID=:seqNum", nativeQuery = true)
	public void updateTranLog(@Param("failureReason") String failureReason, @Param("responseCode") String responseCode, @Param("status") String status,  @Param("beneName") String beneName, @Param("txnId") String txnId, @Param("seqNum") Long seqNum);
	
	Optional<List<TranLogOutward>> findByRequestIdAndRemittorAccountNumberAndTranChannel(String requestId, String remitterAccNum, String channelId);
	
	@Modifying
	@Query(value = "update tbl_tranlog set modified_date=:modifiedDate, modified_desc=:modifiedDescription, responsecode=:responseCode, benename=:beneName where rrn=:payeeRRN and SEQ_ID=:seqNum", nativeQuery = true)
	public void updateOrgTranLog(@Param("modifiedDate") Date modifiedDate, @Param("modifiedDescription") String modifiedDescription, @Param("responseCode") String responseCode, @Param("beneName") String beneName, @Param("payeeRRN") String payeeRRN, @Param("seqNum") String seqNum);
	
	@Modifying
	@Query(value = "update tbl_tranlog set isreversed=:isReversed, reversalrequired=:reversalRequired where rrn=:childRRN and TXNID=:txnId", nativeQuery = true)
	public void updateOrgTranLogForReversal(@Param("isReversed") boolean isReversed, @Param("reversalRequired") String reversalRequired, @Param("childRRN") String childRRN, @Param("txnId") String txnId);
	
}
