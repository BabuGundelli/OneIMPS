package olivecrypto.imps.data;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import olivecrypto.imps.msg.AccountDetailType;
import olivecrypto.imps.msg.AccountType;
import olivecrypto.imps.msg.AccountType.Detail;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.msg.DeviceTagNameType;
import olivecrypto.imps.msg.DeviceType;
import olivecrypto.imps.msg.HeadType;
import olivecrypto.imps.msg.PayTrans;
import olivecrypto.imps.msg.PayeeType;
import olivecrypto.imps.msg.PayerType;
import olivecrypto.imps.msg.ReqHbt;
import olivecrypto.imps.msg.RespChkTxn;
import olivecrypto.imps.msg.RespListAccPvd;
import olivecrypto.imps.msg.RespListAccPvd.AccPvdList.AccPvd;
import olivecrypto.imps.msg.RespPay;
import olivecrypto.imps.msg.RespTypeValAddr;
import olivecrypto.imps.msg.ResultType;
import olivecrypto.imps.msg.RulesType;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.MoneyUtil;
import olivecrypto.imps.util.StringUtils;

public class IMPSDataUtil {
	private static final Logger log = LoggerFactory.getLogger(IMPSDataUtil.class);

	public static HbtMsg getHbtMsg(ReqHbt reqHbt) {
		HbtMsg hbtMsg = new HbtMsg();
		hbtMsg.value = reqHbt.getHbtMsg().getValue();
		hbtMsg.type = reqHbt.getHbtMsg().getType().toString();
		return hbtMsg;
	}

	public static Payer getPayer(PayerType payerType) {
		Payer payer = new Payer();
		payer.addr = payerType.getAddr();
		payer.code = payerType.getCode();
		payer.name = payerType.getName();
		payer.seqNum = payerType.getSeqNum();
		if (payerType.getType() != null)
			payer.type = payerType.getType().name();
		if (payerType.getAadhaarConsent() != null)
			payer.aadhaarConsent = (payerType.getAadhaarConsent() != null) ? payerType.getAadhaarConsent().name() : "N";
		if (payerType.getDevice() != null)
			payer.setDevice(addDevice(payerType.getDevice()));
		if (payerType.getAmount() != null) {
			payer.amountValue = payerType.getAmount().getValue();
			payer.amountCurr = payerType.getAmount().getCurr();
		}
		if (payerType.getAc() != null) {
			payer.acAddrType = payerType.getAc().getAddrType().name();
			if (payerType.getAc().getDetail() != null) {
				Map<AccountDetailType, String> map = getAcDetailMap(payerType.getAc().getDetail());
				if (payerType.getAc().getAddrType().equals(AddressType.ACCOUNT)
						|| map.get(AccountDetailType.ACNUM) != null) {
					payer.acnum = map.get(AccountDetailType.ACNUM);
					payer.acifsc = map.get(AccountDetailType.IFSC);
					payer.actype = map.get(AccountDetailType.ACTYPE);
				} else if (payerType.getAc().getAddrType().equals(AddressType.MOBILE)
						|| map.get(AccountDetailType.MOBNUM) != null) {
					payer.mmid = map.get(AccountDetailType.MMID);
					payer.mobnum = map.get(AccountDetailType.MOBNUM);
					payer.actype = map.get(AccountDetailType.ACTYPE);
				}
			}
		}
		
		if (payerType.getInfo() != null) {
			if (payerType.getInfo().getIdentity() != null) {
				var identity = payerType.getInfo().getIdentity();
				if (identity.getId() != null)
					payer.identityId = identity.getId();
				if (identity.getType() != null)
					payer.identityType = identity.getType().value();
				if (identity.getVerifiedName() != null)
					payer.identityVerifiedName = identity.getVerifiedName();

			}
			if (payerType.getInfo().getIdentity().getId().contains("|")) {
				payer.acifsc = payerType.getInfo().getIdentity().getId()
						.substring(payerType.getInfo().getIdentity().getId().indexOf("|") + 1);
				payer.acnum = payerType.getInfo().getIdentity().getId()
						.substring(0,payerType.getInfo().getIdentity().getId().indexOf("|"));
			}
			if (payerType.getInfo().getRating() != null)
				payer.ratingVerifiedAddress = payerType.getInfo().getRating().getValue();
		}
		return payer;
	}

	private static DeviceInfo addDevice(olivecrypto.imps.udir.DeviceType deviceType) {
		DeviceInfo deviceInfo = new DeviceInfo();
		Map<olivecrypto.imps.udir.DeviceTagNameType, String> map = getDeviceMap1(deviceType.getTag());
		deviceInfo.app = map.get(olivecrypto.imps.udir.DeviceTagNameType.APP);
		deviceInfo.mobile = map.get(olivecrypto.imps.udir.DeviceTagNameType.MOBILE);
		deviceInfo.ip = map.get(olivecrypto.imps.udir.DeviceTagNameType.IP);
		deviceInfo.id = map.get(olivecrypto.imps.udir.DeviceTagNameType.ID);
		deviceInfo.location = map.get(olivecrypto.imps.udir.DeviceTagNameType.LOCATION);
		deviceInfo.os = map.get(olivecrypto.imps.udir.DeviceTagNameType.OS);
		deviceInfo.type = getChannel(map.get(olivecrypto.imps.udir.DeviceTagNameType.TYPE));
		deviceInfo.telecom = map.get(olivecrypto.imps.udir.DeviceTagNameType.TELECOM);
		deviceInfo.cardAccIdCode = map.get(olivecrypto.imps.udir.DeviceTagNameType.CARD_ACC_ID_CODE);
		deviceInfo.cardAccTrId = map.get(olivecrypto.imps.udir.DeviceTagNameType.CARD_ACCP_TR_ID);
		return deviceInfo;
	}

	private static DeviceInfo addDevice(DeviceType device) {
		DeviceInfo deviceInfo = new DeviceInfo();
		Map<DeviceTagNameType, String> map = getDeviceMap(device.getTag());
		deviceInfo.app = map.get(DeviceTagNameType.APP);
		deviceInfo.mobile = map.get(DeviceTagNameType.MOBILE);
		deviceInfo.ip = map.get(DeviceTagNameType.IP);
		deviceInfo.id = map.get(DeviceTagNameType.ID);
		deviceInfo.location = map.get(DeviceTagNameType.LOCATION);
		deviceInfo.os = map.get(DeviceTagNameType.OS);
		deviceInfo.type = getChannel(map.get(DeviceTagNameType.TYPE));
		deviceInfo.telecom = map.get(DeviceTagNameType.TELECOM);
		deviceInfo.cardAccIdCode = map.get(DeviceTagNameType.CARD_ACC_ID_CODE);
		deviceInfo.cardAccTrId = map.get(DeviceTagNameType.CARD_ACCP_TR_ID);
		return deviceInfo;
	}
	public static Txn getTxn(PayTrans payTrans) {
		Txn txn = new Txn();
		txn.custRef = payTrans.getCustRef();
		txn.id = payTrans.getId();
		txn.initiationMode = payTrans.getInitiationMode();
		txn.note = payTrans.getNote();
		txn.purpose = payTrans.getPurpose();
		txn.refId = payTrans.getRefId();
		txn.refUrl = payTrans.getRefUrl();
		txn.ts = payTrans.getTs();
		txn.refCategory = payTrans.getRefCategory();
		if(payTrans.getType()!=null)
		txn.type = payTrans.getType().name();
		if (payTrans.getInitiatedBy() != null)
			txn.initiatedBy = payTrans.getInitiatedBy().name();
		txn.orgMsgId = payTrans.getOrgMsgId();
		if( payTrans.getOrgTxnId()!=null)
		txn.orgTxnId = payTrans.getOrgTxnId();
		if (payTrans.getSubType() != null)
			txn.subType = payTrans.getSubType().toString();
		if(payTrans.getOrgTxnAmt()!=null)
		txn.orgTxnAmt = payTrans.getOrgTxnAmt();
		if(payTrans.getOrgTxnAmt()!=null)
		txn.orgTxnDate = payTrans.getOrgTxnDate();
		if (payTrans.getSubType() != null)
			txn.subType = payTrans.getSubType().toString();
		if (payTrans.getRules() != null && payTrans.getRules().getRule() != null && !payTrans.getRules().getRule().isEmpty()) {
			RulesType.Rule rule = payTrans.getRules().getRule().get(0);
			txn.rules.put(rule.getName().name(), rule.getValue());
		}
		if (payTrans.getInitiatedBy() != null)
			txn.setInitiatedBy(payTrans.getInitiatedBy().name());
		if (payTrans.getValStart() != null)
			txn.setValStart(payTrans.getValStart());
		if (payTrans.getValEnd() != null)
			txn.setValEnd(payTrans.getValEnd());
		if (payTrans.getAction() != null)
			txn.setAction(payTrans.getAction().name());
//    if (txn2.getOrgChkTxnId() != null) doubt
		if (payTrans.getOrgTxnId() != null)
			txn.setOrgTxnId(payTrans.getOrgTxnId());
		if (payTrans.getOrgRespCode() != null)
			txn.setOrgRespCode(payTrans.getOrgRespCode());
		if (payTrans.getOrgRrn() != null)
			txn.setOrgRrn(payTrans.getOrgRrn());
		if(payTrans.getOrgTxnDate()!=null) {
			txn.setOrgTxnDate(payTrans.getOrgTxnDate());
		}
		if(payTrans.getAcquirerId() != null) {
			txn.setAcquirerId(payTrans.getAcquirerId());
		}
		return txn;
	}

	public static Head getHead(HeadType headType) {
		Head head = new Head();
		head.msgId = headType.getMsgId();
		head.orgId = headType.getOrgId();
		head.ts = headType.getTs();
		head.ver = headType.getVer();
		head.prodType = headType.getProdType();
		return head;
	}

	public static Head getHead(olivecrypto.imps.udir.HeadType headType) {
		Head head = new Head();
		head.msgId = headType.getMsgId();
		head.orgId = headType.getOrgId();
		head.ts = headType.getTs();
		head.ver = headType.getVer();
		head.prodType = headType.getProdType();
		return head;
	}
	
	public static Payee getPayee(PayeeType payeeType) {
		Payee payee = new Payee();
		payee.addr = payeeType.getAddr();
		payee.code = payeeType.getCode();
		payee.name = payeeType.getName();
		payee.seqNum = payeeType.getSeqNum();
		if (payeeType.getType() != null)
			payee.type = payeeType.getType().name();
		if (payeeType.getAmount() != null) {
			payee.amountValue = payeeType.getAmount().getValue();
			payee.amountCurr = payeeType.getAmount().getCurr();
		}
		if (payeeType.getAc() != null) {
			payee.acAddrType = payeeType.getAc().getAddrType().name();
			if (payeeType.getAc().getDetail() != null) {
				Map<AccountDetailType, String> map = getAcDetailMap(payeeType.getAc().getDetail());
				if (payeeType.getAc().getAddrType().equals(AddressType.ACCOUNT)
						|| map.get(AccountDetailType.ACNUM) != null) {
					payee.acnum = map.get(AccountDetailType.ACNUM);
					payee.acifsc = map.get(AccountDetailType.IFSC);
					payee.actype = map.get(AccountDetailType.ACTYPE);
				} else if (payeeType.getAc().getAddrType().equals(AddressType.MOBILE)
						|| map.get(AccountDetailType.MOBNUM) != null) {
					payee.mmid = map.get(AccountDetailType.MMID);
					payee.mobileNum = map.get(AccountDetailType.MOBNUM);
					payee.actype = map.get(AccountDetailType.ACTYPE);
				}
			}
		}
		if (payeeType.getDevice() != null)
			payee.setDevice(addDevice(payeeType.getDevice()));
		return payee;
	}

	public static Payee getPayeeudir(olivecrypto.imps.udir.Payee payeeType) {
		Payee payee = new Payee();
		payee.code = payeeType.getCode();
		payee.seqNum = payeeType.getSeqNum();
		if (payeeType.getType() != null)
			payee.type = payeeType.getType();
		if (payeeType.getAmount() != null) {
			payee.amountValue = payeeType.getAmount().getValue();
			payee.amountCurr = payeeType.getAmount().getCurr();
		}
		if (payeeType.getAc() != null) {
			payee.acAddrType = payeeType.getAc().getAddrType().name();
			if (payeeType.getAc().getDetail() != null) {
				Map<olivecrypto.imps.udir.AccountDetailType, String> map = getAcDetailMapudir(payeeType.getAc().getDetail());
				if (payeeType.getAc().getAddrType().equals(olivecrypto.imps.udir.AddressType.ACCOUNT)
						|| map.get(olivecrypto.imps.udir.AccountDetailType.ACNUM) != null) {
					payee.acnum = map.get(olivecrypto.imps.udir.AccountDetailType.ACNUM);
					payee.acifsc = map.get(olivecrypto.imps.udir.AccountDetailType.IFSC);
					payee.actype = map.get(olivecrypto.imps.udir.AccountDetailType.ACTYPE);
				} else if (payeeType.getAc().getAddrType().equals(olivecrypto.imps.udir.AddressType.MOBILE)
						|| map.get(olivecrypto.imps.udir.AccountDetailType.MOBNUM) != null) {
					payee.mmid = map.get(olivecrypto.imps.udir.AccountDetailType.MMID);
					payee.mobileNum = map.get(olivecrypto.imps.udir.AccountDetailType.MOBNUM);
				}
			}
		}
		return payee;
	}
	
	public static String toPaisa(String amount) {
		return MoneyUtil.toPaisa(amount);
	}

	public static String getSecureRandam6() {
		try {
			int min = 0;
			int max = 999999;
			SecureRandom secureRandom = SecureRandom.getInstance("SHA1PRNG");
			secureRandom.setSeed((new Date()).getTime());
			int range = max - min + 1;
			int randomValue = secureRandom.nextInt(range) + min;
			return "" + randomValue;
		} catch (Exception exception) {
			return null;
		}
	}

	public static String getLocalHostAddress() {
		try {
			return InetAddress.getLocalHost().getHostAddress();
		} catch (UnknownHostException unknownHostException) {
			return "127.0.0.1";
		}
	}

	public static RespTypeValAddrData getRespTypeVal(RespTypeValAddr resp) {
		RespTypeValAddrData resp1 = new RespTypeValAddrData();
		resp1.setCode(resp.getCode());
		resp1.setPType((resp.getPType() != null) ? resp.getPType() : null);
		resp1.setAccType(resp.getAccType());
		resp1.setIfsc(resp.getIFSC());
		resp1.setIin(resp.getIIN());
		resp1.setMerchant(resp.getMerchant());
		resp1.setType(resp.getType());
		resp1.setMaskName(resp.getMaskName());
		resp1.setVpId(resp.getAddr());
		resp1.setCmId((resp.getCmId() != null) ? resp.getCmId() : null);
		resp1.setErrCode((resp.getErrCode() != null) ? resp.getErrCode() : null);
	    resp1.setResult(ResultType.valueOf((resp.getResult() != null) ? resp.getResult() : null));
		return resp1;
	}

	public static Resp getResp(RespPay.Resp resp) {
		Resp respd = new Resp();
		respd.reqMsgId = resp.getReqMsgId();
		respd.result = resp.getResult().name();
		if(resp.getErrCode() != null) {
			respd.errorCode = resp.getErrCode();
		}
		respd.ref = getRespRef(resp);
		// Bulk Payments (TSD 4.2.2) - null/unset for existing single-payee callers.
		respd.totalCount = resp.getTotalCount();
		respd.successCount = resp.getSuccessCount();
		respd.failureCount = resp.getFailureCount();
		respd.deemedCount = resp.getDeemedCount();
		respd.totalAmount = resp.getTotalAmount();
		respd.successAmount = resp.getSuccessAmount();
		respd.failureAmount = resp.getFailureAmount();
		respd.deemedAmount = resp.getDeemedAmount();
		return respd;
	}

	private static List<Ref> getRespRef(RespPay.Resp resp) {
		List<Ref> refList = new ArrayList<Ref>();
		for(olivecrypto.imps.msg.Ref resp1 : resp.getRef()) {
			Ref ref = new Ref();
			ref.setIFSC(resp1.getIFSC());
			ref.setAccType(resp1.getAccType().name());
			ref.setAddr(resp1.getAddr());
			ref.setSettAmount(resp1.getSettAmount());
			ref.setApprovalNum(resp1.getApprovalNum());
			ref.setSeqNum(resp1.getSeqNum());
			ref.setCode(resp1.getCode());
			ref.setRegName(resp1.getRegName());
			ref.setAcNum(resp1.getAcNum());
			ref.setType(resp1.getType().name());
			ref.setRespCode(resp1.getRespCode());
			// Bulk Payments (TSD 4.2.2/4.4.2) - unset/null for existing single-payee callers.
			ref.setPayeeTxnId(resp1.getPayeeTxnId());
			ref.setPayeeRef(resp1.getPayeeRef());
			ref.setErrCode(resp1.getErrCode());
			ref.setRespMsg(resp1.getRespMsg());
			refList.add(ref);
		}
		return refList;
	}

	public static Resp getChkTxnResp(RespChkTxn.Resp resp) {
		Resp respd = new Resp();
		respd.reqMsgId = resp.getReqMsgId();
		respd.result = resp.getResult();
		if(resp.getErrCode() != null) {
			respd.errorCode = resp.getErrCode();
		}
		respd.ref = getChkTxnRespRef(resp);
		return respd;
	}

	private static List<Ref> getChkTxnRespRef(RespChkTxn.Resp resp) {
		List<Ref> refList = new ArrayList<Ref>();
		for(olivecrypto.imps.msg.Ref msgref : resp.getRef()) {
			Ref ref = new Ref();
			ref.setIFSC(msgref.getIFSC());
			ref.setAccType(msgref.getAccType().name());
			ref.setAddr(msgref.getAddr());
			ref.setSettAmount(msgref.getSettAmount());
			ref.setApprovalNum(msgref.getApprovalNum());
			ref.setSeqNum(msgref.getSeqNum());
			ref.setCode(msgref.getCode());
			ref.setRegName(msgref.getRegName());
			ref.setAcNum(msgref.getAcNum());
			if (StringUtils.isNotBlank(msgref.getPayeeTxnId()) && StringUtils.isNotBlank(msgref.getPayeeRef())) {
				ref.setPayeeTxnId(msgref.getPayeeTxnId());
				ref.setPayeeRef(msgref.getPayeeRef());
				ref.setRespCode(msgref.getRespCode());
				ref.setRegName(StringUtils.isNotBlank(msgref.getRegName())?msgref.getRegName():"");
			}
			ref.setType(msgref.getType().name());
			refList.add(ref);
		}
		return refList;
	}
	
	public static String getRRN(String stan) {
		stan = zeroPad(stan, 8);
		String jd = DateUtil.getJulianDate(new Date());
		return jd + jd;
	}

	public static String zeroPad(String s, int len) {
		StringBuilder builder = new StringBuilder(s);
		while (builder.length() < len)
			builder.insert(0, '0');
		return builder.toString();
	}

	
	public static RespAccPvdListData getAccPvdList(RespListAccPvd resp) {
	    RespAccPvdListData respAccPvdListData = new RespAccPvdListData();
	    List<RespAccPvd> listProvidersApi = new ArrayList<>();

	    if (resp == null) {
	        return respAccPvdListData;
	    }
	    if (resp.getAccPvdList() == null || resp.getAccPvdList().getAccPvd() == null) {
	        return respAccPvdListData;
	    }

	    List<AccPvd> listProviders = resp.getAccPvdList().getAccPvd();
	    for (AccPvd provider : listProviders) {
	        if (provider == null) continue;
	        if (provider.getIin() == null || provider.getIin().isEmpty()) {
	            log.info("Iin is null : {} ", provider != null ? provider.getName() : "null-provider");
	            continue;
	        }

	        String ifscRaw = provider.getIfsc();
	        if (ifscRaw == null || ifscRaw.isEmpty()) {
	            RespAccPvd p = mapProviderToResp(provider, "");
	            listProvidersApi.add(p);
	            continue;
	        }

	        String[] ifscArr = ifscRaw.split("\\|");
	        for (String ifsc : ifscArr) {
	            if (ifsc == null) continue;
	            String trimmed = ifsc.trim();
	            if (trimmed.length() == 4 || trimmed.length() == 11) {
	                RespAccPvd p = mapProviderToResp(provider, trimmed);
	                listProvidersApi.add(p);
	            }
	        }
	    }

	    respAccPvdListData.setRespAccPvd(listProvidersApi);
	    return respAccPvdListData;
	}

	/**AccPvd active="Y" bankCode="ARB" featureSupported="01" ifsc="SBIN0RRARGB" iin="818200" lastModifedTs="2026-03-27T01:52:21+05:30"
	 *  name="ARUNACHAL PRADESH RURAL BANK" prods="IMPS" spocEmail="" spocName="" spocPhone="" url="">
    <VersionSupported>
    <Version description="ITS A 2.0 BASE VERSION" mandatory="true" no="2.0"/>
</VersionSupported>
</AccPvd
*/
	private static RespAccPvd mapProviderToResp(AccPvd provider, String ifsc) {
	    RespAccPvd respAccPvd = new RespAccPvd();
	    respAccPvd.setName(provider.getName() != null ? provider.getName() : "");
	    respAccPvd.setIin(provider.getIin() != null ? provider.getIin() : "");
	    respAccPvd.setIfsc(ifsc != null ? ifsc : "");
	    respAccPvd.setActive(provider.getActive() != null && provider.getActive().value() != null ?
	            provider.getActive().value() : "");
	    respAccPvd.setUrl(provider.getUrl() != null ? provider.getUrl() : "");
	    respAccPvd.setSpocName(provider.getSpocName() != null ? provider.getSpocName() : "");
	    respAccPvd.setSpocEmail(provider.getSpocEmail() != null ? provider.getSpocEmail() : "");
	    respAccPvd.setSpocPhone(provider.getSpocPhone() != null ? provider.getSpocPhone() : "");
	    respAccPvd.setProds(provider.getProds() != null ? provider.getProds() : "");
	    respAccPvd.setLastModifiedTs(provider.getLastModifedTs() != null ? provider.getLastModifedTs() : "");
	    return respAccPvd;
	}

	public static Map<AccountDetailType, String> getAcDetailMap(List<AccountType.Detail> tag) {
		final Map<AccountDetailType, String> map = new HashMap<>();
		tag.forEach(new Consumer<AccountType.Detail>() {
			public void accept(AccountType.Detail t) {
				map.put(t.getName(), t.getValue());
			}
		});
		return map;
	}
	
	public static Map<olivecrypto.imps.udir.AccountDetailType, String> getAcDetailMapudir(List<olivecrypto.imps.udir.AccountType.Detail> tag) {
		final Map<olivecrypto.imps.udir.AccountDetailType, String> map = new HashMap<>();
		tag.forEach(new Consumer<olivecrypto.imps.udir.AccountType.Detail>() {
			public void accept(olivecrypto.imps.udir.AccountType.Detail t) {
				map.put(t.getName(), t.getValue());
			}
		});
		return map;
	}


	public static Map<AccountDetailType, String> getBeneAcDetailMap(List<AccountType> listAcType) {
		final Map<AccountDetailType, String> acNum = new HashMap<>();
		for (AccountType accountType : listAcType) {
			List<Detail> dets = accountType.getDetail();
			for (Detail det : dets) {
				acNum.put(det.getName(), det.getValue());
			}
		}
		return acNum;
	}
	
	public static String getChannel(String channel) {
		try {
			if (channel != null && !channel.trim().isEmpty() && (channel.equals("USSD") || channel.equals("USDC")))
				return "USSD";
			return channel !=null ? channel : "MOB";
		} catch (Exception e) {
			log.error("Exception {}", e.getMessage());
			return "MOB";
		}
	}

	public static Map<olivecrypto.imps.udir.DeviceTagNameType, String> getDeviceMap1(List<olivecrypto.imps.udir.DeviceType.Tag> tag) {
		final Map<olivecrypto.imps.udir.DeviceTagNameType, String> map = new HashMap<>();
		tag.forEach(new Consumer<olivecrypto.imps.udir.DeviceType.Tag>() {
			public void accept(olivecrypto.imps.udir.DeviceType.Tag t) {
				map.put(t.getName(), t.getValue());
			}
		});
		return map;
	}
	
	public static Map<DeviceTagNameType, String> getDeviceMap(List<DeviceType.Tag> tag) {
		final Map<DeviceTagNameType, String> map = new HashMap<>();
		tag.forEach(new Consumer<DeviceType.Tag>() {
			public void accept(DeviceType.Tag t) {
				map.put(t.getName(), t.getValue());
			}
		});
		return map;
	}

	public static Txn getTxn(olivecrypto.imps.udir.Txn udirTxn) {
		Txn txn = new Txn();
		txn.custRef = udirTxn.getOrgRrn();
		txn.id = udirTxn.getId();
		txn.note = udirTxn.getNote();
		txn.refUrl = udirTxn.getRefUrl();
		txn.ts = udirTxn.getTs();
		if(udirTxn.getType() != null) {
			txn.type = udirTxn.getType();
		}
		if (udirTxn.getSubType() != null) {
			txn.subType = udirTxn.getSubType().toString();
		}
		if(udirTxn.getOrgTxnDate()!=null) {
			txn.orgTxnDate = udirTxn.getOrgTxnDate();
		}
		if(udirTxn.getOrgTxnAmt()!=null) {
			txn.orgTxnDate = udirTxn.getOrgTxnAmt();
		}
		if (udirTxn.getSubType() != null) {
			txn.subType = udirTxn.getSubType().toString();
		}
		if(udirTxn.getAccountNumber() != null) {
			txn.accountNumber = udirTxn.getAccountNumber();
		}
		
		if(udirTxn.getMmid() != null) {
			txn.mmid = udirTxn.getMmid();
		}
		
		if(udirTxn.getIfscCode() != null) {
			txn.ifsc = udirTxn.getIfscCode();
		}
		
		if(udirTxn.getMobileNumber() != null) {
			txn.mobileNumber = udirTxn.getMobileNumber();
		}
		if(udirTxn.getAcquirerId() != null) {
			txn.acquirerId = udirTxn.getAcquirerId();
		}
		if (udirTxn.getOrgRrn() != null)
			txn.setOrgRrn(udirTxn.getOrgRrn());
		if(udirTxn.getOrgTranType() != null) {
			txn.orgTranType = udirTxn.getOrgTranType();
		}
		return txn;
	}

	public static Payer getPayer(olivecrypto.imps.udir.Payer payerType) {
		Payer payer = new Payer();
		payer.addr = payerType.getAddr();
		payer.code = payerType.getCode();
		payer.name = payerType.getName();
		payer.seqNum = payerType.getSeqNum();
		if (payerType.getType() != null)
			payer.type = payerType.getType();
		if (payerType.getDevice() != null)
			payer.setDevice(addDevice(payerType.getDevice()));
		if (payerType.getAmount() != null) {
			payer.amountValue = payerType.getAmount().getValue();
			payer.amountCurr = payerType.getAmount().getCurr();
		}
		if (payerType.getAc() != null) {
			payer.acAddrType = payerType.getAc().getAddrType().name();
			if (payerType.getAc().getDetail() != null) {
				Map<olivecrypto.imps.udir.AccountDetailType, String> map = getAcDetailMapudir(payerType.getAc().getDetail());
				if (payerType.getAc().getAddrType().equals(olivecrypto.imps.udir.AddressType.ACCOUNT)
						|| map.get(olivecrypto.imps.udir.AccountDetailType.ACNUM) != null) {
					payer.acnum = map.get(olivecrypto.imps.udir.AccountDetailType.ACNUM);
					payer.acifsc = map.get(olivecrypto.imps.udir.AccountDetailType.IFSC);
					payer.actype = map.get(olivecrypto.imps.udir.AccountDetailType.ACTYPE);
				} else if (AddressType.MOBILE.name().equals(payerType.getAc().getAddrType().name())
						|| map.get(olivecrypto.imps.udir.AccountDetailType.MOBNUM) != null) {
					payer.mmid = map.get(olivecrypto.imps.udir.AccountDetailType.MMID);
					payer.mobnum = map.get(olivecrypto.imps.udir.AccountDetailType.MOBNUM);
				}
			}
		}

		if(payerType.getInfo()!=null) {
			if(payerType.getInfo().getIdentity()!=null) {
				var identity=payerType.getInfo().getIdentity();
				if(identity.getId()!=null)
					payer.identityId=identity.getId();
				if(identity.getType()!=null)
					payer.identityType=identity.getType().value();
				if(identity.getVerifiedName()!=null)
					payer.identityVerifiedName=identity.getVerifiedName();
				
			}
			
			if(payerType.getInfo().getRating()!=null)
				payer.ratingVerifiedAddress=payerType.getInfo().getRating().getValue();
		}
		return payer;
	}
}
