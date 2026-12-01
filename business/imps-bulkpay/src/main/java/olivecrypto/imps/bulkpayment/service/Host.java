package olivecrypto.imps.bulkpayment.service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.jpos.util.NameRegistrar.NotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import olivecrypto.imps.bulkpayment.api.FutureResult;
import olivecrypto.imps.bulkpayment.api.PayReqData;
import olivecrypto.imps.bulkpayment.config.ImpsPnbServerProperties;
import olivecrypto.imps.bulkpayment.exception.IMPSResponseCode;
import olivecrypto.imps.bulkpayment.exception.ImpsException;
import olivecrypto.imps.bulkpayment.model.ExternalResultCode;
import olivecrypto.imps.bulkpayment.model.ResultCode;
import olivecrypto.imps.bulkpayment.model.TranLogOutward;
import olivecrypto.imps.bulkpayment.repository.ExternalResultCodeRepository;
import olivecrypto.imps.bulkpayment.repository.ResultCodeRepository;
import olivecrypto.imps.bulkpayment.repository.TranLogRepository;
import olivecrypto.imps.bulkpayment.vo.CbsResponse;
import olivecrypto.imps.bulkpayment.vo.RemitterVo;

@Service
public class Host {

	Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	CbsRequestGeneratorHelper cbsReqGeneratorHelper;

	@Autowired
	ImpsPnbServerProperties impsPnbProp;

	@Autowired
	ExternalResultCodeRepository externalResultCodeRepo;

	@Autowired
	ResultCodeRepository resultCodeRepo;

	@Autowired
	TranLogRepository tranLogRepo;

	@Autowired
	TranLogCreationService tranLogCreationService;

	public CompletableFuture<CbsResponse> prepareRequestAndSendToCBS(PayReqData payReqData,
			TranLogOutward tranLogCbsReq, List<TranLogOutward> tranLog, RemitterVo remiVo) throws ImpsException {

		ISOMsg cbsReq = cbsReqGeneratorHelper.p2aOutward(payReqData, tranLogCbsReq, remiVo);
		FutureResult<CbsResponse> cbsRespFuture = new FutureResult<>();
		Long cbsTimeout = Long.valueOf(impsPnbProp.getCbsTimeOut());
		String targetMux = impsPnbProp.getCbsOffusHostMux();// cfg.get("target_mux");

		try {
			MUX qmux = QMUX.getMUX(targetMux);
			if (qmux.isConnected()) {
				qmux.request(cbsReq, cbsTimeout, new ISOResponseListener() {
					@Override
					public void responseReceived(ISOMsg response, Object req) {
						/*
						 * How to prepare CbsResponse needed for actual req i.e NameEnquiry, Credit
						 * (bene name), "balance etc"
						 */

						CbsResponse cbsRes = CbsResponse.create();
						cbsRes.setCbsRespCode(response.getString(39));
						cbsRes.setNpciRespCode(mapCode(response.getString(39)));
						cbsRes.setAuthCode(response.getString(12).substring(response.getString(12).length() - 6));
						
						cbsRes = validateCBSResponse(response, cbsRes);
						
						ResultCode rc = resultCodeRepo.findByCode(cbsRes.getNpciRespCode());
						// if(cbsRes.getNpciRespCode().equals("00"))payReqData.setOrgTs(DateUtil.getDate().toString());
						log.info("CBS Response Received for RRN::{}", response.getString(37));
						updateTranlog(tranLogCbsReq, tranLog, cbsRes, cbsReq, payReqData, rc);
						log.info("CBS Response Received for RRN after updating tranlog::{}", response.getString(37));
			
						if (cbsRes.getNpciRespCode().startsWith("91") && null != remiVo.getCustomerId()) {
							// sendSMS91(tranLog, rvo);

						} else if (!cbsRes.getNpciRespCode().startsWith("00") && null != remiVo.getCustomerId()) {
							// sendSMSFail(tranLog, rvo);
						}
						log.info("CBS call Completed for RRN::{}", response.getString(37));
						cbsRespFuture.complete(cbsRes);

					}

					@Override
					public void expired(Object req) {
						// Timeout
						CbsResponse cbsRes = CbsResponse.create();
						cbsRes.setNpciRespCode(IMPSResponseCode.TIMEOUT.getCode());
						ResultCode rc = resultCodeRepo.findByCode(cbsRes.getNpciRespCode());
						updateTranlog(tranLogCbsReq, tranLog, cbsRes, cbsReq, payReqData, rc);
						if (null != remiVo.getCustomerId()) {
							// sendSMS91(tranLog, rvo);

						}
						cbsRespFuture.complete(cbsRes);
					}
				}, cbsReq);
			} else {
				// No Route to Host
				log.warn("No Connection to Host::{} ", targetMux);

				CbsResponse cbsRes = CbsResponse.create();
				cbsRes.setCbsRespCode(IMPSResponseCode.CBS_OFFLINE.getCode());
				cbsRes.setNpciRespCode(IMPSResponseCode.CBS_OFFLINE.getCode());
				ResultCode rc = resultCodeRepo.findByCode(cbsRes.getNpciRespCode());
				updateTranlog(tranLogCbsReq, tranLog, cbsRes, cbsReq, payReqData, rc);
				cbsRespFuture.complete(cbsRes);
				// CBS Offline
			}
		} catch (ISOException e) {
			CbsResponse cbsRes = CbsResponse.create();
			cbsRes.setNpciRespCode(IMPSResponseCode.TIMEOUT.getCode());
			ResultCode rc = resultCodeRepo.findByCode(cbsRes.getNpciRespCode());
			updateTranlog(tranLogCbsReq, tranLog, cbsRes, cbsReq, payReqData, rc);
			if (null != remiVo.getCustomerId()) {
				// sendSMS91(tranLog,rvo);
			}
			cbsRespFuture.complete(cbsRes);
		} catch (NotFoundException e) {
			log.warn("CBS Mux not available for {}", e.getMessage());
			CbsResponse cbsRes = CbsResponse.create();
			cbsRes.setNpciRespCode(IMPSResponseCode.SYSTEM_MALFUNCTION.getCode());
			ResultCode rc = resultCodeRepo.findByCode(cbsRes.getNpciRespCode());
			updateTranlog(tranLogCbsReq, tranLog, cbsRes, cbsReq, payReqData, rc);
			cbsRespFuture.complete(cbsRes);
		}

		return cbsRespFuture;
	}

	private String mapCode(String code) {

		Optional<ExternalResultCode> optionalResultcode = externalResultCodeRepo.findById("CBS." + code.trim());

		if (optionalResultcode.isPresent()) {
			ExternalResultCode resultCode = optionalResultcode.get();
			if ("MA".equalsIgnoreCase(resultCode.getIrc().getCode())) {
				// ctx.put("TAG58", resultCode.getDescription());
				return "TAG58";
			}
			return resultCode.getIrc().getCode();
		} else {
			return IMPSResponseCode.TIMEOUT.getCode();
		}
	}
	
	
	private CbsResponse validateCBSResponse(ISOMsg cbsResponse, CbsResponse cbsRes) {
		
		if(cbsResponse.getString(39).equals("119")){
        	if(cbsResponse.hasField(125)){
        		if(cbsResponse.getString(125).startsWith("INACTIVE"))cbsRes.setNpciRespCode(IMPSResponseCode.BENE_ACCNT_INFO_ABSENT.getCode());
        		else if(cbsResponse.getString(125).startsWith("FROZEN"))cbsRes.setNpciRespCode(IMPSResponseCode.ACCOUNT_BLOCKED.getCode());
        		else if(cbsResponse.getString(125).startsWith("CLOSED"))cbsRes.setNpciRespCode(IMPSResponseCode.ACCOUNT_CLOSED.getCode());
        		else if(cbsResponse.getString(125).startsWith("NRE"))cbsRes.setNpciRespCode(IMPSResponseCode.NRE_ACCOUNT.getCode());
        		else if(cbsResponse.getString(125).startsWith("DORMANT"))cbsRes.setNpciRespCode(IMPSResponseCode.ACCOUNT_BLOCKED.getCode());
        		
        	}else cbsRes.setNpciRespCode(IMPSResponseCode.BENE_ACCNT_INFO_ABSENT.getCode());
        } 
		return cbsRes;
	}
	

	private void updateTranlog(TranLogOutward tranLogOutward, List<TranLogOutward> tranLogList, CbsResponse response,
			ISOMsg cbsReq, PayReqData payReq, ResultCode rc) {

		if (null != response.getNpciRespCode() && !response.getNpciRespCode().equals("00")) {
			String responseDesc = "";
			if (null != rc && null != rc.getDescription()) {
				responseDesc = rc.getDescription();
			}
			tranLogOutward.setFailureReason(responseDesc);
			log.info("Failure Reason:::{}", responseDesc);
		} else {
			tranLogOutward.setSentToNpci("YES");
			tranLogOutward.setTxnid(payReq.getTxnid());
			tranLogOutward.setMsgId(payReq.getMsgId());
			tranLogOutward.setTid(payReq.getTid());
			tranLogOutward.setMid(payReq.getMid());
			tranLogOutward.setInitiationMode(payReq.getInstitution());
			tranLogOutward.setPurpose(payReq.getPurpose());
			tranLogOutward.setSubType(payReq.getSubType());
			tranLogOutward.setRefCategory(payReq.getRefCategory());
		}

		tranLogOutward.setAuxrc(response.getCbsRespCode());

		tranLogOutward.setCreditAccountNumber(cbsReq.getString(103).substring(21));
		tranLogOutward.setAuxrrn(cbsReq.getString(11));
//		tranLogOutward.setAuxstan(cbsReq.getString(12));
		tranLogOutward.setAuxmid(cbsReq.getString(32));
		tranLogOutward.setAuxtid(cbsReq.getString(123));

		if (!response.getNpciRespCode().equals("00"))
			tranLogOutward.setResponseCode(response.getNpciRespCode());

		if (null != response.getAuthCode()) {
			tranLogOutward.setAuxAuthCode(response.getAuthCode());
			tranLogOutward.setAuthCode(response.getAuthCode());
		}

		// updating main record
		tranLogRepo.save(tranLogOutward);

		List<TranLogOutward> updatedTranLogList = tranLogList.stream().map(tranLog -> {

			if (null != response.getNpciRespCode() && !response.getNpciRespCode().equals("00")) {
				String responseDesc = "";

				if (null != rc && null != rc.getDescription()) {
					responseDesc = rc.getDescription();
				}
				tranLog.setFailureReason(responseDesc);
				log.info("Failure Reason:::{}", responseDesc);
			} else {
				tranLog.setSentToNpci("YES");
				tranLog.setTxnid(payReq.getTxnid());
				tranLog.setMsgId(payReq.getMsgId());
				tranLog.setTid(payReq.getTid());
				tranLog.setMid(payReq.getMid());
				tranLog.setInitiationMode(payReq.getInstitution());
				tranLog.setPurpose(payReq.getPurpose());
				tranLog.setSubType(payReq.getSubType());
				tranLog.setRefCategory(payReq.getRefCategory());
			}

			tranLog.setAuxrc(response.getCbsRespCode());

			tranLog.setCreditAccountNumber(cbsReq.getString(103).substring(21));
			tranLog.setAuxrrn(cbsReq.getString(11));
//			tranLog.setAuxstan(cbsReq.getString(12));
			tranLog.setAuxmid(cbsReq.getString(32));
			tranLog.setAuxtid(cbsReq.getString(123));

			if (!response.getNpciRespCode().equals("00"))
				tranLog.setResponseCode(response.getNpciRespCode());

			if (null != response.getAuthCode()) {
				tranLog.setAuxAuthCode(response.getAuthCode());
				tranLog.setAuthCode(response.getAuthCode());
			}

			return tranLog;
		}).collect(Collectors.toList());
		tranLogRepo.saveAll(updatedTranLogList);
	}
	
	public FutureResult<CbsResponse> sendToCBS(ISOMsg request){
		
		String targetMux = impsPnbProp.getCbsOffusHostMux();
		FutureResult<CbsResponse> cbsRespFuture = new FutureResult<>();
		Long cbsTimeout = Long.valueOf(impsPnbProp.getCbsTimeOut());
		
		try {
			MUX qmux = QMUX.getMUX(targetMux);
			if (!qmux.isConnected()) {
				log.warn("No Connection to Host::{} ", targetMux);

				CbsResponse cbsRes = CbsResponse.create();
				cbsRes.setCbsRespCode(IMPSResponseCode.CBS_OFFLINE.getCode());
				cbsRes.setNpciRespCode(IMPSResponseCode.CBS_OFFLINE.getCode());
				
				cbsRespFuture.complete(cbsRes);
			}else {
				qmux.request(request, cbsTimeout, new ISOResponseListener() {

					@Override
					public void responseReceived(ISOMsg response, Object req) {
						
						CbsResponse cbsRes = CbsResponse.create();
						cbsRes.setCbsRespCode(response.getString(39));
						cbsRes.setNpciRespCode(mapCode(response.getString(39)));
						cbsRes.setAuthCode(response.getString(12).substring(response.getString(12).length() - 6));
						
						log.info("CBS Reversal Response Received for RRN::{} ",response.getString(37));
						
						cbsRespFuture.complete(cbsRes);
					}
					
					@Override
					public void expired(Object arg0) {
						log.info("CBS Reversal Reversal Request Expire for RRN :: {} ", request.getString(11));
						CbsResponse cbsRes = CbsResponse.create();
						cbsRes.setNpciRespCode(IMPSResponseCode.TIMEOUT.getCode());
						
						cbsRespFuture.complete(cbsRes);
						
					}
					
				}, request);

			}
		}catch (ISOException e) {
			
			CbsResponse cbsRes = CbsResponse.create();
			cbsRes.setNpciRespCode(IMPSResponseCode.TIMEOUT.getCode());
			cbsRespFuture.complete(cbsRes);
			
		} catch (NotFoundException e) {
			
			log.warn("CBS Mux not available for {}", e.getMessage());
			
			CbsResponse cbsRes = CbsResponse.create();
			cbsRes.setNpciRespCode(IMPSResponseCode.SYSTEM_MALFUNCTION.getCode());
			cbsRespFuture.complete(cbsRes);
		}
		
		return cbsRespFuture;
		
	}

}
