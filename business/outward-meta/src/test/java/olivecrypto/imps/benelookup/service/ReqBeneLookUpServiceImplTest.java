package olivecrypto.imps.benelookup.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.benenamelookup.BeneLookUpRequest;
import olivecrypto.imps.benenamelookup.BeneLookUpResponse;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.Result;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.connector.ImpsConnector;
import olivecrypto.imps.dao.service.ImpsErrorCodeService;
import olivecrypto.imps.domain.ImpsErrorCode;
import olivecrypto.imps.meta.resp.service.ChannelConnector;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.ReqBeneDetails;
import olivecrypto.imps.util.LogReqServerIpAndport;

@ExtendWith(MockitoExtension.class)
public class ReqBeneLookUpServiceImplTest {

	@InjectMocks
	ReqBeneLookUpServiceImpl service;

	@Mock
	ImpsConnector impsConnector;
	@Mock
	ImpsErrorCodeService errorCodeService;
	@Mock
	ImpsProperties impsProperties;
	
	@Mock
	ChannelConnector channelConnector;
	
	@Mock
	LogReqServerIpAndport logReqServerIpAndport;
	@Mock
	DeferredResult<Result<BeneLookUpResponse>> deferredResult;

	private BeneLookUpRequest request;

	@BeforeEach
	void setup() {
		MockitoAnnotations.openMocks(this);
		request = new BeneLookUpRequest();
		request.txnid = "TXN123";
		request.subprodtype = "SUBPROD";
		request.remittername = "John Doe";
		request.accountnumber = "1234567890";
		request.ifsc = "IFSC0001";
		request.impsReqTrace = new IMPSReqTrace();
	}

	@Test
	void testSuccessfulRequest() {
		Ack ack = new Ack();
		when(impsConnector.send(any(ReqBeneDetails.class))).thenReturn(ack);
		when(impsProperties.orgId()).thenReturn("ORG1");
		when(impsProperties.bankCode()).thenReturn("BANK1");
		when(impsProperties.BeneAcquirerid()).thenReturn("ACQ1");

		service.sendrequestToNPCI(request);

	}

	@Test
	void testAckIsNull() {
		when(impsConnector.send(any(ReqBeneDetails.class))).thenReturn(null);

		service.sendrequestToNPCI(request);

	}

	@Test
	void testAckHasKnownError() {
		Ack ack = new Ack();
		ack.setErr("E001");

		ImpsErrorCode errorCode = new ImpsErrorCode();
		errorCode.setChannelRc("99");
		errorCode.setDescription("Invalid Request");

		when(impsConnector.send(any(ReqBeneDetails.class))).thenReturn(ack);
		when(errorCodeService.findByNpciRc("E001")).thenReturn(errorCode);

		service.sendrequestToNPCI(request);

	}

	@Test
	void testAckHasUnknownError() {
		Ack ack = new Ack();
		ack.setErr("UNKNOWN");

		when(impsConnector.send(any(ReqBeneDetails.class))).thenReturn(ack);
		when(errorCodeService.findByNpciRc("UNKNOWN")).thenReturn(null);

		service.sendrequestToNPCI(request);

	}

	@Test
	void testUnexpectedException() {
		when(impsConnector.send(any(ReqBeneDetails.class))).thenThrow(new RuntimeException("Unexpected"));

		service.sendrequestToNPCI(request);

	}

	@Test
	void testPayermccIsNull() {
		request.setPayermcc(null);
		when(impsConnector.send(any(ReqBeneDetails.class))).thenReturn(new Ack());
		when(impsProperties.orgId()).thenReturn("ORG1");
		when(impsProperties.bankCode()).thenReturn("BANK1");
		when(impsProperties.BeneAcquirerid()).thenReturn("ACQ1");

		service.sendrequestToNPCI(request);

	}

}
