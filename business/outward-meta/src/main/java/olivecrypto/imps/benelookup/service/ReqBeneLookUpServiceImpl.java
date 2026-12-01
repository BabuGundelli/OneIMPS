package olivecrypto.imps.benelookup.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import olivecrypto.imps.benelookupbuilder.ReqBeneDetailsBuilder;
import olivecrypto.imps.benenamelookup.BeneLookUpRequest;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.connector.ImpsConnector;
import olivecrypto.imps.dao.service.ImpsErrorCodeService;
import olivecrypto.imps.domain.ImpsErrorCode;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.ReqBeneDetails;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.LogReqServerIpAndport;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
public class ReqBeneLookUpServiceImpl extends PublishResponseService implements ReqBeneLookUpService {
  private Logger log = LoggerFactory.getLogger("ESB");
  
  ImpsConnector impsconnector;
  ImpsErrorCodeService errorCodeService;  
  private final ImpsProperties impsProperties;
  public LogReqServerIpAndport logReqServerIpAndport;
  
  public ReqBeneLookUpServiceImpl(ImpsProperties impsProperties, LogReqServerIpAndport logReqServerIpAndport,ImpsConnector impsconnector,ImpsErrorCodeService errorCodeService){
    this.impsProperties = impsProperties;
    this.logReqServerIpAndport = logReqServerIpAndport;
    this.impsconnector=impsconnector;
    this.errorCodeService=errorCodeService;
  }
      @Override
	  public void sendrequestToNPCI(BeneLookUpRequest req) {
		try {
			log.info("{} :: {} Preparing ReqBenedetails for NPCI ",req.impsReqTrace.txnId,req.impsReqTrace.apiName);
			req.impsReqTrace.addNewEntry("PREPARING REQUEST");
			
			ReqBeneDetails reqBene = ReqBeneDetailsBuilder.create().setHeadType(impsProperties.orgId(),impsProperties.bankCode())
					.setTxn(req.txnid, req.subprodtype, "N")
					.setRemitter(req.remittername,
							StringUtils.hasText(req.getPayermcc()) ? req.getPayermcc(): "0000", impsProperties.BeneAcquirerid(), impsProperties.bankCode())
					.setBeneFiciary(req.accountnumber, req.ifsc).build();	
			
			req.impsReqTrace.addNewEntry("REQUEST PREPARED");
	        log.info("{} :: {} sending ReqBeneDetails to NPCI",req.impsReqTrace.txnId,req.impsReqTrace.apiName);
			req.impsReqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_NPCI);
			logReqServerIpAndport.logChannelIpAndPort(req.ipAddress+":"+req.port,reqBene.getHead().getTs(), req.impsReqTrace);
			Ack ack = impsconnector.send(reqBene);
			log.info("{}::{} while receiving negetive 0{}",req.impsReqTrace.txnId,req.impsReqTrace.apiName, Log.toJson(ack));
			req.impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_ACK);
			if (ack == null || ack.getErr() != null) {
			    if (ack != null) {
					log.info("{}::{} while receiving negetive 1{}",req.impsReqTrace.txnId,req.impsReqTrace.apiName, Log.toJson(ack));
			        ImpsErrorCode error = errorCodeService.findByNpciRc(ack.getErr());
			        if (error != null) {
						log.info("{}::{} while receiving negetive 2{}",req.impsReqTrace.txnId,req.impsReqTrace.apiName, Log.toJson(ack));
			            throw new IMPSException(error.getChannelRc(), error.getDescription());
			        }
			    }
			    throw new IMPSException(ResultCode.ISSUER_INOPERATIVE, ReqTraceFields.TIMEOUT);
			}
			log.info("{}::{} while receiving negetive 3{}",req.impsReqTrace.txnId,req.impsReqTrace.apiName, Log.toJson(ack));
			req.impsReqTrace.log();
		}
		catch (IMPSException e) {
			log.error("{} :: {} Exception while receiving negetive or no ack from NPCI details : {}",req.impsReqTrace.txnId,req.impsReqTrace.apiName,e);
			publishBeneLookUpResponse(e.getCode(), e.getMessage(), "N",req);
	        req.impsReqTrace.failureMsg = e.getDescription();
	        req.impsReqTrace.responsecode = e.getCode();
			req.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
		catch (Exception e) {
			log.error("{} : : {}  Exception while sending ReqBeneDetails to NPCI details:{}",req.impsReqTrace.txnId,req.impsReqTrace.apiName, e);
			publishBeneLookUpResponse(ResultCode.ISSUER_INOPERATIVE,ReqTraceFields.TIMEOUT, "N",req);
			req.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}
}
