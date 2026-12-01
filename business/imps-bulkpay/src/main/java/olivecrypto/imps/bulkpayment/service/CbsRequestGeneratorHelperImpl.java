package olivecrypto.imps.bulkpayment.service;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.lang.StringUtils;
import org.jpos.iso.ISODate;
import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import olivecrypto.imps.bulkpayment.api.PayReqData;
import olivecrypto.imps.bulkpayment.config.PropertyConfigurationService;
import olivecrypto.imps.bulkpayment.exception.IMPSResponseCode;
import olivecrypto.imps.bulkpayment.exception.ImpsException;
import olivecrypto.imps.bulkpayment.model.TranLogOutward;
import olivecrypto.imps.bulkpayment.util.MoneyUtil;
import olivecrypto.imps.bulkpayment.vo.RemitterVo;
import olivecrypto.imps.bulkpayment.vo.ResponseBeneDetails;

@Service
public class CbsRequestGeneratorHelperImpl implements CbsRequestGeneratorHelper {
	
	Logger log = LoggerFactory.getLogger(this.getClass());
	
	
	@Autowired
	EntityStanUtil entityStanUtil;
	

	@Override
	public ISOMsg p2aOutward(PayReqData req, TranLogOutward tranLogCbsReq, RemitterVo remitterDetails) throws ImpsException {
		ISOMsg baseReq;
		try {
			System.out.println("Preparing cbs request::");
			 baseReq = getBase(tranLogCbsReq);
			baseReq.set(3, "400000");
			baseReq.set(34, remitterDetails.getCustomerId());
			System.out.println("debit account no :: " + getDebitAccountData(tranLogCbsReq.getRemittorAccountNumber()));
			String remittorAccountNo = getDebitAccountData(tranLogCbsReq.getRemittorAccountNumber());
			String beneAccountNo = getCreditAccountdata(tranLogCbsReq.getCreditAccountNumber());
			baseReq.set(102, remittorAccountNo);
			baseReq.set(103, beneAccountNo);
			
			String narration = "P2A/BULK|IMPS-OUT/" + tranLogCbsReq.getRrn() + "/" + tranLogCbsReq.getTotalBeneCount();
			
			baseReq.set(126, narration);
			baseReq.set(127, tranLogCbsReq.getTranChannel());
			System.out.println("Prepared cbs request::");
		}catch (ISOException e) {
			throw new ImpsException(IMPSResponseCode.SYSTEM_MALFUNCTION.getCode(), IMPSResponseCode.SYSTEM_MALFUNCTION.getDesc());
		}catch (Exception ex) {
			System.out.println("Exception ::" + ex);
			throw new ImpsException(IMPSResponseCode.SYSTEM_MALFUNCTION.getCode(), IMPSResponseCode.SYSTEM_MALFUNCTION.getDesc());
		}
		
		
		return baseReq;
	}
	
	public ISOMsg reversal(TranLogOutward trLogOutwardRev, ResponseBeneDetails respBeneDetail, String reversalDebitAcc) throws ImpsException {
		
		ISOMsg baseReq;
		try {
			
		baseReq = getBase(trLogOutwardRev);
		
		baseReq.set(3,"400000");
		baseReq.set(4, ISOUtil.zeropad(MoneyUtil.toPaisa(respBeneDetail.getAmount()), 16));
		baseReq.set(34,trLogOutwardRev.getRrn()+trLogOutwardRev.getRemittorMMID().substring(0,4));
		String remittorAccountNo = getDebitAccountData(reversalDebitAcc);
		String beneAccountNo = getCreditAccountdata(trLogOutwardRev.getDebitAccountNumber());
		baseReq.set(102,remittorAccountNo);
		baseReq.set(103,beneAccountNo);
		if(baseReq.hasField(43))baseReq.unset(43);
		if(baseReq.hasField(41))baseReq.unset(41);
		
		String remittorName = trLogOutwardRev.getRemittorName().trim();
		if(StringUtils.length(remittorName) > 8) remittorName = remittorName.substring(0,8);
		String narration ="P2A/"+trLogOutwardRev.getRemittorMMID().substring(0,4)+"|IMPS-REV/"+respBeneDetail+"/"+trLogOutwardRev.getRemittorMobileNumber().substring(2)+"/"+remittorName+"/"+trLogOutwardRev.getRrn()+"/MC";
		 if(trLogOutwardRev.getProcessingCode().substring(2,4).equals("43")) baseReq.set(125,"43");
		baseReq.set(126,narration);
		
		}catch (ISOException e) {
			throw new ImpsException(IMPSResponseCode.SYSTEM_MALFUNCTION.getCode(), IMPSResponseCode.SYSTEM_MALFUNCTION.getDesc());
		}catch (Exception ex) {
			System.out.println("Exception ::" + ex);
			throw new ImpsException(IMPSResponseCode.SYSTEM_MALFUNCTION.getCode(), IMPSResponseCode.SYSTEM_MALFUNCTION.getDesc());
		}
		
		return baseReq;
	}
	
	private String getDebitAccountData(String debitaccountnumber) {
		String debitaccount = debitaccountnumber;
		String debitString = ISOUtil.strpad("024", 11) + ISOUtil.strpad(debitaccount.substring(0, 6), 8)
		+ ISOUtil.strpad(debitaccount, 19);
		
		return debitString;
	}
	
	private String getCreditAccountdata(String creditaccountNumber) {
		String creditString = "  " + ISOUtil.strpad("024", 11) + ISOUtil.strpad(creditaccountNumber.substring(0, 6), 8)
		+ ISOUtil.strpad(creditaccountNumber, 19);
		return creditString;
	}
	
	private ISOMsg getBase(TranLogOutward tranLogCbsReq) throws Exception{
		
		ISOMsg msg = new ISOMsg("1200");
		msg.setMTI("1200");
		msg.set(3, "400000");
		msg.set(11, tranLogCbsReq.getRrn());
		msg.set(4, ISOUtil.zeropad(MoneyUtil.bigDecimalToPaisa(tranLogCbsReq.getAmount()), 16));
		Date date = new Date();
		SimpleDateFormat sf = new SimpleDateFormat("yyyyMMdd");
		String f12 = sf.format(date) + ISODate.getTime(date);
		msg.set(12, f12);
		SimpleDateFormat sf1 = new SimpleDateFormat("yyyyMMdd");
		msg.set(17, sf1.format(date));
		msg.set(24, "200");
		msg.set(32, "504511");
		msg.set(34, "9870888888");
		msg.set(49, "INR");
		msg.set(123, "IMP");

		String stan = entityStanUtil.getCBSNextStan();
		stan = ISOUtil.zeropad(stan, 6);

		Date d = new Date();
		String jd = ISODate.getJulianDate(d);
		String time = ISODate.getTime(d);
		String rrnToBank = jd + time.substring(0, 2) + stan;
		msg.set(11, rrnToBank);
		

//		tranLog.setAuxstan(msg.getString(11));
//		tranLog.setAuxrrn(msg.getString(12));
//		tranLog.setAuxmid(msg.getString(32));
//		tranLog.setAuxtid(msg.getString(123));

		return msg;
	}
}
