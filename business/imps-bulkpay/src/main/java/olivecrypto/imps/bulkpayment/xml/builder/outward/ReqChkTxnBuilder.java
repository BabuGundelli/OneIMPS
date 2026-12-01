package olivecrypto.imps.bulkpayment.xml.builder.outward;

import org.npci.upi.schema.HeadType;
import org.npci.upi.schema.PayConstant;
import org.npci.upi.schema.PayTrans;
import org.npci.upi.schema.ReqChkTxn; 
import org.npci.upi.schema.TxnSubType;

import olivecrypto.imps.bulkpayment.api.ChkTxnReqData;
import olivecrypto.imps.bulkpayment.exception.MessageBuilderException;
import olivecrypto.imps.bulkpayment.util.DateUtil;
import olivecrypto.imps.bulkpayment.util.MessageConstants;


public class ReqChkTxnBuilder {

	ReqChkTxn reqChkTxn = new ReqChkTxn();
	
	public  static ReqChkTxnBuilder create() {
		return new ReqChkTxnBuilder();
	}
	
	
	public  ReqChkTxnBuilder withHead(ChkTxnReqData request) {
		HeadType head = new HeadType();
		head.setVer(MessageConstants.HEAD_VER);
		head.setOrgId(request.getAcqId());//verify
		head.setTs(DateUtil.getDate().toString());
		head.setProdType(MessageConstants.HEAD_PRODTYPE);
		
		head.setMsgId(request.getMsgId());
		
		reqChkTxn.setHead(head);
		return this;
	}
	
	public ReqChkTxnBuilder withTxn(ChkTxnReqData request) {
		PayTrans payTrans = new PayTrans();
		payTrans.setId(request.getTxnid());
		payTrans.setNote(request.getRemarks());
		payTrans.setCustRef(request.getRrn());
		payTrans.setRefId(request.getStan());
		payTrans.setRefUrl("https://www.npci.org.in/");
		payTrans.setTs(DateUtil.getDate().toString());
		payTrans.setRefCategory(MessageConstants.TXN_REFCATEGORY);
		
		payTrans.setType(PayConstant.CHK_BANK_STATUS);
		payTrans.setSubType(TxnSubType.PAY);
		payTrans.setPurpose(MessageConstants.BULK_TXN_PURPOSE);
		
		payTrans.setOrgRrn(request.getOrgRrn());
		payTrans.setOrgTxnId(request.getOrgTxnId());
		payTrans.setOrgTxnDate(request.getOrgTxnDate());
		payTrans.setInitiationMode(request.getInstitution());

		reqChkTxn.setTxn(payTrans);
	 return this;
	}
 
	
	public ReqChkTxn build() throws MessageBuilderException {
        if(reqChkTxn.getTxn()==null || reqChkTxn.getHead()==null  || reqChkTxn.getTxn().getType() == null || reqChkTxn.getTxn().getOrgTxnId()==null) {
                throw new MessageBuilderException("Unable to create ReqChkTxn. Verify all the inputs required.");
        }
        return reqChkTxn;
}

}
