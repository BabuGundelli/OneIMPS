package olivecrypto.imps.reqchktxn;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import olivecrypto.imps.common.CreateTranLogAutoService;
import olivecrypto.imps.common.InwardUtil;
import olivecrypto.imps.common.TestDataFactory;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.domain.TranLogAuto;
import olivecrypto.imps.msg.PayConstant;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

class ReqChkTxnServiceImplTest {

    private final InwardCheckStatus checkStatus = mock(InwardCheckStatus.class);
    private final InwardUdirCheckStatus udirStatus = mock(InwardUdirCheckStatus.class);
    private final TranLogService tranLogService = mock(TranLogService.class);
    private final PrepareAndSendRespChkTxnService responseService = mock(PrepareAndSendRespChkTxnService.class);
    private final InwardUtil inwardUtil = mock(InwardUtil.class);
    private final CreateTranLogAutoService autoService = mock(CreateTranLogAutoService.class);
    private final PropertyService propertyService = mock(PropertyService.class);

    @Test
    void processReqChkTxnRoutesAutoUpdateToUdirStatus() {
        ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.AUTOUPDATE.name());
        when(autoService.logUdirReqInTranLogAuto(any(), any(), any())).thenReturn(new TranLogAuto());

        service().processReqChkTxn(data, data.impsReqTrace);

        verify(udirStatus).processAutoUpdateStatusCheck(data);
        verify(tranLogService, never()).getTranLog(any(), any(), any(), any(String[].class));
    }

    @Test
    void processReqChkTxnSendsResponseWhenPreviousTranLogHasTerminalStatus() {
        ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.PAY.name());
        TranLog tranLog = TestDataFactory.tranLog();
        when(tranLogService.getTranLog(any(), any(), any(), any(String[].class))).thenReturn(tranLog);
        when(propertyService.findBySourceAndPropertyName("inward.checkstatus", "source.ip.saving.enabled"))
                .thenReturn(property("true"));
        when(inwardUtil.getServerIpPort()).thenReturn("127.0.0.1:8080");

        service().processReqChkTxn(data, data.impsReqTrace);

        verify(responseService).prepareRespChkTxn(data);
        verify(checkStatus, never()).processReqChkTxn(data);
    }

    @Test
    void processReqChkTxnDelegatesWhenRcIsIssuerInoperative() {
        ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.PAY.name());
        TranLog tranLog = TestDataFactory.tranLog();
        tranLog.setResponsecode(ResultCode.ISSUER_INOPERATIVE);
        when(tranLogService.getTranLog(any(), any(), any(), any(String[].class))).thenReturn(tranLog);
        when(propertyService.findBySourceAndPropertyName(any(), any())).thenReturn(property("false"));

        service().processReqChkTxn(data, data.impsReqTrace);

        verify(checkStatus).processReqChkTxn(data);
    }

    @Test
    void processReqChkTxnStopsWhenTranLogIsMissing() {
        ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.PAY.name());
        when(tranLogService.getTranLog(any(), any(), any(), any(String[].class))).thenReturn(null);

        service().processReqChkTxn(data, data.impsReqTrace);

        verify(responseService, never()).prepareRespChkTxn(data);
        verify(checkStatus, never()).processReqChkTxn(data);
    }

    @Test
    void processReqChkTxnSendsOriginalTxnFailedForFailedPreviousStatus() {
        ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.PAY.name());
        TranLog tranLog = TestDataFactory.tranLog();
        tranLog.setResponsecode("12");
        when(tranLogService.getTranLog(any(), any(), any(), any(String[].class))).thenReturn(tranLog);
        when(propertyService.findBySourceAndPropertyName(any(), any())).thenReturn(property("false"));

        service().processReqChkTxn(data, data.impsReqTrace);

        verify(responseService).prepareRespChkTxn(data);
        org.junit.jupiter.api.Assertions.assertEquals(ResultCode.ORIGINALTXN_FAILED,
                data.impsReqTrace.contextMap.get(ReqTraceFields.RC));
    }

    @Test
    void processReqChkTxnAppendsCurrentIpToSourceIpWhenDifferent() {
        ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.PAY.name());
        TranLog tranLog = TestDataFactory.tranLog();
        tranLog.setSourceIp("10.0.0.1:8080");
        when(tranLogService.getTranLog(any(), any(), any(), any(String[].class))).thenReturn(tranLog);
        when(propertyService.findBySourceAndPropertyName(any(), any())).thenReturn(property("true"));
        when(inwardUtil.getServerIpPort()).thenReturn("127.0.0.1:8080");

        service().processReqChkTxn(data, data.impsReqTrace);

        org.junit.jupiter.api.Assertions.assertEquals("10.0.0.1:8080,127.0.0.1:8080", tranLog.getSourceIp());
    }

    @Test
    void processReqChkTxnAppendsCurrentIpToServerIpWhenSourceIpBlank() {
        ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.PAY.name());
        TranLog tranLog = TestDataFactory.tranLog();
        tranLog.setSourceIp("");
        tranLog.setServerIp("10.0.0.1:8080");
        when(tranLogService.getTranLog(any(), any(), any(), any(String[].class))).thenReturn(tranLog);
        when(propertyService.findBySourceAndPropertyName(any(), any())).thenReturn(property("true"));
        when(inwardUtil.getServerIpPort()).thenReturn("127.0.0.1:8080");

        service().processReqChkTxn(data, data.impsReqTrace);

        org.junit.jupiter.api.Assertions.assertEquals("10.0.0.1:8080,127.0.0.1:8080", tranLog.getServerIp());
    }

    @Test
    void processReqChkTxnSwallowsUnexpectedException() {
        ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.PAY.name());
        when(tranLogService.getTranLog(any(), any(), any(), any(String[].class)))
                .thenThrow(new RuntimeException("db"));

        service().processReqChkTxn(data, data.impsReqTrace);

        verify(responseService, never()).prepareRespChkTxn(data);
    }

    @Test
    void processUdirReqChkTxnLogsAndDelegates() {
        ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.DISPUTE.name());
        when(autoService.logUdirReqInTranLogAuto(any(), any(), any())).thenReturn(new TranLogAuto());

        service().processUdirReqChkTxn(data, data.impsReqTrace);

        verify(udirStatus).processUdirDisputeReqChktxn(data);
    }

    @Test
    void processUdirReqChkTxnSwallowsUnexpectedException() {
        ReqChkTxnData data = TestDataFactory.reqChkTxnData(PayConstant.DISPUTE.name());
        when(autoService.logUdirReqInTranLogAuto(any(), any(), any())).thenThrow(new RuntimeException("auto"));

        service().processUdirReqChkTxn(data, data.impsReqTrace);

        verify(udirStatus, never()).processUdirDisputeReqChktxn(data);
    }

    private ReqChkTxnServiceImpl service() {
        return new ReqChkTxnServiceImpl(checkStatus, udirStatus, TestDataFactory.properties(), propertyService,
                tranLogService, responseService, inwardUtil, autoService);
    }

    private static PropertyConfiguration property(String value) {
        PropertyConfiguration property = new PropertyConfiguration();
        property.setPropertyValue(value);
        return property;
    }
}
