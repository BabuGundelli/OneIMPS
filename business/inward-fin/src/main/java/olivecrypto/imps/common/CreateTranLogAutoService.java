package olivecrypto.imps.common;

import java.util.Date;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.dao.service.TranLogAutoService;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.domain.TranLogAuto;
import olivecrypto.imps.udir.UdirVo;

@Service
@Slf4j
public class CreateTranLogAutoService {
	
	InwardUtil inwardUtil;
	TranLogAutoService tranLogAutoService;

	public CreateTranLogAutoService(InwardUtil inwardUtil, TranLogAutoService tranLogAutoService) {
		this.inwardUtil = inwardUtil;
		this.tranLogAutoService = tranLogAutoService;
	}

	public TranLogAuto logUdirReqInTranLogAuto(Txn txn, String amount, IMPSReqTrace trace) {
		TranLogAuto tranLogAuto = new TranLogAuto();
		try {
			tranLogAuto.setCreateDate(new Date());
			tranLogAuto.setInitiatedBy(txn.initiatedBy);
			tranLogAuto.setNote(txn.note);
			tranLogAuto.setInitMode(txn.initiationMode);
			tranLogAuto.setOrgAmount(amount);
			tranLogAuto.setOrgRrn(txn.custRef);
			tranLogAuto.setOrgTxnDate(txn.orgTxnDate);
			tranLogAuto.setOrgTxnid(txn.orgTxnId);
			tranLogAuto.setServerIp(inwardUtil.getServerIpPort());
			tranLogAuto.setSubType(txn.subType);
			tranLogAuto.setTs(txn.ts);
			tranLogAuto.setTxnid(txn.id);
			tranLogAuto.setType(txn.type);
		} catch (Exception e) {
			log.error("{} :: {} Error in UDIR storing in auto tranlog Exception::{}", trace.apiName, trace.txnId, e);
		}
		tranLogAuto = tranLogAutoService.save(tranLogAuto);
		trace.contextMap.put("TRANLOG_AUTO",tranLogAuto);
		return tranLogAuto;
	}

	public void updateUdirReqInTranLogAuto(UdirVo vo, IMPSReqTrace trace) {
		try {
			TranLogAuto logAuto = (TranLogAuto) trace.contextMap.get("TRANLOG_AUTO");
			logAuto.setAdjCode(vo.adjCode);
			logAuto.setAdjFlag(vo.adjFlag);
			logAuto.setAdjDesc(vo.adjRemarks != null ? vo.adjRemarks : "");
			tranLogAutoService.save(logAuto);
		} catch (Exception e) {
			log.error("{} :: {} Error in UDIR updating in auto tranlog, txnid:{},Exception::{}", trace.apiName, trace.txnId, e);
		}
	}
	
}
