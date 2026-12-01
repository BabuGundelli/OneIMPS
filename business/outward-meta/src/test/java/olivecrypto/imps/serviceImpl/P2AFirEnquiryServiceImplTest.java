package olivecrypto.imps.serviceImpl;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.dao.service.ServiceProviderService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.dao.service.TranRequestLogService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.domain.TranRequestLog;
import olivecrypto.imps.meta.resp.service.ChannelConnector;
import olivecrypto.imps.p2Fir.P2AFirEnquiryRequest;
import olivecrypto.imps.p2Fir.P2FirResponse;
import olivecrypto.imps.service.ProcessP2AFirEnquiryReq;
import olivecrypto.imps.util.LogReqServerIpAndport;

@ExtendWith(MockitoExtension.class)
public class P2AFirEnquiryServiceImplTest {

	@InjectMocks
	private P2AFirEnquiryServiceImpl service;

	@Mock
	private TranLogService tranLogService;
	@Mock
	ResultCodeService resultCodeService;

	@Mock
	private TranRequestLogService requestLogService;

	@Mock
	private ServiceProviderService providerService;

	@Mock
	private ProcessP2AFirEnquiryReq processP2AFirEnquiryReq;
	@Mock
    ChannelConnector channelConnector;
    
    @Mock
    LogReqServerIpAndport reqServerIpAndport;

	private P2AFirEnquiryRequest request;
	private DeferredResult<P2FirResponse> dr;

	@BeforeEach
	void setUp() {
		request = new P2AFirEnquiryRequest();
		request.reqTrace = new IMPSReqTrace();
		request.reqTrace.contextMap = new HashMap<>();
		request.requestid = "REQ123";
		request.remittermobilenumber = "9876543210";
		request.remittermmid = "MMID123";
		request.mspid = "MSP001";
		DeferredResult<P2FirResponse> dr = new DeferredResult<>();
		request.reqTrace.contextMap.put("DEFERREDRESULT", dr);
        ReflectionTestUtils.setField(service, "resultCodeService", resultCodeService);
        ReflectionTestUtils.setField(service, "channelConnector", channelConnector);

	}

	@Test
	void testProcessWithExistingTranLog() {
		TranLog tranLog = new TranLog();
		when(tranLogService.findByRequestIdAndRemmitterMMIDAndRemmitterMobileNumber(any(), any(), any()))
				.thenReturn(tranLog);
		when(providerService.getByMSPId(any())).thenReturn(new ServiceProvider());

		service.processP2AFirEnquiry(request);

	}

	@Test
	void testProcessWithNoTranLogAndExistingRequestLog() {
		when(tranLogService.findByRequestIdAndRemmitterMMIDAndRemmitterMobileNumber(any(), any(), any()))
				.thenReturn(null);
		when(providerService.getByMSPId(any())).thenReturn(new ServiceProvider());
		when(requestLogService.findByRequestId(any())).thenReturn(new TranRequestLog());

		service.processP2AFirEnquiry(request);

	}

	@Test
	void testProcessWithNoTranLogAndNoRequestLog() {
		when(tranLogService.findByRequestIdAndRemmitterMMIDAndRemmitterMobileNumber(any(), any(), any()))
				.thenReturn(null);
		when(providerService.getByMSPId(any())).thenReturn(new ServiceProvider());
		when(requestLogService.findByRequestId(any())).thenReturn(null);

		service.processP2AFirEnquiry(request);

	}

	@Test
	void testExceptionWhileSavingRequestLog() {
		when(tranLogService.findByRequestIdAndRemmitterMMIDAndRemmitterMobileNumber(any(), any(), any()))
				.thenReturn(null);
		when(providerService.getByMSPId(any())).thenReturn(new ServiceProvider());
		when(requestLogService.findByRequestId(any())).thenReturn(null);
		doThrow(new RuntimeException("DB error")).when(requestLogService).save(any());

		service.processP2AFirEnquiry(request);

	}

	@Test
	void testUnexpectedExceptionHandling() {
		request.remittermobilenumber = null; // will cause NullPointerException on length()

		service.processP2AFirEnquiry(request);

	}

	@Test
	void testMobileNumberPrefixing() {
		request.remittermobilenumber = "9876543210";
		when(tranLogService.findByRequestIdAndRemmitterMMIDAndRemmitterMobileNumber(eq("REQ123"), eq("MMID123"),
				eq("919876543210"))).thenReturn(null);
		when(providerService.getByMSPId(any())).thenReturn(new ServiceProvider());
		when(requestLogService.findByRequestId(any())).thenReturn(null);

		service.processP2AFirEnquiry(request);

	}

	@Test
	void testMobileNumberAlreadyPrefixed() {
		request.remittermobilenumber = "919876543210";
		when(tranLogService.findByRequestIdAndRemmitterMMIDAndRemmitterMobileNumber(eq("REQ123"), eq("MMID123"),
				eq("919876543210"))).thenReturn(null);
		when(providerService.getByMSPId(any())).thenReturn(new ServiceProvider());
		when(requestLogService.findByRequestId(any())).thenReturn(null);

		service.processP2AFirEnquiry(request);

	}

}
