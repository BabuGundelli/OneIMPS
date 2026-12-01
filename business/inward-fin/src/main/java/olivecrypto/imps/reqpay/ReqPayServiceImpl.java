package olivecrypto.imps.reqpay;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.ParameterCheckService;
import olivecrypto.imps.common.CreateIMPSTranLogService;
import olivecrypto.imps.common.CreateTranLogAutoService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.inwardpayservice.ReqPayService;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.msg.TxnSubType;
import olivecrypto.imps.util.ReqTraceFields;

@Service
@Slf4j
public class ReqPayServiceImpl implements ReqPayService {
	
	@Value("${debit.reversal.enabled:false}")
	boolean drReversalEnable;
	
	CreateIMPSTranLogService impsTranLogService;
	FirPaymentService firPaymentService;
	P2APaymentService p2APaymentService;
	P2PPaymentService p2PPaymentService;
	PrepareAndSendRespPayService prepareAndSendRespPayService;
	UdirReversalService udirReversalService;
	CreateTranLogAutoService createTranLogAutoService;
	DuplicateTransactionCheck duplicateTransactionCheck;
	ParameterCheckService parameterCheckService;

	
	public ReqPayServiceImpl(@Nullable CreateIMPSTranLogService impsTranLogService,
			@Nullable FirPaymentService firPaymentService, @Nullable UdirReversalService udirReversalService,
			@Nullable P2APaymentService p2aPaymentService, CreateTranLogAutoService createTranLogAutoService,
			@Nullable P2PPaymentService p2pPaymentService, PrepareAndSendRespPayService prepareAndSendRespPayService,
			DuplicateTransactionCheck duplicateTransactionCheck, ParameterCheckService parameterCheckService) {
		this.impsTranLogService = impsTranLogService;
		this.firPaymentService = firPaymentService;
		this.p2APaymentService = p2aPaymentService;
		this.p2PPaymentService = p2pPaymentService;
		this.prepareAndSendRespPayService = prepareAndSendRespPayService;
		this.udirReversalService = udirReversalService;
		this.createTranLogAutoService = createTranLogAutoService;
		this.duplicateTransactionCheck = duplicateTransactionCheck;
		this.parameterCheckService = parameterCheckService;	
		}

	
	@Override
	public void processReqPay(ReqPayData data) {
		try {
			
			if(TxnSubType.DR_REVERSAL.value().equalsIgnoreCase(data.getTxn().getSubType())){
				if(drReversalEnable) {
					log.info("{} :: {} DR_Reversal enabled",data.impsReqTrace.txnId, data.impsReqTrace.apiName);
					data.impsReqTrace.apiName="UDIR-"+data.getTxn().getType()+"_"+data.getPayer().getDevice().getType();
					createTranLogAutoService.logUdirReqInTranLogAuto(data.txn, data.amountInPaisa, data.impsReqTrace);
					udirReversalService.processUdirReqPayReversal(data);
					return;
				}
				log.warn("{} :: {} DR_Reversal disabled",data.impsReqTrace.txnId, data.impsReqTrace.apiName);
				return;
			}
			duplicateTransactionCheck.checkDuplicateTxn(data);
			impsTranLogService.storeInTranLog(data);
			parameterCheckService.amountCheck(data.getAmountInPaisa(),data.impsReqTrace);
			if ("12".equalsIgnoreCase(data.getTxn().getInitiationMode())) { // FIR Transaction validation and process.
				data.impsReqTrace.apiName="P2A-"+data.getPayer().getDevice().getType()+"-FIR";
				firPaymentService.processFirTransaction(data);
				return;
			}
			if (AddressType.ACCOUNT.name().equalsIgnoreCase(data.getPayee().getAcAddrType())) {
				data.impsReqTrace.apiName="P2A-"+data.getPayer().getDevice().getType();
				parameterCheckService.ifscCheck(data.payee.acifsc);
				p2APaymentService.processP2APayment(data);
			} else if (AddressType.MOBILE.name().equalsIgnoreCase(data.getPayee().getAcAddrType())) {
				data.impsReqTrace.apiName="P2P-"+data.getPayer().getDevice().getType();
				parameterCheckService.mmidCheck(data.payee.mmid);
				p2PPaymentService.processP2PPayment(data);
			}

		} catch(IMPSException e) {
			log.warn("{}::{} Transaction failed with error code::{}",data.impsReqTrace.txnId, data.impsReqTrace.apiName, e.getCode());
			data.impsReqTrace.contextMap.put(ReqTraceFields.RC, e.getCode());
			data.impsReqTrace.contextMap.put("FAILUREMSG", e.getDescription());
			data.impsReqTrace.failureMsg=e.getDescription();
			prepareAndSendRespPayService.prepareRespPay(data);
		}
		catch (Exception e) {
			log.error("{}::{} Exception in ProcessReqPayServiceImpl details:{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e);
			data.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}

}
