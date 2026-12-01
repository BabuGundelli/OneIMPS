package olivecrypto.imps.dao.service;
 
import java.util.Date;
import java.util.List;
import java.util.Optional;

import olivecrypto.imps.domain.TranLog;
 
public interface TranLogService {
 
	default TranLog getTranLog(String rrn, String mid, String tid, String tranType) {
		return null;
	}
    //axis
	TranLog getTranLog(String rrn, String mid, String tid, String[] tranType);
 
	default List<TranLog> findAllByDate(Date beforeDate, Date afterDate){
		return null;
	}
 
	default List<TranLog> findAllAfterDate(Date fromDate){
		return null;
	}
 
	default List<TranLog> findByDate(Date date){
		return null;
	}
 
	default List<TranLog> findAllBetweenDatesForStatusAndRemittorMobileNumber(Date startDate, Date endDate,
	        List<String> statuses, String remittorMobileNumber){
		return null;
	}
 
	default int getNoOfVerficationsProcessed(String prevTranLogId) {
		return 0;
	}
 
	default List<TranLog> findByPostingDateAndStatus(Date beforeDate, String status){
		return null;
	}
 
	default List<TranLog> findByTxnType(Date date, String[] txnInfo, String[] tranType){
		return null;
	}
 
	default List<TranLog> findByDatePayableAccount(Date date, String npciPoolAccount){
		return null;
	}
 
	default List<TranLog> findByDateMilmaMerchantMobileNo(Date fromDate, Date toDate, String merchantMobileNo, String mmid,
	        String tranType){
		return null;
	}
 
	default List<TranLog> findByDateMilmaMerchantAccountNo(Date fromDate, Date toDate, String beneaccountno){
		return null;
	}
 
	default List<TranLog> findByDateReceivableAccount(Date date, String npciPoolAccount){
		return null;
	}
 
	default List<TranLog> findByDateTxnType(Date date, List<String> txnType){
		return null;
	}
 
	default TranLog getByMerchantReferenceNo(String paymentRefNo, String merchantMmid, String mobileNo) {
		return null;
	}
 
	default TranLog getByRequestId(String paymentRefNo, String remittorMmid, String mobileNo) {
		return null;
	}
 
	default TranLog getByRequestIdTranType(String paymentRefNo, String remittorMmid, String mobileNo, String tranType) {
		return null;
	}
 
	default TranLog getByRequestIdBeneMMidBeneMobileNo(String paymentRefNo, String beneMmid, String benemobileNo) {
		return null;
	}
 
	default List<TranLog> findByRRN(List<String> rrn){
		return null;
	}
 
	default List<TranLog> findByCityRRN(String rrn){
		return null;
	}
 
	default List<TranLog> findByRRNRemittorMobileNo2323(String rrn, String remittorMobile, String remittorMMid){
		return null;
	}
 
	default List<TranLog> findByRRNRemittorAccNo(String rrn, String remittorAccNo){
		return null;
	}
 
	default List<TranLog> findByRRNRequestIDs(List<String> rrn, List<String> requestId){
		return null;
	}
 
	default TranLog findByRrnAndAcquirerIdAndTranType(String rrn, String acqId, String tranType) {
		return null;
	}
 
	default TranLog findByRrnAndtranInfoAndTranType(String rrn, String traninfo, String tranType) {
		return null;
	}
    //axis
	TranLog findBytxnId(String txnId);
	
	default TranLog findByTxnIdAndTranType(String txnid, String trantype) {
		return null;
	}
	//axis & ubi
	List<TranLog> findByTxnidAndRrnAndTrantypeIn(String txnid, String rrn, List<String> trantypeList);
    //axis
	TranLog findByRequestIdAndRemittorMMIDAndRemittorMobileNumberAndTranTypeOrderByRequestIdAsc(String requestId,
	        String remitterMmid, String remitterMobileNumber, String tranType);
    //axis
	TranLog findByRequestIdAndRemmitterMMIDAndRemmitterMobileNumber(String requestid, String remittermmid,
	        String remittermobilenumber);
    //axis & ubi
	TranLog save(TranLog tranlog);
 
 
	default List<TranLog> findByAcquirerIdAndRrnAndTranTypeInAndMessageType(String acquirerId, String rrn,
	        List<String> tranType, String messageType){
		return null;
	}
 
	default TranLog findByRrnAndMerchantIdAndTidAndTranTypeIn(String rrn, String merchantId, String tid, List<String> tranType) {
		return null;
	}
 
	default TranLog findByRrnAndMerchantIdAndTidAndTranType(String rrn, String merchantId, String tid, String tranType) {
		return null;
	}
 
	default List<TranLog> findByTxnDateBetween(Date beforeDate, Date afterDate){
		return null;
	}
 
	default Optional<TranLog> findById(Long id){
		return null;
	}
 
	default List<TranLog> findByTxnDateAfter(Date fromDate){
		return null;
	}
 
	default List<TranLog> findByTxnDateBetweenAndStatusInAndRemittorMobileNumber(Date startDate, Date endDate,
	        List<String> statuses, String remittorMobileNumber){
		return null;
	}
 
	default List<TranLog> findByTxnDateAndCreditAccountNumber(Date txnDate, String creditAccountNumber){
		return null;
	}
 
	default List<TranLog> findByTxnDateAndDebitAccountNumber(Date txnDate, String debitAccountNumber){
		return null;
	}
 
	default List<TranLog> findByTxnDateAndTranTypeIn(Date txnDate, List<String> tranType){
		return null;
	}
 
	default TranLog findByMerchantRefNumberAndMerchantIdAndRemittorMobileNumber(String merchantRefNumber, String merchantId,
	        String remittorMobileNumber) {
		return null;
	}
 
	default TranLog findByRequestIdAndMspId(String requestId, String mspId) {
		return null;
	}
 
	default TranLog findByRequestIdAndMspIdAndTranType(String requestId, String mspId, String tranType) {
		return null;
	}
 
	default Long findIdByMspIdAndBeneAccountAndTxnDate(String mspId, String accountNumber, Date txnDate) {
		return null;
	}
 
	default void update(TranLog log) {
		
	}
	
	default TranLog findByRrnAndTxnid(String orgRrn,String orgTxnId) {
		return null;
	}
	
	default TranLog findByRequesId(String requestId) {
		return null;
	}
	// Combined tranlog fetching for both UBI and AXIS
	default TranLog fetchTranlog(String requestId, String mspId, String tranType, String remitterMmid, String remitterMobileNumber) {
		return null;
	}
 
	default List<TranLog> saveAllChildTranLog(List<TranLog> tranLog) {
		return null;

	}

	default List<TranLog> findByParentTxnid(String parentTxnid) {
		return null;
	}
	
	default List<TranLog> findByParentRrnAndParentTxnId(String parentRrn, String parentTxnid) {
		return null;
	}

    /* PNB */
 	default TranLog findByRrnAndMidAndTidAndTranTypeIn(String rrn,String mid,String tid,List<String> tranType) {
		return null;
	}
	
	default TranLog findByRequestIdAndRemittorAccountNumber(String reqId, String remAcid) {
		return null;
	}

	default TranLog findByRrn(String rrn) {
		return null;
	}
}

