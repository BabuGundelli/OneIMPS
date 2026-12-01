package olivecrypto.imps.meta.resp.service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.benenamelookup.BeneLookUpRequest;
import olivecrypto.imps.benenamelookup.BeneLookUpResponse;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.dao.service.APITraceLogService;
import olivecrypto.imps.domain.APITraceLog;
import olivecrypto.imps.p2A.P2AEnquiryRequest;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2Fir.P2AFirEnquiryRequest;
import olivecrypto.imps.p2Fir.P2FirResponse;
import olivecrypto.imps.p2P.P2PEnquiryRequest;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.ReqTraceFields;

@Service
@Slf4j
public class ChannelConnector {
	
	ImpsProperties impsProperties;
	private WebClient webClientMeta;
	APITraceLogService apiTraceLogService;
	
	ChannelConnector(ImpsProperties impsProperties, WebClient webClientMeta, APITraceLogService apiTraceLogService){
		this.impsProperties = impsProperties;
		this.webClientMeta = webClientMeta;
		this.apiTraceLogService = apiTraceLogService;
	}
	
	private static final String channelType = "http://";
	@PostConstruct
	public void init() {
		final int size = impsProperties.webclientCodecMaxInMemorySize() * 1024 * 1024;
		final ExchangeStrategies strategies = ExchangeStrategies.builder()
				.codecs(codecs -> codecs.defaultCodecs().maxInMemorySize(size)).build();
		webClientMeta = WebClient.builder().baseUrl(impsProperties.webclientAddrMeta()).exchangeStrategies(strategies)
				.build();
	}
	
	public String sendP2AValAddResponse(P2ANamingInquiryRequest req, P2AResponse p2aResponse) {
		String ts = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
		String channelIpPort = getHostAndUpdateApiTraceLog(p2aResponse.result, p2aResponse.txnId, p2aResponse.rc, req.reqTrace.apiName, getFormattedDate(ts));
		String uri = channelType + channelIpPort + "/outwardMeta/P2ARespValAdd/txnId:" + p2aResponse.txnId;
		return postRequest(uri, p2aResponse);
	}
	
    public String sendP2PValAddResponse(P2PNamingEnquiryRequest req, P2PResponse p2pResponse) {
    	String ts = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
		String channelIpPort = getHostAndUpdateApiTraceLog(p2pResponse.result, p2pResponse.txnId, p2pResponse.responseCode, req.reqTrace.apiName, getFormattedDate(ts));
		String uri = channelType + channelIpPort + "/outwardMeta/P2PRespValAdd/txnId:" + p2pResponse.txnId;
		return postRequest(uri, p2pResponse);
	}

    public String sendBeneLookUpResponse(BeneLookUpRequest req, BeneLookUpResponse resp) {
    	String ts = (String) req.impsReqTrace.contextMap.get(ReqTraceFields.TXNDATE);
		String channelIpPort = getHostAndUpdateApiTraceLog(resp.respmessage, resp.txnid, resp.respcode, req.impsReqTrace.apiName, getFormattedDate(ts));
		String uri = channelType + channelIpPort + "/outwardMeta/RespBeneDetails/txnId:" + resp.txnid;
		return postRequest(uri, resp);
	}

    public String sendP2PEnquiryResponse(P2PEnquiryRequest req, P2PResponse resp) {
    	String ts = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
		String channelIpPort = getHostAndUpdateApiTraceLog(resp.result, resp.txnId, resp.responseCode, req.reqTrace.apiName,getFormattedDate(ts));
		String uri = channelType + channelIpPort + "/outwardMeta/P2PEnquiryResponse/txnId:" + resp.txnId;
		return postRequest(uri, resp);
	}
    
    public String sendP2AEnquiryResponse(P2AEnquiryRequest req ,P2AResponse resp) {
    	String ts = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
		String channelIpPort = getHostAndUpdateApiTraceLog(resp.result, resp.txnId, resp.rc, req.reqTrace.apiName,getFormattedDate(ts));
		String uri = channelType + channelIpPort + "/outwardMeta/P2AEnquiryResponse/txnId:" + resp.txnId;
		return postRequest(uri, resp);
	}
    
    public String sendP2AFirEnquiryResponse(P2AFirEnquiryRequest req ,P2FirResponse resp) {
    	String ts = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
		String channelIpPort = getHostAndUpdateApiTraceLog(resp.result, resp.txnId, resp.rc, req.reqTrace.apiName,getFormattedDate(ts));
		String uri = channelType + channelIpPort + "/outwardMeta/P2AFirEnquiryResponse/txnId:" + resp.txnId;
		return postRequest(uri, resp);
	}
    
	public <T> String postRequest(String uri, T requestObj) {
		try {
			return webClientMeta.post().uri(uri).contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON).body(BodyInserters.fromValue(requestObj)).retrieve()
					.bodyToMono(String.class).block();
		} catch (Exception e) {
			log.error("Error posting to {} :: {}", uri, e);
			return null;
		}
	}
    
	private String getHostAndUpdateApiTraceLog(String result, String txnId, String rc, String apiname, String ts) {
		List<String> apinameList = Arrays.asList(apiname);
		List<APITraceLog> apiTraceLogs = apiTraceLogService.findByApinameAndTxnidAndTxndate(apinameList, txnId, DateUtil.getDate(ts));
		APITraceLog apiTraceLog = apiTraceLogs.isEmpty() ? null : apiTraceLogs.get(0);
		if(apiTraceLog==null) {
			log.info("ApiTraceLog Not found for TxnId : {} ApiName : {} Result : {}", txnId,apinameList, result);
			return null;
		}
		apiTraceLog.setStatus(ReqTraceFields.SUCCESS);
		apiTraceLog.setResponsecode(rc);
		apiTraceLog.setResponselogtime(new Date());
		apiTraceLogService.save(apiTraceLog);
		return apiTraceLog.getServeripport();
	}

	public static String getFormattedDate(String ts) {
		DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("ddMMyyyyHHmmss");
        LocalDateTime localDateTime = LocalDateTime.parse(ts, inputFormatter);
        ZonedDateTime zonedDateTime = localDateTime.atZone(ZoneId.systemDefault());
        return zonedDateTime.withNano(118_000_000)
                                         .format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
	}
	
}
