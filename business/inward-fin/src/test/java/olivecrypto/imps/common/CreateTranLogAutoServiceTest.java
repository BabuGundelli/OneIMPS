package olivecrypto.imps.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import olivecrypto.imps.dao.service.TranLogAutoService;
import olivecrypto.imps.domain.TranLogAuto;

class CreateTranLogAutoServiceTest {

    @Test
    void logUdirReqInTranLogAutoSavesMappedFieldsAndStoresContext() {
        InwardUtil inwardUtil = mock(InwardUtil.class);
        TranLogAutoService autoService = mock(TranLogAutoService.class);
        when(inwardUtil.getServerIpPort()).thenReturn("127.0.0.1:8080");
        when(autoService.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        IMPSReqTrace trace = TestDataFactory.trace();

        TranLogAuto saved = new CreateTranLogAutoService(inwardUtil, autoService)
                .logUdirReqInTranLogAuto(TestDataFactory.txn("AUTOUPDATE", "CREDIT"), "10000", trace);

        assertEquals("10000", saved.getOrgAmount());
        assertEquals("127.0.0.1:8080", saved.getServerIp());
        assertSame(saved, trace.contextMap.get("TRANLOG_AUTO"));
    }

    @Test
    void updateUdirReqInTranLogAutoUpdatesSavedRecord() {
        TranLogAutoService autoService = mock(TranLogAutoService.class);
        TranLogAuto logAuto = new TranLogAuto();
        IMPSReqTrace trace = TestDataFactory.trace();
        trace.contextMap.put("TRANLOG_AUTO", logAuto);

        new CreateTranLogAutoService(mock(InwardUtil.class), autoService)
                .updateUdirReqInTranLogAuto(TestDataFactory.udirVo("SUCCESS"), trace);

        assertEquals("501", logAuto.getAdjCode());
        assertEquals("RRC", logAuto.getAdjFlag());
        verify(autoService).save(logAuto);
    }

    @Test
    void updateUdirReqInTranLogAutoStoresBlankDescriptionWhenRemarksMissing() {
        TranLogAutoService autoService = mock(TranLogAutoService.class);
        TranLogAuto logAuto = new TranLogAuto();
        IMPSReqTrace trace = TestDataFactory.trace();
        trace.contextMap.put("TRANLOG_AUTO", logAuto);
        var vo = TestDataFactory.udirVo("SUCCESS");
        vo.adjRemarks = null;

        new CreateTranLogAutoService(mock(InwardUtil.class), autoService).updateUdirReqInTranLogAuto(vo, trace);

        assertEquals("", logAuto.getAdjDesc());
    }

    @Test
    void logUdirReqInTranLogAutoContinuesWhenMappingFails() {
        InwardUtil inwardUtil = mock(InwardUtil.class);
        TranLogAutoService autoService = mock(TranLogAutoService.class);
        when(inwardUtil.getServerIpPort()).thenThrow(new RuntimeException("ip"));
        when(autoService.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        IMPSReqTrace trace = TestDataFactory.trace();

        TranLogAuto saved = new CreateTranLogAutoService(inwardUtil, autoService)
                .logUdirReqInTranLogAuto(TestDataFactory.txn("AUTOUPDATE", "CREDIT"), "10000", trace);

        assertNotNull(saved);
        assertSame(saved, trace.contextMap.get("TRANLOG_AUTO"));
    }

    @Test
    void updateUdirReqInTranLogAutoSwallowsMissingRecord() {
        TranLogAutoService autoService = mock(TranLogAutoService.class);

        new CreateTranLogAutoService(mock(InwardUtil.class), autoService)
                .updateUdirReqInTranLogAuto(TestDataFactory.udirVo("FAILURE"), TestDataFactory.trace());

        verify(autoService, org.mockito.Mockito.never()).save(any());
    }
}
