package olivecrypto.imps.service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.dao.service.APITraceLogService;
import olivecrypto.imps.domain.APITraceLog;
import olivecrypto.imps.p2A.P2ACheckStatus;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2Fir.P2FirResponse;
import olivecrypto.imps.p2P.P2PCheckStatus;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.udir.RaiseComplaint;
import olivecrypto.imps.udir.ReqChkTxnStatus;
import olivecrypto.imps.udir.UdirResponse;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.ReqTraceFields;

/*
 * this class is used to send the callbacks to channel service
 */
@Service
@Slf4j
public class ChannelConnector {

	ImpsProperties impsProperties;
	private WebClient webClientFin;
	APITraceLogService apiTraceLogService;
	@Value("${channel.protocal:http://}")
	String channelprotocal;
	
	ChannelConnector(@Nullable ImpsProperties impsProperties,@Nullable WebClient webClientFin,@Nullable APITraceLogService apiTraceLogService){
		this.impsProperties = impsProperties;
		this.webClientFin = webClientFin;
		this.apiTraceLogService = apiTraceLogService;
	}
		
	@PostConstruct
	public void init() {
		final int size = impsProperties.webclientCodecMaxInMemorySize() * 1024 * 1024;
		final ExchangeStrategies strategies = ExchangeStrategies.builder()
				.codecs(codecs -> codecs.defaultCodecs().maxInMemorySize(size)).build();
		webClientFin = WebClient.builder().baseUrl(impsProperties.channelAddr()).exchangeStrategies(strategies)
				.build();
	}
	
	public String sendP2AReqPayResponse(P2AOutwardRequest req, P2AResponse p2aResponse) {
		String ts = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
		String channelIpPort = getHostAndUpdateApiTraceLog(p2aResponse.result, p2aResponse.txnId, p2aResponse.rc, req.reqTrace.apiName, getFormattedDate(ts));
		String uri = channelprotocal + channelIpPort + "/fin/P2ARespPay/txnId:" + p2aResponse.txnId;
		return postRequest(uri, p2aResponse);
	}
	
	  public String sendP2PReqPayResponse(P2POutwardRequest req, P2PResponse p2pResponse) {
	    	String ts = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
			String channelIpPort = getHostAndUpdateApiTraceLog(p2pResponse.result, p2pResponse.txnId, p2pResponse.responseCode, req.reqTrace.apiName, getFormattedDate(ts));
			String uri = channelprotocal + channelIpPort + "/fin/P2PRespPay/txnId:" + p2pResponse.txnId;
			return postRequest(uri, p2pResponse);
		}
	  
	  public String sendFIRReqPayResponse(P2AOutwardRequest req, P2FirResponse p2FirResponse) {
	    	String ts = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
			String channelIpPort = getHostAndUpdateApiTraceLog(p2FirResponse.result, p2FirResponse.txnId, p2FirResponse.rc, req.reqTrace.apiName, getFormattedDate(ts));
			String uri = channelprotocal + channelIpPort + "/fin/P2AFirRespPay/txnId:" + p2FirResponse.txnId;
			return postRequest(uri, p2FirResponse);
		}
	  
	  public String sendP2AChkTxnResponse(P2ACheckStatus req, P2AResponse p2aResponse) {
			String ts = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
			String channelIpPort = getHostAndUpdateApiTraceLog(p2aResponse.result, p2aResponse.txnId, p2aResponse.rc, req.reqTrace.apiName, getFormattedDate(ts));
			String uri = channelprotocal + channelIpPort + "/fin/P2ARespChkStatus/txnId:" + p2aResponse.txnId;
			return postRequest(uri, p2aResponse);
		}
	  public String sendP2PChkTxnResponse(P2PCheckStatus req, P2PResponse p2pResponse) {
			String ts = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
			String channelIpPort = getHostAndUpdateApiTraceLog(p2pResponse.result, p2pResponse.txnId, p2pResponse.responseCode, req.reqTrace.apiName, getFormattedDate(ts));
			String uri = channelprotocal + channelIpPort + "/fin/P2PRespChkStatus/txnId:" + p2pResponse.txnId;
			return postRequest(uri, p2pResponse);
		}
	  
	  public String sendRaiseComplaintResponse(RaiseComplaint req, UdirResponse resp) {
			String ts = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
			String channelIpPort = getHostAndUpdateApiTraceLog(resp.getResult(),req.txnid,resp.getCode(), req.reqTrace.apiName, getFormattedDate(ts));
			String uri = channelprotocal + channelIpPort + "/udir/RespComplaint/txnId:" + req.txnid;
			return postRequest(uri, resp);
			
		}
	  public String sendUdirChkStatusResponse(ReqChkTxnStatus req,UdirResponse resp) {
			String ts = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
			String channelIpPort = getHostAndUpdateApiTraceLog(resp.getResult(),req.txnid, resp.getCode(), req.reqTrace.apiName, getFormattedDate(ts));
			String uri = channelprotocal + channelIpPort + "/udir/RespChkTxn/txnId:" + req.txnid;
			return postRequest(uri, resp);
		}
	
	
	public <T> String postRequest(String uri, T requestObj) {
		try {
			return webClientFin.post().uri(uri).contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON).body(BodyInserters.fromValue(requestObj)).retrieve()
					.bodyToMono(String.class).block();
		} catch (Exception e) {
			log.error("Error posting to {} :: {}", uri, e);
			return null;
		}
	}
	
	
	public static String getFormattedDate(String ts) {
		DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("ddMMyyyyHHmmss");
        LocalDateTime localDateTime = LocalDateTime.parse(ts, inputFormatter);
        ZonedDateTime zonedDateTime = localDateTime.atZone(ZoneId.systemDefault());
        return zonedDateTime.withNano(118_000_000)
                                         .format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
	}
	
	private String getHostAndUpdateApiTraceLog(String result, String txnId, String rc, String apiname, String ts) {
		try {
			List<String> apinameList = Arrays.asList(apiname);
			List<APITraceLog> apiTraceLogs = apiTraceLogService.findByApinameAndTxnidAndTxndate(apinameList, txnId, DateUtil.getDate(ts));
			APITraceLog apiTraceLog = apiTraceLogs.isEmpty() ? null : apiTraceLogs.get(0);
			if(apiTraceLog==null)log.warn("ApiTraceLog Not found for TxnId : {} ApiName : {}", txnId,apinameList);
			apiTraceLog.setStatus(ReqTraceFields.SUCCESS);
			apiTraceLog.setResponsecode(rc);
			apiTraceLog.setResponselogtime(new Date());
			apiTraceLogService.save(apiTraceLog);
			return apiTraceLog.getServeripport();
		}catch (Exception e) {
			log.error("{}::{} Exception while getting host/update APITraceLog error:{} ",apiname,txnId,e);
		}
		return null;
	}
}
