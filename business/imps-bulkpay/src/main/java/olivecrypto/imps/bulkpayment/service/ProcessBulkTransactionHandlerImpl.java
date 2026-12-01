package olivecrypto.imps.bulkpayment.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import org.jpos.iso.ISOMsg;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.bulkpayment.api.ChkTxnReqData;
import olivecrypto.imps.bulkpayment.api.ChkTxnRespData;
import olivecrypto.imps.bulkpayment.api.FutureResult;
import olivecrypto.imps.bulkpayment.api.PayReqData;
import olivecrypto.imps.bulkpayment.api.PayRespData;
import olivecrypto.imps.bulkpayment.config.ImpsPnbServerProperties;
import olivecrypto.imps.bulkpayment.config.PropertyConfigurationService;
import olivecrypto.imps.bulkpayment.exception.ImpsException;
import olivecrypto.imps.bulkpayment.model.RequestLog;
import olivecrypto.imps.bulkpayment.model.ResultCode;
import olivecrypto.imps.bulkpayment.model.TranLogOutward;
import olivecrypto.imps.bulkpayment.npci.service.IMPSOutwardReqSender;
import olivecrypto.imps.bulkpayment.repository.CheckStatusOutwardRepository;
import olivecrypto.imps.bulkpayment.repository.ResultCodeRepository;
import olivecrypto.imps.bulkpayment.repository.TranLogRepository;
import olivecrypto.imps.bulkpayment.util.ResponseUtil;
import olivecrypto.imps.bulkpayment.vo.CbsResponse;
import olivecrypto.imps.bulkpayment.vo.CheckStatusApiRequest;
import olivecrypto.imps.bulkpayment.vo.CheckStatusApiResponse;
import olivecrypto.imps.bulkpayment.vo.IMPSMessage;
import olivecrypto.imps.bulkpayment.vo.PaymentRequest;
import olivecrypto.imps.bulkpayment.vo.PaymentResponse;
import olivecrypto.imps.bulkpayment.vo.RemitterVo;
import olivecrypto.imps.bulkpayment.vo.ResponseBeneDetails;
import olivecrypto.imps.bulkpayment.vo.ResponseBeneDetailsP2A;

@Service
public class ProcessBulkTransactionHandlerImpl implements ProcessBulkTransactionHandler {

	Logger logger = LoggerFactory.getLogger(getClass());

	@Autowired
	Host host;

	@Autowired
	ImpsPnbServerProperties impsPnbProp;

	@Autowired
	IMPSOutwardReqSender reqSender;

	@Autowired
	MuxService mux;

	@Autowired
	TranLogCreationService tranLogCreationService;

	@Autowired
	CbsRequestGeneratorHelper cbsReqGeneratorHelper;

	@Autowired
	TranLogRepository tranLogRepo;
	
	@Autowired
	ResultCodeRepository resultCodeRepo;
	
	@Autowired
	CheckStatusOutwardRepository chkTxnOutwardRepo;
	
	@Autowired
	PropertyConfigurationService propertyConfig;

	@Override
	public void process(PaymentRequest paymentRequest, List<TranLogOutward> tranLog, TranLogOutward tranLogCbsReq,
			PayReqData reqPay, RemitterVo remiVo, List<RequestLog> validationFailVo,
			DeferredResult<PaymentResponse<ResponseBeneDetailsP2A>> dr) throws ImpsException {
		System.out.println("Entering into cbs request ::");
		CompletableFuture<CbsResponse> cfCbsResponse = host.prepareRequestAndSendToCBS(reqPay, tranLogCbsReq, tranLog,
				remiVo);

		cfCbsResponse.thenAccept(response -> {

			if (null != response.getCbsRespCode() && response.getCbsRespCode().equals("000")) {

				
				System.out.println("Txn id ::::: " + tranLogCbsReq.getTxnid());
				mux.subscribe(tranLogCbsReq.getTxnid(), impsPnbProp.getNpciReqPayTimeOut(), new ResponseListener<String>() {
					@Override
					public void responseReceived(IMPSMessage msg) {

						PayRespData respPay = (PayRespData) msg.getPayLoad();
						System.out.println("respPay :: " + respPay);
						// checking for reversal
						processReversal(respPay, tranLogCbsReq);

						List<ResponseBeneDetailsP2A> respListBeneDetailsP2A = new ArrayList<ResponseBeneDetailsP2A>();

						PaymentResponse<ResponseBeneDetailsP2A> sendJsonResponse = ResponseUtil
								.sendJsonResponse(tranLogCbsReq.getAuxrc(), respPay.getRrn(), tranLogCbsReq.getTxnDate() ,paymentRequest, respPay);

						if (null != validationFailVo) {
							validationFailVo.forEach(ValidationFailReq -> {
								ResponseBeneDetailsP2A respBenedetail = new ResponseBeneDetailsP2A();

								respBenedetail.setNpciResponseCode(ValidationFailReq.getResponseCode());
								respBenedetail.setBeneficiaryAccNo(ValidationFailReq.getBeneAccNum());
								respBenedetail.setNpciStatus("FAILURE");

								respListBeneDetailsP2A.add(respBenedetail);
							});

						}

						// adding validation fail beneficiary list to the channel response
						sendJsonResponse.getResponseBeneficiaryDetails().addAll(respListBeneDetailsP2A);

						dr.setResult(sendJsonResponse);
					}

					@Override
					public void expired() {
						// Time Out
						PaymentResponse<ResponseBeneDetailsP2A> sendFailJsonResponse = ResponseUtil
								.sendJsonResponse(tranLogCbsReq.getAuxrc(), reqPay.getRrn(), tranLogCbsReq.getTxnDate(),paymentRequest, null);

							dr.setResult(sendFailJsonResponse);
					}
				});
				reqSender.sendToNPCI(reqPay);
			} else {

				// fail cbs response case
//				PaymentResponse<ResponseBeneDetailsP2A> sendFailJsonResponse = ResponseUtil
//						.sendFailJsonResponse(response.getCbsRespCode(), reqPay.getRrn(), paymentRequest);
				
				PaymentResponse<ResponseBeneDetailsP2A> sendFailJsonResponse = ResponseUtil
					.sendJsonResponse(tranLogCbsReq.getAuxrc(), reqPay.getRrn(), tranLogCbsReq.getTxnDate(), paymentRequest, null);

				dr.setResult(sendFailJsonResponse);

			}

		});
	}
	
	@Async(value="revReqPay")
	private void processReversal(PayRespData respPay, TranLogOutward tranLogCbsReq) {

		try {
			List<ResponseBeneDetails> failBeneDetails = respPay.getResponseBeneDetails().stream()
					.filter(f -> !"00".equals(f.getRespCode()) && !"91".equals(f.getRespCode())).collect(Collectors.toList());

			Long failBeneCount = (long) failBeneDetails.size();
			System.out.println("response Fail count :: " + failBeneCount);
			logger.info("{} - response Fail count :: {} ", respPay.getRrn(), failBeneCount);
			if (failBeneCount > 0) {
				String reversalDebitAcc = propertyConfig.getProperty("ACCOUNTS", impsPnbProp.getReversalDebitAccount());
				failBeneDetails.forEach(failBene -> {
					try {
						ISOMsg p2ainward = cbsReqGeneratorHelper.reversal(tranLogCbsReq, failBene, reversalDebitAcc);
						FutureResult<CbsResponse> reversalCBSResp = host.sendToCBS(p2ainward);
						
						reversalCBSResp.thenAccept(response -> {
							
							if (null != response.getCbsRespCode() && response.getCbsRespCode().startsWith("000")) {
								tranLogRepo.updateOrgTranLogForReversal(true, "NO", failBene.getPayeeRRN(), respPay.getTxnid());
								logger.info("{} - Reversal completed and tranLog updated for child rrn :: {} and sequenceId :: {}", respPay.getRrn(), failBene.getPayeeRRN(), failBene.getSeqNum());
							}
						});
					} catch (ImpsException e) {
						logger.info("Exception while reversing the amount for child rrn :: {} and sequenceId :: {} and exception is {} ", failBene.getPayeeRRN(), failBene.getSeqNum(), e.getMessage());
						e.printStackTrace();
					}
				});
				
			} else {
				logger.info("{} - Reversal not required for rrn :: {} ", tranLogCbsReq.getRrn());
			}

		} catch (Exception e) {
			e.printStackTrace();
			logger.info("Exception while processsing the reversal request for rrn :: {} ", tranLogCbsReq.getRrn());
			
			//e.printStackTrace();
		}
	}

	@Override
	public void processChkTxn(List<TranLogOutward> trLogList, CheckStatusApiRequest ctApiRequest, ChkTxnReqData chkTxnRequest, DeferredResult<CheckStatusApiResponse<ResponseBeneDetailsP2A>> dr) {
		
		reqSender.sendToNPCIChxTxn(chkTxnRequest);

		mux.subscribe(chkTxnRequest.getTxnid(), 20000L, new ResponseListener<String>() {
			
			@Override
			public void responseReceived(IMPSMessage msg) {
				
				ChkTxnRespData chkTxnRespData = (ChkTxnRespData) msg.getPayLoad();
				
				//Updating CheckTxn Table
				chkTxnRespData.getResponseBeneDetails().forEach(respChktxnBene -> {
					 updateChkTxnLog(chkTxnRespData, respChktxnBene);
				});
				
				CheckStatusApiResponse<ResponseBeneDetailsP2A> sendCheckStatusChannelResponse = ResponseUtil.sendCheckStatusChannelResponse(chkTxnRequest.getOrgRrn(), ctApiRequest, chkTxnRespData);
				
				dr.setResult(sendCheckStatusChannelResponse);
			}

			@Override
			public void expired() {
				
				// RespChk txn not getting with in time from NPCI
				logger.info("RespChk txn not getting with in time from NPCI for RequestId :: {} ", ctApiRequest.getRequestId());
				CheckStatusApiResponse<ResponseBeneDetailsP2A> sendTimeoutCheckStatusChannelResponse = ResponseUtil.sendTimeoutCheckStatusChannelResponse(chkTxnRequest.getOrgRrn(), ctApiRequest, trLogList);
				
				dr.setResult(sendTimeoutCheckStatusChannelResponse);
			}
		});

	}
	
	private void updateChkTxnLog(ChkTxnRespData chkTxnRespData, ResponseBeneDetails responseBeneDetails) {
		
		try {
			
			String responseCode = responseBeneDetails.getRespCode();
			
			String beneName = null;
			String status;
			String failureReason;
			String txnId = chkTxnRespData.getTxnid();
			Long seqNum = Long.valueOf(responseBeneDetails.getSeqNum());
			if (null != responseBeneDetails.getBeneName()) {
				beneName = responseBeneDetails.getBeneName();
			}
			
			ResultCode rc = resultCodeRepo.findByCode(responseBeneDetails.getRespCode());
			
			String responseDesc =  "";
			if(rc!=null && rc.getDescription()!=null ) {
				
				responseDesc = rc.getDescription();
			}
			
			if(responseBeneDetails.getRespCode().equals("00")) {
				status = "COMPLETED";
				responseCode = responseBeneDetails.getRespCode();
				failureReason = responseDesc;
			}else if(responseBeneDetails.getRespCode().equals("91")) {
				status = "COMPLETED";
				responseCode = responseBeneDetails.getRespCode();
				logger.info("Deemed Reason:::{}",responseDesc);
				failureReason = responseDesc;
			}else {
				status = "COMPLETED";
				responseCode = responseBeneDetails.getRespCode();
				failureReason = responseDesc;
			}
			
			chkTxnOutwardRepo.updateChkTxnOutwardLog(failureReason, responseCode, status, beneName, txnId, seqNum);
			
			if(responseBeneDetails.getRespCode().equals("00")) {
				Date modifiedDate = new Date();
				String modifiedDescription = "UPDATED RC BASED CT";
				String beneficiaryName = responseBeneDetails.getBeneName();
				String respCode = responseBeneDetails.getRespCode();
				
				String payeeRrn = responseBeneDetails.getPayeeRRN();
				String sequenceNum = responseBeneDetails.getSeqNum();
				
				tranLogRepo.updateOrgTranLog(modifiedDate, modifiedDescription, respCode, beneficiaryName, payeeRrn, sequenceNum);
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

}
