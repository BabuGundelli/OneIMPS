package olivecrypto.imps.service;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.TranLogAutoService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.domain.TranLogAuto;
import olivecrypto.imps.udir.RaiseComplaint;
import olivecrypto.imps.udir.ReqChkTxnStatus;
import olivecrypto.imps.udir.RespChkTxn;
import olivecrypto.imps.udir.RespComplaint;
import olivecrypto.imps.util.DateUtil;

@Service
@Slf4j
public class CreateTranLogAutoService {

	TranLogAutoService tranLogAutoService;

	public CreateTranLogAutoService(TranLogAutoService tranLogAutoService) {
		this.tranLogAutoService = tranLogAutoService;
	}

	public TranLogAuto logUdirRaiseComplaintInTranLogAuto(RaiseComplaint req) {
		TranLogAuto tranLogAuto = new TranLogAuto();
		try {
			tranLogAuto.setCreateDate(new Date());
			tranLogAuto.setInitiatedBy(req.remittor_name);
			tranLogAuto.setNote(req.remarks);
			tranLogAuto.setInitMode(req.initiationMode);
			tranLogAuto.setOrgAmount(req.amount);
			tranLogAuto.setOrgRrn(req.rrn);
			tranLogAuto.setOrgTxnDate(req.txndate);
			tranLogAuto.setOrgTxnid(req.orgTxnId);
			tranLogAuto.setServerIp(req.ipAddress + ":" + req.port);
			tranLogAuto.setSubType(req.subType);
			tranLogAuto.setTs(DateUtil.getDate(new Date()).toString());
			tranLogAuto.setTxnid(req.txnid);
			tranLogAuto.setType(req.type);
			tranLogAuto.setAdjCode(req.reqadjcode);
			tranLogAuto.setAdjFlag(req.reqadjflag);
			tranLogAuto.setAdjDesc(req.remarks);
			req.reqTrace.addNewEntry("STORING_IN_TRANLOGAUTO");
		} catch (Exception e) {
			log.error("{} :: {} Exception while Storing UDIR RaiseComplaint auto tranlog error:{}",	req.reqTrace.apiName, req.reqTrace.txnId, e);
		}
		return tranLogAutoService.save(tranLogAuto);
	}

	public void updateUdirReqInTranLogAuto(RespComplaint resp, IMPSReqTrace trace) {
		try {
			TranLogAuto tranLogAuto = tranLogAutoService.findByOrgRrnAndTxnid(resp.getTxn().getOrgRrn(),resp.getTxn().getId());
			if (tranLogAuto == null) {
				log.info("{}::{} TranLogAuto Not found for updating the RespComplaint",resp.getTxn().getId(),trace.apiName);
				trace.addNewEntry("TRANLOG_AUTO_NOT_FOUND");
				trace.log();
				return;
			}
			List<RespComplaint.Resp.RefDisp> refDispList = resp.getResp().getRefDisp();
			if (refDispList != null && !refDispList.isEmpty()) {
				RespComplaint.Resp.RefDisp refdisp = refDispList.get(0);
			    tranLogAuto.setAdjCode(refdisp.getAdjCode());
			    tranLogAuto.setAdjFlag(refdisp.getAdjFlag());
			    tranLogAutoService.save(tranLogAuto);
			}
			trace.addNewEntry("UPDATING_TRANLOGAUTO");
		} catch (Exception e) {
			log.error("{} :: {} Exception while updating respComplaint in auto tranlog error:{}",trace.apiName, trace.txnId, e);

		}
	}

	public TranLogAuto logUdirReqChkTxnInTranLogAuto(ReqChkTxnStatus req,TranLog tranlog) {
		TranLogAuto tranLogAuto = new TranLogAuto();
		try {
			tranLogAuto.setCreateDate(new Date());
			tranLogAuto.setInitiatedBy(req.remittor_name);
			tranLogAuto.setNote(req.remarks);
			tranLogAuto.setOrgAmount(req.amount);
			tranLogAuto.setOrgRrn(req.rrn);
			tranLogAuto.setOrgTxnDate(req.txndate);
			tranLogAuto.setServerIp(req.ipAddress + ":" + req.port);
			tranLogAuto.setSubType(req.subtype);
			tranLogAuto.setTxnid(req.txnid);
			tranLogAuto.setType(req.type);
			tranLogAuto.setTs(DateUtil.getDate(new Date()).toString());
			tranLogAuto.setOrgTxnid(tranlog.getTxnid());
			req.reqTrace.addNewEntry("STORING_IN_TRANLOGAUTO");
		} catch (Exception e) {
			log.error("{} :: {} Error in UDIR RaiseComplaint storing in auto tranlog error:{}",	req.reqTrace.apiName, req.reqTrace.txnId, e);
		}
		return tranLogAutoService.save(tranLogAuto);
	}

	public void updateUdirRespCHkTxnInTranLogAuto(RespChkTxn resp, IMPSReqTrace trace) {
		try {
			TranLogAuto tranLogAuto = tranLogAutoService.findByOrgRrnAndTxnid(resp.getTxn().getOrgRrn(),resp.getTxn().getId());
			if (tranLogAuto == null) {
				log.info("{}::{} TranLogAuto Not found for updating the RespComplaint",resp.getTxn().getId(),trace.apiName);
				trace.addNewEntry("TRANLOG_AUTO_NOT_FOUND");
				trace.log();
				return;
			}
			List<RespChkTxn.Resp.RefDisp> refDispList = resp.getResp().getRefDisp();
			if (refDispList != null && !refDispList.isEmpty()) {
			    RespChkTxn.Resp.RefDisp refdisp = refDispList.get(0);
			    tranLogAuto.setAdjCode(refdisp.getAdjCode());
			    tranLogAuto.setAdjFlag(refdisp.getAdjFlag());
			    tranLogAutoService.save(tranLogAuto);
			}
			trace.addNewEntry("UPDATING_TRANLOGAUTO");
		} catch (Exception e) {
			log.error("{} :: {} Exception while updating respComplaint in auto tranlog error:{}",trace.apiName, trace.txnId, e);

		}
	}

}
