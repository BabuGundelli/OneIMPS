package olivecrypto.imps.common;

import java.util.Date;

import org.joda.time.DateTime;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.ReqTraceFields;

@Service
@Slf4j
public class CreateIMPSTranLogService {

	TranLogService tranLogService;
	PrepareAndSendRespPayService prepareAndSendRespPayService;
	InwardUtil inwardUtil;
	
	public CreateIMPSTranLogService(TranLogService tranLogService,
			PrepareAndSendRespPayService prepareAndSendRespPayService, InwardUtil inwardUtil) {
		this.tranLogService = tranLogService;
		this.prepareAndSendRespPayService = prepareAndSendRespPayService;
		this.inwardUtil = inwardUtil;
	}

 
	public void storeInTranLog(ReqPayData data) throws IMPSException {
		try {
			TranLog tranlog = new TranLog();
			storeHeadDetails(data, tranlog);
			storeTxndetails(data.txn, tranlog, data.impsReqTrace);
			storePayerDetails(data, tranlog);
			storePayeeDetails(data, tranlog);
			tranlog.setSourceIp(inwardUtil.getServerIpPort());
			tranlog.setStatus(ReqTraceFields.PENDING);
			DateTime dt=new DateTime();
			DateTime to= dt.toDateMidnight().plusDays(1).toDateTime();
		    DateTime from=to.minusMinutes(30);
			if(dt.isAfter(from) && dt.isBefore(to)){
		    	tranlog.setSettlementdate(dt.plusDays(1).toDate());
		    }else{
		    	tranlog.setSettlementdate(new Date());
		    }
			tranlog = tranLogService.save(tranlog);
			data.impsReqTrace.addNewEntry("CREATED_TRANLOG");
			data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranlog);
		} catch (Exception e) {
			log.error("{} :: {} Exception occured while storing inward ReqPay data in TranLog:{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e);
		}
	}

	private TranLog storeHeadDetails(ReqPayData data, TranLog tranlog) {
		try {
			tranlog.setMsgId(data.getHead().getMsgId() != null ? data.getHead().getMsgId() : null);
			tranlog.setSource(data.head.orgId != null ? data.head.orgId : null);
		} catch (Exception e) {
			log.error("{} :: {} Exception occured while storing inward ReqPay Head data in TranLog{}", data.impsReqTrace.txnId,data.impsReqTrace.apiName, e);
		}
		return tranlog;
	}

	private TranLog storePayeeDetails(ReqPayData data, TranLog tranlog) {
		try {
			if (data.getPayee().mmid != null) {
				tranlog.setTrantype("45");
				tranlog.setTraninfo("P2PI");
			} else {
				tranlog.setTrantype("48");
				tranlog.setTraninfo("P2AI");
			}
			tranlog.setBeneaccountnumber(data.getPayee().acnum != null ? data.getPayee().acnum : null);
			tranlog.setCreditaccountnumber(data.getPayee().acnum != null ? data.getPayee().acnum : null);
			tranlog.setBeneifsc(data.getPayee().acifsc != null ? data.getPayee().acifsc : null);
			tranlog.setBeneficiaryacctype(data.getPayee().getActype() != null ? data.getPayee().getActype() : null);
			tranlog.setBeneMobileNumber(data.getPayee().mobileNum != null ? data.getPayee().mobileNum : null);
			tranlog.setBenemmid(data.getPayee().mmid != null ? data.getPayee().mmid : null);
			if(data.getPayee().amountValue != null) {
				String amountinPaisa = InwardUtil.toPaisa(data.getPayee().amountValue);
				tranlog.setAmount(Integer.parseInt(amountinPaisa));
			}
		}catch (Exception e) {
			log.error("{} :: {} Exception occured while storing inward ReqPay payee data in TranLog{}", data.impsReqTrace.txnId,data.impsReqTrace.apiName, e);
		}
		return tranlog;
	}

	private TranLog storePayerDetails(ReqPayData data, TranLog tranlog) {
		try {
			String remitterAcNo = "";
			String remitterIfsc = "";
			if (data.getPayer() != null && data.getPayer().getIdentityId() != null) {
				if (data.getPayer().getIdentityId().contains("|")) {
					remitterAcNo=data.payer.identityId.substring(0,data.getPayer().getIdentityId().indexOf("|"));
					remitterIfsc=data.payer.identityId.substring(data.getPayer().getIdentityId().indexOf("|")+1);
				}
				 else {
					remitterAcNo = data.getPayer().getIdentityId();
				}
			}
			if(remitterIfsc != null) 
			 tranlog.setRemmiterifsc(remitterIfsc); // for axis
      		 tranlog.setRemittorIFSC(remitterIfsc); // For Ubi

			tranlog.setRemittoraccountnumber(remitterAcNo != null ? remitterAcNo : null);
			tranlog.setRemittorname(data.payer.name != null ? InwardUtil.removeSpecialChar(data.payer.name) : null);

			tranlog.setRemittormmid(data.payer.getMmid() != null ? data.payer.getMmid() : null);
			String remittorMob=data.payer.mobnum!=null ? data.payer.mobnum : data.getPayer().getDevice().getMobile() ;

			tranlog.setRemittorMobileNumber(remittorMob);
			tranlog.setAcquirerId(data.getPayer().getAddr() != null ? olivecrypto.imps.util.StringUtils.firstN(6, data.getPayer().getAddr()) : null);
			tranlog.setRemitteracctype(data.getPayer().getActype() != null ? data.getPayer().getActype() : null);
			tranlog.setTid(StringUtils.hasText(data.getPayer().getDevice().getCardAccTrId())
					? data.getPayer().getDevice().getCardAccTrId()
					: null);
			tranlog.setMid(StringUtils.hasText(data.getPayer().getDevice().cardAccIdCode)
					? data.getPayer().getDevice().cardAccIdCode
					: null);
			tranlog.setTranChannel(
					StringUtils.hasText(data.getPayer().getDevice().type) ? data.getPayer().getDevice().type : null);
			if(data.getPayer().getCode() != null) tranlog.setMcc(data.getPayer().getCode());
		} catch (Exception e) {
			log.error("{} :: {} Exception occured while storing inward ReqPay payer data in TranLog{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e);
		}
		return tranlog;
	}

	private TranLog storeTxndetails(Txn txn, TranLog tranlog, IMPSReqTrace impsReqTrace) {
		try {
			tranlog.setStan(txn.getRefId() != null ? txn.getRefId() : null);
			tranlog.setRrn(txn.getCustRef() != null ? txn.getCustRef() : null);
			tranlog.setTxnid(txn.getId() != null ? txn.getId() : null);
			tranlog.setSubType(txn.subType != null ? txn.subType : null);
			tranlog.setInitiationMode(txn.initiationMode != null ? txn.initiationMode : null);
			tranlog.setRefCategory(txn.refCategory != null ? txn.refCategory : null);
			tranlog.setPurpose(txn.purpose != null ? txn.purpose : null);
			tranlog.setTxndate(DateUtil.getDate(txn.getTs()) != null ? DateUtil.getDate(txn.getTs()) : new Date());
			tranlog.setOriginalTS(txn.getOrgTxnDate() != null ? txn.getOrgTxnDate() : txn.ts);
			tranlog.setRemarks(txn.getNote() != null ? InwardUtil.removeSpecialChar(txn.getNote()) : null);
			
		}catch (Exception e) {
			log.error("{} :: {} Exception occured while storing inward ReqPay txn data in TranLog{}", impsReqTrace.txnId, impsReqTrace.apiName, e);
		}
		return tranlog;
	}
	
	public TranLog createNewTranLog(ReqChkTxnData req) {
		TranLog tranlog = new TranLog();
		try {
			// HEAD DETAILS
			if (req.getHead() != null) {
				tranlog.setMsgId(req.getHead().getMsgId());
				tranlog.setSource(req.getHead().getOrgId());
			}
			// TXN DETAILS 
			if (req.getTxn() != null) {
				tranlog.setTxnid(req.getTxn().getOrgTxnId());
				tranlog.setOriginalTS(req.getTxn().getTs());
				tranlog.setRrn(req.getTxn().getOrgRrn());
				tranlog.setStan(req.getTxn().getRefId());
				tranlog.setTxndate(DateUtil.getDate(req.getTxn().getTs()) != null ? DateUtil.getDate(req.getTxn().getTs()): new Date());
				tranlog.setSubType(req.getTxn().getSubType());
				tranlog.setInitiationMode(req.getTxn().getInitiationMode());
				tranlog.setRefCategory(req.getTxn().getRefCategory());
				tranlog.setPurpose(req.getTxn().getPurpose());
			}
			// PAYER DETAILS
			if (req.getPayer() != null) {
				tranlog.setRemittorname(req.getPayer().getName());
				tranlog.setRemittorMobileNumber(req.getPayer().getMobnum());
				tranlog.setRemittormmid(req.getPayer().getMmid());
				tranlog.setRemitteracctype(req.getPayer().getActype());
				tranlog.setMcc(req.getPayer().getCode());
				if (req.getPayer().getAddr() != null) {
					tranlog.setAcquirerId(olivecrypto.imps.util.StringUtils.firstN(6, req.getPayer().getAddr()));
				}
				// Device details
				if (req.getPayer().getDevice() != null) {
					tranlog.setTid(req.getPayer().getDevice().getCardAccTrId());
					tranlog.setMid(req.getPayer().getDevice().getCardAccIdCode());
					tranlog.setTranChannel(req.getPayer().getDevice().getType());
				}
			}
			// PAYEE DETAILS (P2P / P2A handling)
			if (req.getPayee() != null) {
				if (req.getPayee().getMmid() != null) {
					// P2P
					tranlog.setTrantype("45");
					tranlog.setTraninfo("P2PI");
					tranlog.setBenemmid(req.getPayee().getMmid());
					tranlog.setBeneMobileNumber(req.getPayee().getMobileNum());
				} else {
					// P2A
					tranlog.setTrantype("48");
					tranlog.setTraninfo("P2AI");
					tranlog.setBeneaccountnumber(req.getPayee().getAcnum());
					tranlog.setCreditaccountnumber(req.getPayee().getAcnum());
					tranlog.setBeneifsc(req.getPayee().getAcifsc());
					tranlog.setBeneficiaryacctype(req.getPayee().getActype());
				}
			}
			// ===== AMOUNT =====
			if(req.getPayee().amountValue != null) {
				String amountinPaisa = InwardUtil.toPaisa(req.getPayee().amountValue);
				tranlog.setAmount(Integer.parseInt(amountinPaisa));
			}

			// ===== SYSTEM DETAILS =====
			tranlog.setSourceIp(inwardUtil.getServerIpPort());
			tranlog.setStatus(ReqTraceFields.PENDING);
		} catch (Exception e) {
			log.error("Exception while creating TranLog for ReqChkTxnData: {}", e.getMessage(), e);
		}
		return tranlog;
	}
 
}
