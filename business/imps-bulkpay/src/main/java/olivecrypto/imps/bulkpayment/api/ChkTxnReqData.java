package olivecrypto.imps.bulkpayment.api;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.npci.upi.schema.AddressType;

import olivecrypto.imps.bulkpayment.enums.AccType;
import olivecrypto.imps.bulkpayment.util.MoneyUtil;


public class ChkTxnReqData extends PayReqData {

	private String orgTxnId;
	private String orgRrn;
	private String prodType;
	private String orgTxnDate;
	private String orgMsgId;

	public String getOrgTxnId() {
		return orgTxnId;
	}

	public void setOrgTxnId(String orgTxnId) {
		this.orgTxnId = orgTxnId;
	}

	public String getOrgRrn() {
		return orgRrn;
	}

	public void setOrgRrn(String orgRrn) {
		this.orgRrn = orgRrn;
	}

	public String getProdType() {
		return prodType;
	}

	public void setProdType(String prodType) {
		this.prodType = prodType;
	}

	public String getOrgTxnDate() {
		return orgTxnDate;
	}

	public void setOrgTxnDate(String orgTxnDate) {
		this.orgTxnDate = orgTxnDate;
	}

	public String getOrgMsgId() {
		return orgMsgId;
	}

	public void setOrgMsgId(String orgMsgId) {
		this.orgMsgId = orgMsgId;
	}

	public String getPAN() {

		if (beneAcType.equals(AddressType.MOBILE.value())) {
			String nbin = beneMMID.substring(0, 3);
			String beneMobNum = beneMobileNumber.substring(beneMobileNumber.length() - 10);
			return nbin + "00100" + beneMobNum;
		} else {
			String nbin = "0000";
			if (beneAc.length() > 10) {
				beneAc = beneAc.substring(beneAc.length() - 10);
			}
			return nbin + "00100" + beneAc;

		}

	}

	public String getProcessingCode() {
		return "90" + AccType.valueOf(beneAcType).getCode() + "00";
	}

	public String getDateTime() {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyymmddHHmmss");
		Date date = new Date();
		String currDateTime = formatter.format(date);
		return currDateTime;
	}

	public String getDate() {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyymmdd");
		Date date = new Date();
		String currDate = formatter.format(date);
		return currDate;
	}

	public String getAmountInPaisa() {
		return MoneyUtil.toPaisa(amountInRs);
	}
}
