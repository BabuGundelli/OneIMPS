package olivecrypto.imps.meta.benelookup;
 
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import olivecrypto.imps.benelookupbuilder.RespBeneDetailsBuilder;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.connector.ImpsConnector;
import olivecrypto.imps.data.ReqBeneDetailsData;
import olivecrypto.imps.msg.RespBeneDetails;
import olivecrypto.imps.util.ResultCode;
 
@Service
public class RespBeneDetailsServiceImpl implements RespBeneDetailsService {
	private Logger log = LoggerFactory.getLogger("ESB");
 
	ImpsConnector impsConnector;
 
	private final ImpsProperties impsProperties;
 
	public RespBeneDetailsServiceImpl(ImpsProperties impsProperties, ImpsConnector impsConnector) {
		this.impsProperties = impsProperties;
		this.impsConnector = impsConnector;
	}
	
	@Override
	public void sendResponse(ReqBeneDetailsData reqBeneDetailsData, String benename, String rc) {
		try {
			log.info("{} :: {} Preparing RespBeneDetails with response:{}",reqBeneDetailsData.getTxn().getId(), reqBeneDetailsData.impsReqTrace.apiName, rc);
			reqBeneDetailsData.impsReqTrace.addNewEntry("PREPARING RESPBENEDETAILS");
			RespBeneDetails resp = RespBeneDetailsBuilder.create()
					.setHeadType(impsProperties.orgId(), impsProperties.bankCode())
					.setTxn(reqBeneDetailsData.getTxn().getId(), reqBeneDetailsData.getTxn().getSubType(),
							ResultCode.INVALID_TRANSACTION.equalsIgnoreCase(reqBeneDetailsData.getTxn().getInitiationMode()) ? "Y" : "N")
					.setResponse(benename, rc).build();
			reqBeneDetailsData.impsReqTrace.addNewEntry("SENDING RESPONSE TO NPCI");
			log.info("{} :: {} Sending RespBeneDetails  to NPCI: {}", reqBeneDetailsData.impsReqTrace.txnId, reqBeneDetailsData.impsReqTrace.apiName, resp);
		    impsConnector.send(resp);
			reqBeneDetailsData.impsReqTrace.addNewEntry("RECEIVED ACK FROM NPCI");
			reqBeneDetailsData.impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_ACK);
			reqBeneDetailsData.impsReqTrace.log();
		}
		catch (Exception e) {
			log.error("{} :: {} Exception while sending response to NPCI: {}", reqBeneDetailsData.getTxn().getId(),reqBeneDetailsData.impsReqTrace.apiName, e.getMessage());
			reqBeneDetailsData.impsReqTrace.log();

		}
 
	}
}