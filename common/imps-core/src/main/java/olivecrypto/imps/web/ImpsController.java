package olivecrypto.imps.web;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import olivecrypto.imps.connector.ImpsConnector;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.ErrorMessage;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.Log;
import reactor.core.publisher.Mono;

@RestController
public class ImpsController {

	ImpsConnector impsConnector;
	@Autowired
	@Qualifier("mySignedWebClient")
	WebClient webClient;
	
    public ImpsController(ImpsConnector impsConnect) {
        this.impsConnector = impsConnect;
    }
    
    @GetMapping("/test")
    public String test() {
    	
        return "Server is Running and up: "+new Date();
    }
    
	@PostMapping(value = "/send")
	public Mono<String> sendXml(@RequestBody String xmlBody) {

		System.out.println("ImpsController Request recieved : " + xmlBody);
		final String uri = "https://localhost:8443/imps/recive";
		System.out.println("uri sendReqHbt :"+uri);
		return webClient
				.post()
				.uri(uri)
	            .contentType(MediaType.APPLICATION_XML)
                .accept(MediaType.APPLICATION_XML)
                .bodyValue(xmlBody)
				.retrieve()
				.bodyToMono(String.class)
				.doOnNext(Ack->{
					Log.toXmlString (Ack);
				});
	}

    
    public static Ack getAck(String msgId, String api, List<ErrorMessage> list) {
		Ack ack = new Ack();
		ack.setReqMsgId(msgId);
		ack.setTs(DateUtil.getDate().toString());
		ack.setApi(api);

		if (list != null && !list.isEmpty()) {
			ack.setErr("01");
			ack.getErrorMessages().addAll(list);
		}

		return ack;
	}

}
