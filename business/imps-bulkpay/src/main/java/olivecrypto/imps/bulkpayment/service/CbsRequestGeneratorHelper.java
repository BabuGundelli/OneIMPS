package olivecrypto.imps.bulkpayment.service;

import org.jpos.iso.ISOMsg;

import olivecrypto.imps.bulkpayment.api.PayReqData;
import olivecrypto.imps.bulkpayment.exception.ImpsException;
import olivecrypto.imps.bulkpayment.model.TranLogOutward;
import olivecrypto.imps.bulkpayment.vo.RemitterVo;
import olivecrypto.imps.bulkpayment.vo.ResponseBeneDetails;

public interface CbsRequestGeneratorHelper {
	
	ISOMsg p2aOutward(PayReqData req,TranLogOutward tranLog, RemitterVo remitterDetails) throws ImpsException;
	public ISOMsg reversal(TranLogOutward trLogOutwardRev, ResponseBeneDetails respBeneDetail, String reversalDebitAcc) throws ImpsException;
}
