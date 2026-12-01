package olivecrypto.imps.service;

import java.net.InetAddress;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import jakarta.annotation.PostConstruct;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqValAddData;
import olivecrypto.imps.domain.NameEnqTranlog;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.ReqTraceFields;

@Service
public class CreateImpsDbService {
	Logger log = LoggerFactory.getLogger(this.getClass());
	String ipAddress;
	@Value("${server.port}")
	int port;

	@PostConstruct
	public void inti() {
		InetAddress ipAddr = null;
		try {
			ipAddr = InetAddress.getLocalHost();
			ipAddress = ipAddr.getHostAddress();
		} catch (Exception e) {
		}
	}

	public NameEnqTranlog create(ReqValAddData reqValAddData) {
		try {
			reqValAddData.impsReqTrace.addNewEntry("ASSIGNING THE REQ DATA TO NAMEENQTRANLOG");
			NameEnqTranlog nameEnqTranlog = new NameEnqTranlog();
			nameEnqTranlog.setStan(reqValAddData.getTxn().getRefId());
			nameEnqTranlog.setRrn(reqValAddData.getTxn().getCustRef());
			nameEnqTranlog.setTxnDate(DateUtil.getDate(reqValAddData.getTxn().getTs()));
			nameEnqTranlog.setRemitterMcc(reqValAddData.getPayer().getCode());
			nameEnqTranlog.setBeneMcc(reqValAddData.getPayee().getCode());
			nameEnqTranlog.setTxnid(reqValAddData.getTxn().getId());
			String remitterAcNo = "";
			if (reqValAddData.getPayer() != null && reqValAddData.getPayer().getIdentityId() != null)
			{
				if (reqValAddData.getPayer().getIdentityId().contains("|")) {
					remitterAcNo = reqValAddData.getPayer().getIdentityId().substring(0, reqValAddData.getPayer().getIdentityId().indexOf("|"));
				} else {
					remitterAcNo = reqValAddData.getPayer().getIdentityId();
				}
				nameEnqTranlog.setRemmiterifsc(reqValAddData.getPayer().getIdentityId().substring(reqValAddData.getPayer().getIdentityId().indexOf("|")+1));
				if(reqValAddData.getPayer().getAcifsc()==null) {
					reqValAddData.getPayer().setAcifsc(nameEnqTranlog.getRemmiterifsc());
					log.info("{}::{} remitterIfsc is  {}",reqValAddData.impsReqTrace.apiName, reqValAddData.impsReqTrace.txnId, nameEnqTranlog.getRemmiterifsc());
				}
			}
			nameEnqTranlog.setRemittorAccountNumber(remitterAcNo);
			nameEnqTranlog.setRemittorName(reqValAddData.getPayer().getIdentityVerifiedName());
			nameEnqTranlog.setSourceIp(ipAddress + ":" + port);
			nameEnqTranlog.setSource(reqValAddData.getHead().getOrgId());
			nameEnqTranlog.setTid(StringUtils.hasText(reqValAddData.getPayer().getDevice().cardAccTrId) ? reqValAddData.getPayer().getDevice().cardAccTrId : null);
			nameEnqTranlog.setMid(StringUtils.hasText(reqValAddData.getPayer().getDevice().cardAccIdCode) ? reqValAddData.getPayer().getDevice().cardAccIdCode : null);
			nameEnqTranlog.setTranChannel(StringUtils.hasText(reqValAddData.getPayer().getDevice().type) ? reqValAddData.getPayer().getDevice().type : null);
			nameEnqTranlog.setRemitteracctype(reqValAddData.getPayer().acAddrType);
			nameEnqTranlog.setBeneName(reqValAddData.getPayee().name);
			if(reqValAddData.getPayee().mmid != null) {
			nameEnqTranlog.setBeneMobileNumber(reqValAddData.getPayee().mobileNum);
			nameEnqTranlog.setBeneMMID(reqValAddData.getPayee().mmid);
			nameEnqTranlog.setBeneficiaryacctype(reqValAddData.getPayee().getActype());
			nameEnqTranlog.setTranType("31");
			nameEnqTranlog.setTranInfo("P2PI");
			nameEnqTranlog.setRemittorMobileNumber(reqValAddData.getPayer().mobnum);
			nameEnqTranlog.setRemittorMMID(reqValAddData.getPayer().mmid);
			}
			else {
				nameEnqTranlog.setBeneAccountNumber(reqValAddData.getPayee().acnum);
				nameEnqTranlog.setBeneIFSC(reqValAddData.getPayee().acifsc);
				nameEnqTranlog.setBeneficiaryacctype(reqValAddData.getPayee().getActype());
				nameEnqTranlog.setTranType("30");
				nameEnqTranlog.setTranInfo("P2AI");
			}
			reqValAddData.impsReqTrace.contextMap.put(ReqTraceFields.NAMEENQTRANLOG, nameEnqTranlog);
			return nameEnqTranlog;
		} catch (Exception e) {
			log.error("{} :: {} Exception occured while storing inward ReqValAdd data in Name Enq TranLog:{}", reqValAddData.impsReqTrace.txnId, reqValAddData.impsReqTrace.apiName,e);
			reqValAddData.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
		return null;
	}
}
