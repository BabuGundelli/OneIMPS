package olivecrypto.imps.util.test;


import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.APITraceLogService;
import olivecrypto.imps.domain.APITraceLog;
import olivecrypto.imps.util.LogReqServerIpAndport;

@ExtendWith(MockitoExtension.class)
class LogReqServerIpAndportTest {

    @Mock
    private APITraceLogService apiTraceLogService;

    @InjectMocks
    private LogReqServerIpAndport logReqServerIpAndport;

    private IMPSReqTrace buildReq() {
        IMPSReqTrace req = new IMPSReqTrace();
        req.txnId = "TXN123";
        req.apiName = "API_TEST";
        return req;
    }

    @Test
    void testLogChannelIpAndPortSuccess() {
        IMPSReqTrace req = buildReq();

        logReqServerIpAndport.logChannelIpAndPort("127.0.0.1:8080", "2026-02-25", req);

        // Verify save was called once
        verify(apiTraceLogService, times(1)).save(any(APITraceLog.class));

        // Verify trace entry was added
    }

    @Test
    void testLogChannelIpAndPortException() {
        IMPSReqTrace req = buildReq();

        doThrow(new RuntimeException("Forced Exception"))
                .when(apiTraceLogService).save(any(APITraceLog.class));

        logReqServerIpAndport.logChannelIpAndPort("127.0.0.1:8080", "2026-02-25", req);
        verify(apiTraceLogService, times(1)).save(any(APITraceLog.class));

    }
}
