package olivecrypto.imps.serviceImpl;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

import java.sql.Timestamp;
import java.util.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.APITraceLogService;
import olivecrypto.imps.dao.service.NameEnqTranlogService;
import olivecrypto.imps.data.RespValAddData;
import olivecrypto.imps.domain.APITraceLog;
import olivecrypto.imps.domain.NameEnqTranlog;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.meta.resp.service.ChannelResponseService;
import olivecrypto.imps.meta.resp.service.NameInquiryDbService;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.LogReqServerIpAndport;

@ExtendWith(MockitoExtension.class)
class RespValAddServiceImplTest {

    @InjectMocks
    private RespValAddServiceImpl service;

    @Mock
    private NameInquiryDbService dbService;

    @Mock
    private NameEnqTranlogService nameEnqTranlogService;

    @Mock
    APITraceLogService apiTraceLogService;

    @Mock
    private LogReqServerIpAndport ipAndport;

    @Mock
    private ChannelResponseService channelResponseService;

    private RespValAddData resp;
    private NameEnqTranlog tranlog;
    private APITraceLog apiTraceLog;

    @BeforeEach
    void setup() {

        resp = new RespValAddData();
        resp.impsReqTrace = new IMPSReqTrace("TXN1", "API");

        Txn txn = new Txn();
        txn.setId("");
        txn.setTs("2026-03-17T17:45:09.721+05:30");
        resp.txn = txn;

        tranlog = new NameEnqTranlog();
        apiTraceLog = new APITraceLog();
        List<APITraceLog> alist = new ArrayList<APITraceLog>();
        alist.add(apiTraceLog);
        when(apiTraceLogService.findByApinameAndTxnidAndTxndate(any(),anyString(), any())).thenReturn(alist);
    }

    // =========================
    //  FULL SUCCESS FLOW
    // =========================
    @Test
    void testProcess_Success() {

        when(nameEnqTranlogService.findByTxnid(any()))
                .thenReturn(tranlog);

        when(dbService.updateNameEnqTranLog(any(), any()))
                .thenReturn(tranlog);

        when(apiTraceLogService.findByApinameAndTxnidAndTxndate(anyList(), any(), any()))
                .thenReturn(List.of(apiTraceLog));

        when(ipAndport.checkApiLogTimeGap(any(), any()))
                .thenReturn(true);

        service.process(resp);

        verify(channelResponseService)
                .publishNamingEnquiryResponse(any(), any(), any(), eq(true), isNull());
    }

    // =========================
    //  enqTranlog NULL
    // =========================
    @Test
    void testProcess_TranlogNull() {

        when(nameEnqTranlogService.findByTxnid(any()))
                .thenReturn(null);

        when(dbService.updateNameEnqTranLog(any(), any()))
                .thenReturn(tranlog);

        when(apiTraceLogService.findByApinameAndTxnidAndTxndate(anyList(), any(), any()))
                .thenReturn(List.of(apiTraceLog));

        when(ipAndport.checkApiLogTimeGap(any(), any()))
                .thenReturn(true);

        service.process(resp);

        verify(channelResponseService)
                .publishNamingEnquiryResponse(any(), any(), any(), anyBoolean(), isNull());
    }

    // =========================
    //  APITraceLog EMPTY
    // =========================
    @Test
    void testValidateAPITraceLog_EmptyList() {

        when(apiTraceLogService.findByApinameAndTxnidAndTxndate(anyList(), any(), any()))
                .thenReturn(Collections.emptyList());

        APITraceLog result = service.validateAPITraceLog(resp);

        assert(result == null);
    }

    // =========================
    //  APITraceLog FOUND
    // =========================
    @Test
    void testValidateAPITraceLog_Found() {

        when(apiTraceLogService.findByApinameAndTxnidAndTxndate(anyList(), any(), any()))
                .thenReturn(List.of(apiTraceLog));

        APITraceLog result = service.validateAPITraceLog(resp);

        assert(result != null);
    }

    // =========================
    //  txnBefore5Mins = false
    // =========================
    @Test
    void testProcess_TxnAfter5Mins() {

        when(nameEnqTranlogService.findByTxnid(any()))
                .thenReturn(tranlog);

        when(dbService.updateNameEnqTranLog(any(), any()))
                .thenReturn(tranlog);

        when(apiTraceLogService.findByApinameAndTxnidAndTxndate(anyList(), any(), any()))
                .thenReturn(List.of(apiTraceLog));

        when(ipAndport.checkApiLogTimeGap(any(), any()))
                .thenReturn(false);

        service.process(resp);

        verify(channelResponseService)
                .publishNamingEnquiryResponse(any(), any(), any(), eq(false), isNull());
    }

    // =========================
    //  EXCEPTION FLOW
    // =========================
    @Test
    void testProcess_Exception() {

        when(nameEnqTranlogService.findByTxnid(any()))
                .thenThrow(new RuntimeException("DB error"));

        service.process(resp);

        verify(nameEnqTranlogService).findByTxnid(any());
        // no crash = catch block executed
    }
}