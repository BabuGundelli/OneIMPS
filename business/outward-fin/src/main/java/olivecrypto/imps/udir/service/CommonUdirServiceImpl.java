package olivecrypto.imps.udir.service;

import java.util.Date;
import java.util.List;

import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.dao.service.UdirComplaintTranlogService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.domain.UdirComplaintTranlog;
import olivecrypto.imps.udir.RefType;
import olivecrypto.imps.udir.ReqComplaint;
import olivecrypto.imps.udir.RespChkTxn;
import olivecrypto.imps.udir.RespComplaint;
import olivecrypto.imps.util.OutwardUtil;
import olivecrypto.imps.util.UdirUtil;

@Service
@Slf4j
public class CommonUdirServiceImpl implements CommonUdirService{

	UdirComplaintTranlogService udirComplaintTranlogService;
	TranLogService tranLogService;
    OutwardUtil outwardUtil;
	
	public CommonUdirServiceImpl(@Nullable UdirComplaintTranlogService udirComplaintTranlogService,TranLogService tranLogService, OutwardUtil outwardUtil) {
		this.udirComplaintTranlogService = udirComplaintTranlogService;
		this.tranLogService = tranLogService;
		this.outwardUtil=outwardUtil;
	}
	
	public void storeComplaint(ReqComplaint req, String orgtxnid,IMPSReqTrace trace) {

		try {
			UdirComplaintTranlog udirTranLog = udirComplaintTranlogService.findByTxnid(req.getTxn().getId());
			if (udirTranLog != null) {
				log.warn("{}::{} Record already exists for txnId: {}", trace.apiName, trace.txnId);
				return;
			}
			udirTranLog = new UdirComplaintTranlog();
			udirTranLog.setReqadjcode(req.getComplaint().getReqAdjCode());
			udirTranLog.setReqadjdescription(req.getTxn().getNote());
			udirTranLog.setReqadjflag(req.getComplaint().getReqAdjFlag());
			udirTranLog.setCreateDate(new Date());
			udirTranLog.setOrgamount(req.getTxn().getOrgTxnAmt());
			udirTranLog.setOrgrrn(req.getTxn().getOrgRrn());
			udirTranLog.setOrgmsgid(req.getHead().getMsgId());
			udirTranLog.setOrgtxnid(orgtxnid);
			if (req.getTxn().getType() != null) {
				udirTranLog.setType(req.getTxn().getType());
			}
			if (req.getTxn().getSubType() != null) {
				udirTranLog.setSubtype(req.getTxn().getSubType());
			}
			udirTranLog.setTxnid(req.getTxn().getId());
			udirTranLog.setReqadjamount(req.getComplaint().getReqAdjAmount());
			udirTranLog.setCurrcycle("INR");
			udirTranLog.setServerip(outwardUtil.getServerIpPort());
			udirComplaintTranlogService.save(udirTranLog);
			trace.addNewEntry("STORING_IN_UDIRCOMPLAINT_TRANLOG");
		} catch (Exception e) {
			log.error("Exception in Storing tbl_udir_complaint table is :{} for txnid:{}", e, req.getTxn().getId());
		}
	}

	public void updateComplaint(RespComplaint resp) {
		UdirComplaintTranlog udirTranLog = udirComplaintTranlogService.findByTxnid(resp.getTxn().getId());
		if (udirTranLog != null && resp != null) {
			if (resp.getResp().getRef().isEmpty()) {
				log.info("{}: Ref object is null response ,not updating in complaint tranlog",resp.getTxn().getId());
				return;
			} else if (resp.getResp().getRefDisp() != null && !resp.getResp().getRefDisp().isEmpty()) {
				udirTranLog.setRespadjflag(resp.getResp().getRefDisp().getFirst().getAdjFlag());
				udirTranLog.setRespadjcode(resp.getResp().getRefDisp().getFirst().getAdjCode());
				udirTranLog.setRespadjamount(resp.getResp().getRefDisp().getFirst().getAdjAmt());
			} else if (resp.getResp().getRef().get(1) != null) {
				udirTranLog.setRespadjcode(resp.getResp().getRef().get(1).getAdjCode());
				udirTranLog.setRespadjflag(resp.getResp().getRef().get(1).getAdjFlag());
				udirTranLog.setApprovalnum(resp.getResp().getRef().getFirst().getApprovalNum());
				udirTranLog.setRespadjamount(resp.getResp().getRef().getFirst().getSettAmount());
			} else {
				log.info("Not Storing RefAdjCode and RefAdjFlag as not received RespDisp Tag and Ref Adj Tag for Txnid:{}",	resp.getTxn().getId());
				return;
			}
			udirTranLog.setServerip(outwardUtil.getServerIpPort());
			udirTranLog.setCrn(resp.getResp().getCrn() != null ? resp.getResp().getCrn() : "");
			udirComplaintTranlogService.save(udirTranLog);
		} else {
			log.warn("{}:Record not found in tbl_udir_complaint table to update", resp.getTxn().getId());
			return;
		}
	}
	
	public void updateChkStatusDetails(RespChkTxn respChkTxn,TranLog tranlog) {
		try {
			olivecrypto.imps.udir.Ref ref = UdirUtil.getcheckRef(respChkTxn.getResp(), RefType.ADJ);
			if (tranlog != null) {
				RespChkTxn.Resp.RefDisp refDisp = null;
				List<RespChkTxn.Resp.RefDisp> refDispList = respChkTxn.getResp().getRefDisp();
				if (refDispList != null && !refDispList.isEmpty()) {
					refDisp = refDispList.get(0);
				}
				if (refDisp != null) {
					tranlog.setAdjcode(refDisp.getAdjCode());
					tranlog.setAdjflag(refDisp.getAdjFlag());
					tranlog.setAdjamount(refDisp.getAdjAmt());
					String adjRemarks = (refDisp != null && refDisp.getAdjRemarks() != null
							&& !refDisp.getAdjRemarks().isEmpty()) ? refDisp.getAdjRemarks() : "";
					tranlog.setAdjremarks(adjRemarks);
				} else if (ref != null) {
					tranlog.setAdjcode(ref.getAdjCode());
					tranlog.setAdjflag(ref.getAdjFlag());
					tranlog.setAdjamount(ref.getAdjAmt().toPlainString());
					String adjRemarks = (ref != null && ref.getAdjRemarks() != null && !ref.getAdjRemarks().isEmpty())
							? ref.getAdjRemarks()
							: "";
					tranlog.setAdjremarks(adjRemarks);
				}
				tranLogService.save(tranlog);
			log.info("{}: Updated TranLog with RespChkStatus", respChkTxn.getTxn().getId());	
		}
		}catch(Exception e) {
			log.error("{}: Exception while updating RespChkTxn in Tranlog error:{}", respChkTxn.getTxn().getId(), e);
		}

	}
	

	public void updateRespCompStatusDetails(RespComplaint resp, TranLog tranlog) {
		try {
		RespComplaint.Resp.Ref refAdj = UdirUtil.getRef(resp.getResp(), RefType.ADJ);
		RespComplaint.Resp.Ref refAdjTxn = UdirUtil.getRef(resp.getResp(), RefType.TXN);
		if (tranlog != null) {
			if (resp.getResp().getRefDisp() != null && !resp.getResp().getRefDisp().isEmpty()) {
				tranlog.setAdjcode(resp.getResp().getRefDisp().get(0).getAdjCode());
				tranlog.setAdjflag(resp.getResp().getRefDisp().get(0).getAdjFlag());
				tranlog.setAdjamount(resp.getResp().getRefDisp().get(0).getAdjAmt());
			} else if (refAdj != null) {
				tranlog.setAdjcode(refAdj.getAdjCode());
				tranlog.setAdjflag(refAdj.getAdjFlag());
				if (org.springframework.util.StringUtils.hasText(refAdj.getAdjAmt())) {
					tranlog.setAdjamount(refAdj.getAdjAmt());
				} else if (refAdjTxn != null
						&& org.springframework.util.StringUtils.hasText(refAdjTxn.getOrgTxnAmt())) {
					tranlog.setAdjamount(refAdjTxn.getOrgTxnAmt());
				}
			}
			String adjRemarks = refAdj.getAdjRemarks() != null ? refAdj.getAdjRemarks() : "";
			tranlog.setAdjremarks(adjRemarks);
			// Update complaintRaised flag to 'Y' if the current value is 'N'
			if ("N".equalsIgnoreCase(tranlog.getComplaintRaised())) {
			    tranlog.setComplaintRaised("Y");
			}
			tranLogService.save(tranlog);
		}else {
			log.info("{}:: Tranlog is null while updating RespComplaint ",resp.getTxn().getId());
		}
		}catch(Exception e) {
			log.error("{}: Exception while updating RespComplaint in Tranlog error:{}", resp.getTxn().getId(), e);
		}
	}

}
