package olivecrypto.imps.bulkpayment.service;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import org.npci.upi.schema.TxnSubType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import olivecrypto.imps.bulkpayment.api.BeneficiaryDetails;
import olivecrypto.imps.bulkpayment.api.ChkTxnReqData;
import olivecrypto.imps.bulkpayment.api.PayReqData;
import olivecrypto.imps.bulkpayment.config.ImpsPnbServerProperties;
import olivecrypto.imps.bulkpayment.config.PropertyConfigurationService;
import olivecrypto.imps.bulkpayment.model.TranLogOutward;
import olivecrypto.imps.bulkpayment.util.MessageConstants;
import olivecrypto.imps.bulkpayment.util.MoneyUtil;
import olivecrypto.imps.bulkpayment.util.ReqUtil;
import olivecrypto.imps.bulkpayment.util.StringUtils;
import olivecrypto.imps.bulkpayment.util.Util;
import olivecrypto.imps.bulkpayment.vo.BeneDetails;
import olivecrypto.imps.bulkpayment.vo.CheckStatusApiRequest;
import olivecrypto.imps.bulkpayment.vo.PaymentRequest;
import olivecrypto.imps.bulkpayment.vo.Result;

@Service
public class XmlConverterServiceImpl implements XmlConverterService {

	@Autowired
	ImpsPnbServerProperties impsPnbProp;
	
	@Autowired
	PropertyConfigurationService propertyConfig;
	
	@Autowired
	EntityStanUtil entityStanUtil;

	Logger log = LoggerFactory.getLogger(this.getClass());

	@Override
	public PayReqData createPayReqDataObj(PaymentRequest paymentRequest, String stan, String rrn, Result result) {
		log.info("{} - Prepairing PayReqData obj for the RequestID :: {} ", rrn, paymentRequest.getRequestId());

		PayReqData reqData = new PayReqData();

		reqData.setMsgId(Util.getBankMessageId(impsPnbProp.getBankShortCode()));
		reqData.setTxnid(Util.getBankTxnid(impsPnbProp.getBankShortCode()));
		reqData.setRefCategory(MessageConstants.TXN_REFCATEGORY);
		reqData.setSubType(TxnSubType.PAY.name());
		reqData.setPurpose(MessageConstants.TXN_PURPOSE);
		reqData.setAcqId(impsPnbProp.getOrgId());
		System.out.println("Channel name :: " + paymentRequest.getChannelId());
		reqData.setMcc(ReqUtil.getMcc(paymentRequest.getChannelId().toUpperCase()));
		System.out.println("channel :: " + reqData.getMcc());
		reqData.setInstitution(MessageConstants.TXN_INITIATIONMODE);
		reqData.setAmountInRs(MoneyUtil.convertPaisasToRs(MoneyUtil.toPaisa(result.getTotalAmount().toString())));

		String remiMobNumber = paymentRequest.getRemitterMobNo();
		if (remiMobNumber.length() == 0) {
			remiMobNumber = "0000000000";
		} else if (remiMobNumber.length() < 10) {
			remiMobNumber = StringUtils.leftPad(remiMobNumber, 10, '0');
		} else if (remiMobNumber.length() > 10) {
			remiMobNumber = remiMobNumber.substring(remiMobNumber.length() - 10);
		}

		remiMobNumber = "91" + remiMobNumber;

		reqData.setTid(ReqUtil.getTid(impsPnbProp.getBankShortCode(), remiMobNumber));
		reqData.setMid(ReqUtil.getMid(impsPnbProp.getBankShortCode(), remiMobNumber));
		reqData.setLocation(ReqUtil.getLoc(impsPnbProp.getBankShortCode(), remiMobNumber));
		if ("M".equalsIgnoreCase(paymentRequest.getChannelId()) || "MOB".equalsIgnoreCase(paymentRequest.getChannelId())) {
			reqData.setDeviceType("MOB");
		} else {
			reqData.setDeviceType("INET");
		}
		
		reqData.setChannel(paymentRequest.getChannelId());

		reqData.setRrn(rrn);
		reqData.setStan(stan);
		reqData.setRemarks(paymentRequest.getTxnRemarks());
		reqData.setRemiAc(paymentRequest.getRemitterAccNo());
		reqData.setRemiAcType(paymentRequest.getRemitterAcctype());
		reqData.setRemiIfsc(impsPnbProp.getRemitterBankIfsc());
		reqData.setRemittorName(paymentRequest.getRemitterName());
		reqData.setRemiMobileNumber(remiMobNumber);
		reqData.setRemiMMID(propertyConfig.getProperty("NPCI", "this.bank.nbin")+"000");
		reqData.setTranType("48");
		
		AtomicInteger counter = new AtomicInteger();
		List<BeneficiaryDetails> beneDetailsList = result.getTempBeneDetails().stream().map(beneDetails -> {
			int sequenceNumber = counter.incrementAndGet();
			String npciStan = entityStanUtil.getNPCINextStan();
			String payeeRRN = ReqUtil.getRrn(npciStan);
			String payeeTxnId = Util.getBankTxnid(impsPnbProp.getBankShortCode());
			return setBeneList(beneDetails, payeeRRN, payeeTxnId, sequenceNumber);
		}).collect(Collectors.toList());
		reqData.setTotalBeneCount(result.getTotalTxnCount());
		reqData.setBeneficiaryDetails(beneDetailsList);
		
		reqData.getBeneficiaryDetails().stream().forEach(k ->System.out.println("::" + k.getAmount()));
		
		return reqData;
	}

	private BeneficiaryDetails setBeneList(BeneDetails beneDetail, String payeeRRN, String txnId, int sequenceId) {
		
		BeneficiaryDetails bd = new BeneficiaryDetails();
		bd.setBeneficiaryAccNo(beneDetail.getBeneficiaryAccNo());
		bd.setBeneficiaryIfsc(beneDetail.getBeneficiaryIfsc());
		bd.setBeneficiaryAccType(null != beneDetail.getBeneficiaryAccType() ? beneDetail.getBeneficiaryAccType() : "SAVINGS");
		bd.setBeneficiaryName(null != beneDetail.getBeneficiaryName() ? beneDetail.getBeneficiaryName() : "");
		bd.setAmount(MoneyUtil.toBigDecimalFromString(beneDetail.getAmount()));
		bd.setRrn(payeeRRN);
		bd.setTxnid(txnId);	
		bd.setSequenceId(sequenceId);
		return bd;
	}

	@Override
	public ChkTxnReqData createChkTxnRequest(TranLogOutward orgtrLog, String stan) {

		ChkTxnReqData chktxn = new ChkTxnReqData();
		
			chktxn.setAcqId(orgtrLog.getAcquirerId());
			chktxn.setInstitution(MessageConstants.TXN_INITIATIONMODE);
			chktxn.setMsgId(Util.getBankMessageId(impsPnbProp.getBankShortCode()));
			chktxn.setRefCategory(MessageConstants.TXN_REFCATEGORY);
			chktxn.setSubType(TxnSubType.PAY.name());
			
			 chktxn.setOrgTxnId(orgtrLog.getTxnid());
		     chktxn.setOrgRrn(orgtrLog.getParentRrn());
		     chktxn.setRrn(ReqUtil.getRrn(stan));
		     chktxn.setOrgTxnDate(orgtrLog.getTxnDate().toString());
		     chktxn.setOrgMsgId(orgtrLog.getMsgId());
		     chktxn.setRemarks("IMPS");
		     chktxn.setStan(stan);
	
		return chktxn;
	}
	
//	public static void main(String[] args) {
//		List<String> of = List.of("1","2","3","4");
//		AtomicInteger counter = new AtomicInteger();
//		of.stream().map(c -> {
//			System.out.println(">>>>>>>>>>" + c);
//			int incrementAndGet = counter.incrementAndGet();
//			System.out.println(">> " + incrementAndGet);
//			return incrementAndGet;
//		}).collect(Collectors.toList());
//		
//		System.out.println("Total Count :: " + counter);
//	}

}
