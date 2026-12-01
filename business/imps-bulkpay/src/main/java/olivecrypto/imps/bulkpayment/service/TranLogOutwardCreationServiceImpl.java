package olivecrypto.imps.bulkpayment.service;

import java.math.BigDecimal;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import olivecrypto.imps.bulkpayment.api.PayReqData;
import olivecrypto.imps.bulkpayment.config.ImpsPnbServerProperties;
import olivecrypto.imps.bulkpayment.config.PropertyConfigurationService;
import olivecrypto.imps.bulkpayment.exception.IMPSResponseCode;
import olivecrypto.imps.bulkpayment.exception.ImpsException;
import olivecrypto.imps.bulkpayment.model.CheckStatusOutward;
import olivecrypto.imps.bulkpayment.model.TranLogOutward;
import olivecrypto.imps.bulkpayment.repository.CheckStatusOutwardRepository;
import olivecrypto.imps.bulkpayment.repository.TranLogRepository;
import olivecrypto.imps.bulkpayment.util.DateUtil;
import olivecrypto.imps.bulkpayment.util.MoneyUtil;
import olivecrypto.imps.bulkpayment.vo.PaymentRequest;
import olivecrypto.imps.bulkpayment.vo.Result;

@Service
public class TranLogOutwardCreationServiceImpl implements TranLogCreationService {

	Logger log = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	TranLogRepository tranLogRepo;
	
	@Autowired
	PropertyConfigurationService propertyConfig;
	
	@Autowired
	ImpsPnbServerProperties impsPnbProp;
	
	@Autowired
	CheckStatusOutwardRepository chkTxnRepo;

	@Override
	@Transactional("transactionManager")
	public List<TranLogOutward> prepareTranLogOutwardwithPayReqData(PayReqData req, PaymentRequest channelRequest, TranLogOutward tranLogForCbsReq) throws ImpsException {
		
		
		log.info("{} - Preparing TranLog outward for rrn :: {}", req.getRrn(), req.getRrn());
		List<TranLogOutward> tranLogBulkObj = null;
		
		try {
			String localIPAddress = InetAddress.getLocalHost().getHostAddress();
		    tranLogBulkObj = req.getBeneficiaryDetails().stream().map(beneDetail -> {
				System.out.println("iretating bene details :: " + beneDetail.getBeneficiaryAccNo());
				System.out.println("iretating bene amount :: " + beneDetail.getAmount());
				TranLogOutward tranLog = new TranLogOutward();
				
				tranLog.setServerIp(localIPAddress);
				
				tranLog.setRemitterIFSC(req.getRemiIfsc());
				tranLog.setRemitterAcctype(req.getRemiAcType());
				tranLog.setRemitterLocation(channelRequest.getRemitterLocation());
				tranLog.setRemitterPincode(channelRequest.getRemitterPincode());
				tranLog.setRequestId(channelRequest.getRequestId());
				tranLog.setAcquirerId(req.getAcqId());
				Date receivedDate = DateUtil.getDate(DateUtil.getDate());
				tranLog.setTxnDate(tranLogForCbsReq.getTxnDate());
				tranLog.setSettlementDate(receivedDate);
				tranLog.setSource("BANK");
				tranLog.setRrn(beneDetail.getRrn());
				tranLog.setStan(req.getStan());
				tranLog.setRemittorAccountNumber(req.getRemiAc());
				tranLog.setDebitAccountNumber(req.getRemiAc());
				
				tranLog.setTranType(req.getTranType());
				tranLog.setTranChannel(channelRequest.getChannelId());
				tranLog.setAcquirerId(req.getAcqId());

				tranLog.setRemittorName(req.getRemittorName());
				tranLog.setBeneIFSC(beneDetail.getBeneficiaryIfsc());
				tranLog.setBeneAccountNumber(beneDetail.getBeneficiaryAccNo());
				tranLog.setTranInfo("P2AO");
				tranLog.setAmount(beneDetail.getAmount());
				tranLog.setRemarks(channelRequest.getTxnRemarks());
				tranLog.setSeqId(beneDetail.getSequenceId().toString());
				tranLog.setParentRrn(req.getRrn());
				tranLog.setParantId(tranLogForCbsReq.getId());
				
				return tranLog;
				
			}).collect(Collectors.toList());
		    tranLogRepo.saveAll(tranLogBulkObj);
			log.info("{} - Bulk TranLog outward is saved successfully for rrn :: {} ", req.getRrn(), req.getRrn());
			
		}catch (Exception e) {
			e.printStackTrace();
			throw new ImpsException(IMPSResponseCode.SYSTEM_MALFUNCTION.getCode(),IMPSResponseCode.SYSTEM_MALFUNCTION.getDesc() );
		}
		return tranLogBulkObj;
	}

	@Override
	@Transactional
	public TranLogOutward prepareTranLogForCbsReq(PayReqData req, PaymentRequest channelRequest, Result result) throws ImpsException {
			
		TranLogOutward tranLogcbs;
		try {
			
			String creditAccount= propertyConfig.getProperty("ACCOUNTS", impsPnbProp.getCreditaccount());
			
			log.info("{} - Preparing TranLog outward for Cbs Request of rrn :: {}", req.getRrn(), req.getRrn());
			String localIPAddress = InetAddress.getLocalHost().getHostAddress();
			//BigDecimal totalDebitAmount = req.getBeneficiaryDetails().stream().filter(filterAmount -> null != filterAmount.getAmount()).map(BeneficiaryDetails::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
			
			TranLogOutward tranLog = new TranLogOutward();
			
			tranLog.setServerIp(localIPAddress);
			tranLog.setRemitterIFSC(req.getRemiIfsc());
			tranLog.setRemitterAcctype(req.getRemiAcType());
			tranLog.setRemitterLocation(channelRequest.getRemitterLocation());
			tranLog.setRemitterPincode(channelRequest.getRemitterPincode());
			tranLog.setRequestId(channelRequest.getRequestId());
			tranLog.setAcquirerId(req.getAcqId());
			
			Date receivedDate = DateUtil.getDate(DateUtil.getDate());
			
			tranLog.setTxnDate(receivedDate);
			tranLog.setSettlementDate(receivedDate);
			tranLog.setSource("BANK");
			tranLog.setRrn(req.getRrn());
			tranLog.setStan(req.getStan());
			
			tranLog.setRemittorAccountNumber(req.getRemiAc());
			tranLog.setDebitAccountNumber(req.getRemiAc());
			
			tranLog.setTranType(req.getTranType());
			tranLog.setTranChannel(channelRequest.getChannelId());
			tranLog.setAcquirerId(req.getAcqId());

			tranLog.setRemittorName(req.getRemittorName());
			
			//tranLog.setBeneIFSC(beneDetail.getBeneficiaryIfsc());
			//tranLog.setBeneAccountNumber(beneDetail.getBeneficiaryAccNo());
			tranLog.setTranInfo("P2AB");
			tranLog.setAmount(MoneyUtil.toBigDecimalFromPaisa(MoneyUtil.toPaisa(result.getTotalAmount().toString())));
			tranLog.setRemarks(channelRequest.getTxnRemarks());
			//tranLog.setSeqId(beneDetail.getSeqId());
			tranLog.setCreditAccountNumber(creditAccount);
			
			tranLog.setTotalBeneCount(req.getTotalBeneCount());
			
			tranLogcbs = tranLogRepo.save(tranLog);
			log.info("{} - Prepared TranLog outward for Cbs Request of rrn :: {}", req.getRrn(), req.getRrn());
		}catch (Exception e) {
			e.printStackTrace();
			throw new ImpsException(IMPSResponseCode.SYSTEM_MALFUNCTION.getCode(),IMPSResponseCode.SYSTEM_MALFUNCTION.getDesc() );
		}
		return tranLogcbs;
	}

	@Override
	public TranLogOutward prepareTranLogForCbsRevReq(String creditAcNum, TranLogOutward trLog, BigDecimal totalRevAmt, Long failBeneCount) {
		
		
		TranLogOutward tranLogRev = new TranLogOutward();
		BeanUtils.copyProperties(trLog, tranLogRev,"id");
		
		
		tranLogRev.setPrevTranId(Long.valueOf(trLog.getTxnid()));
		tranLogRev.setDebitAccountNumber(trLog.getCreditAccountNumber());
		tranLogRev.setCreditAccountNumber(trLog.getDebitAccountNumber());
		tranLogRev.setTranInfo(trLog.getTranInfo()+"R");
		tranLogRev.setReversalRequired("YES");
		tranLogRev.setSentToNpci("NO");
		tranLogRev.setStatus("SENT_TO_NPCI");
		
		tranLogRev.setAmount(totalRevAmt);
		tranLogRev.setTotalBeneCount(failBeneCount);
		
		log.info("{} - Prepared TranLog outward for Cbs reversal Request of rrn :: {}", trLog.getRrn(), trLog.getRrn());
				
		return tranLogRev;
	}

	@Override
	@Transactional
	public List<CheckStatusOutward> prepareChkTxnLog(List<TranLogOutward> previousTranLog) {
		
		List<CheckStatusOutward> tranLogCT = new ArrayList<CheckStatusOutward>();
		BeanUtils.copyProperties(previousTranLog, tranLogCT, "id");
		
		List<CheckStatusOutward> chkTxnList = chkTxnRepo.saveAll(tranLogCT);
		log.info(" ChkTxn record inserted successfully for RRN {} ::", previousTranLog.get(0).getRrn());
		return chkTxnList;
	}
	
}
