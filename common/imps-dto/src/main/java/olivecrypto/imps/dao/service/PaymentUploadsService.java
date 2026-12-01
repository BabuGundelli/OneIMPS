package olivecrypto.imps.dao.service;

import java.util.List;

import olivecrypto.imps.domain.PaymentUploads;

public interface PaymentUploadsService {
	List<PaymentUploads> getPendingRequests();

	public PaymentUploads findById(long id);

	List<PaymentUploads> findByStatus(String status); // use in service: findByStatus("PENDING")

	List<PaymentUploads> findByBatchIdAndStatus(long batchId, String status);

	List<PaymentUploads> findByBatchId(long batchId);

	boolean existsByFileName(String fileName);

	void updateStatus(List<Long> batchIds, String status, String updatedBy);

	void save(PaymentUploads uploads);

	void update(PaymentUploads uploads);
}
