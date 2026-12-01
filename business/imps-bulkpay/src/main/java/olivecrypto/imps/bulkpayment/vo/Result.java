package olivecrypto.imps.bulkpayment.vo;

import java.math.BigDecimal;
import java.util.List;

import olivecrypto.imps.bulkpayment.model.RequestLog;

public class Result {
	
	private List<BeneDetails> tempBeneDetails;
	private BigDecimal totalAmount;
	private Long totalTxnCount;
	List<RequestLog> validationFailVo;
	List<RequestLog> validationSuccessVo;
	
	public Result(List<BeneDetails> tempBeneDetails, BigDecimal totalAmount, Long totalTxnCount, List<RequestLog> validationFailVo, List<RequestLog> validationSuccessVo) {
		this.tempBeneDetails = tempBeneDetails;
		this.totalAmount = totalAmount;
		this.totalTxnCount = totalTxnCount;
		this.validationFailVo = validationFailVo;
		this.validationSuccessVo = validationSuccessVo;
	}
	
	public List<BeneDetails> getTempBeneDetails() {
		return tempBeneDetails;
	}
	public void setTempBeneDetails(List<BeneDetails> tempBeneDetails) {
		this.tempBeneDetails = tempBeneDetails;
	}
	public BigDecimal getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}
	public Long getTotalTxnCount() {
		return totalTxnCount;
	}
	public void setTotalTxnCount(Long totalTxnCount) {
		this.totalTxnCount = totalTxnCount;
	}

	public List<RequestLog> getValidationFailVo() {
		return validationFailVo;
	}

	public void setValidationFailVo(List<RequestLog> validationFailVo) {
		this.validationFailVo = validationFailVo;
	}

	public List<RequestLog> getValidationSuccessVo() {
		return validationSuccessVo;
	}

	public void setValidationSuccessVo(List<RequestLog> validationSuccessVo) {
		this.validationSuccessVo = validationSuccessVo;
	}
}
