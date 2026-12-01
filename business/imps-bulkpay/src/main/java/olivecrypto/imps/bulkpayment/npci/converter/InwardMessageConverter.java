package olivecrypto.imps.bulkpayment.npci.converter;

import java.util.List;
import java.util.stream.Collectors;
import org.npci.upi.schema.RefType;
import org.npci.upi.schema.RespChkTxn;
import org.npci.upi.schema.RespPay;

import olivecrypto.imps.bulkpayment.api.ChkTxnRespData;
import olivecrypto.imps.bulkpayment.api.PayRespData;
import olivecrypto.imps.bulkpayment.vo.ResponseBeneDetails;

public class InwardMessageConverter {
	
	public static PayRespData convert(RespPay response) {
		
		PayRespData payRespData=new PayRespData();

		try {
			payRespData.setMsgId(response.getHead().getMsgId());
			payRespData.setTxnid(response.getTxn().getId());
			payRespData.setStan(response.getTxn().getRefId());
			payRespData.setRrn(response.getTxn().getCustRef());
			org.npci.upi.schema.RespPay.Resp resp=response.getResp();
			payRespData.setResult(resp.getResult().value());
			payRespData.setReqMsgId(resp.getReqMsgId());
			
			List<ResponseBeneDetails> collect = null;
		
			if(resp.getResult().value().equalsIgnoreCase("SUCCESS")) {
				collect = resp.getRef().stream().filter(ref -> ref.getType().equals(RefType.PAYEE)).map(payee -> {
					ResponseBeneDetails respBeneDetail = new ResponseBeneDetails();
					respBeneDetail.setBeneApprovalNum(payee.getApprovalNum());
					respBeneDetail.setRespCode(payee.getRespCode());
					respBeneDetail.setBeneName(payee.getRegName());
					respBeneDetail.setSeqNum(payee.getSeqNum());
					respBeneDetail.setAmount(payee.getSettAmount());
					respBeneDetail.setBeneAccNum(payee.getAcNum());
					return respBeneDetail;
				}).collect(Collectors.toList());
				
				resp.getRef().stream().filter(ref -> ref.getType().equals(RefType.PAYER)).forEach(refPayer -> {
					payRespData.setRemiAc(refPayer.getAcNum());
					
					String remitype;
					try {
						remitype = refPayer.getAccType().value();
					} catch (Exception e) {
						remitype= "SAVINGS";
					}
					
					payRespData.setRemiAcType(remitype);
					payRespData.setRemiIfsc(refPayer.getIFSC());
				});
				
			}else if(resp.getResult().value().equalsIgnoreCase("FAILURE")) {
				
				collect = resp.getRef().stream().filter(ref -> ref.getType().equals(RefType.PAYEE)).map(refPayee -> {
					ResponseBeneDetails respBeneDetail = new ResponseBeneDetails();
					respBeneDetail.setBeneApprovalNum(refPayee.getApprovalNum());
					respBeneDetail.setBeneAcType(refPayee.getAccType().value());
					respBeneDetail.setSeqNum(refPayee.getSeqNum());
					respBeneDetail.setAmount(refPayee.getSettAmount());
					if(null!=refPayee.getRespCode()&&!refPayee.getRespCode().isEmpty())
						respBeneDetail.setRespCode(refPayee.getRespCode());
					else
						respBeneDetail.setRespCode(resp.getErrCode());
					return respBeneDetail;
				}).collect(Collectors.toList());
				
				resp.getRef().stream().filter(ref -> ref.getType().equals(RefType.PAYER)).forEach(refPayer -> {
					payRespData.setRemiAc(refPayer.getAcNum());
					
					String remitype;
					try {
						remitype = refPayer.getAccType().value();
					} catch (Exception e) {
						remitype= "SAVINGS";
					}
					
					payRespData.setRemiAcType(remitype);
					payRespData.setRemiIfsc(refPayer.getIFSC());
				});
				
			}else if(resp.getResult().value().equalsIgnoreCase("DEEMED")) {
				collect = resp.getRef().stream().filter(ref -> ref.getType().equals(RefType.PAYEE)).map(refPayee -> {
					ResponseBeneDetails respBeneDetail = new ResponseBeneDetails();
					respBeneDetail.setRespCode("91");
					respBeneDetail.setSeqNum(refPayee.getSeqNum());
					respBeneDetail.setAmount(refPayee.getSettAmount());
					return respBeneDetail;
				}).collect(Collectors.toList());
				
				resp.getRef().stream().filter(ref -> ref.getType().equals(RefType.PAYER)).forEach(refPayer -> {
					payRespData.setRemiAc(refPayer.getAcNum());
				});
				
			}else if(resp.getResult().value().equalsIgnoreCase("PARTIAL")) {
				
				collect = resp.getRef().stream().filter(ref -> ref.getType().equals(RefType.PAYEE)).map(payee -> {
					ResponseBeneDetails respBeneDetail = new ResponseBeneDetails();
					respBeneDetail.setBeneApprovalNum(payee.getApprovalNum());
					respBeneDetail.setRespCode(payee.getRespCode());
					respBeneDetail.setBeneName(payee.getRegName());
					respBeneDetail.setSeqNum(payee.getSeqNum());
					respBeneDetail.setAmount(payee.getSettAmount());
					return respBeneDetail;
				}).collect(Collectors.toList());
				
				resp.getRef().stream().filter(ref -> ref.getType().equals(RefType.PAYER)).forEach(refPayer -> {
					payRespData.setRemiAc(refPayer.getAcNum());
					
					String remitype;
					try {
						remitype = refPayer.getAccType().value();
					} catch (Exception e) {
						remitype= "SAVINGS";
					}
					
					payRespData.setRemiAcType(remitype);
					payRespData.setRemiIfsc(refPayer.getIFSC());
				});
				
			}else {
				
				collect = resp.getRef().stream().filter(ref -> ref.getType().equals(RefType.PAYEE)).map(refPayee -> {
					ResponseBeneDetails respBeneDetail = new ResponseBeneDetails();
					respBeneDetail.setRespCode("91");
					respBeneDetail.setSeqNum(refPayee.getSeqNum());
					return respBeneDetail;
				}).collect(Collectors.toList());
				
				resp.getRef().stream().filter(ref -> ref.getType().equals(RefType.PAYER)).forEach(refPayer -> {
					payRespData.setRemiAc(refPayer.getAcNum());
				});
				
			}
			
			payRespData.setResponseBeneDetails(collect);
			
		} catch (Exception e) {
			System.out.println("Exception convert");
			e.printStackTrace();		
		}
		return payRespData;
	}
	
	public static ChkTxnRespData convert(RespChkTxn response) {
		ChkTxnRespData payRespData=new ChkTxnRespData();
		payRespData.setMsgId(response.getHead().getMsgId());
		payRespData.setTxnid(response.getTxn().getId());
		
		org.npci.upi.schema.RespChkTxn.Resp resp=response.getResp();
		payRespData.setResult(resp.getResult());
		payRespData.setReqMsgId(resp.getReqMsgId());
		payRespData.setRrn(response.getTxn().getCustRef());
		payRespData.setStan(response.getTxn().getRefId());
		
		List<ResponseBeneDetails> collect = null;
		
		if(resp.getResult().equalsIgnoreCase("SUCCESS")) {
			collect = resp.getRef().stream().filter(ref -> ref.getType().equals(RefType.PAYEE)).map(payee -> {
				
				ResponseBeneDetails respBeneDetail = new ResponseBeneDetails();
				respBeneDetail.setBeneApprovalNum(payee.getApprovalNum());
				respBeneDetail.setRespCode(payee.getRespCode());
				respBeneDetail.setBeneName(payee.getRegName());
				respBeneDetail.setSeqNum(payee.getSeqNum());
				respBeneDetail.setPayeeRRN(payee.getPayeeRef());
				return respBeneDetail;
			}).collect(Collectors.toList());
			
		}else if(resp.getResult().equalsIgnoreCase("FAILURE")) {
			
			collect = resp.getRef().stream().filter(ref -> ref.getType().equals(RefType.PAYEE)).map(refPayee -> {
				
				ResponseBeneDetails respBeneDetail = new ResponseBeneDetails();
				respBeneDetail.setBeneApprovalNum(refPayee.getApprovalNum());
				respBeneDetail.setPayeeRRN(refPayee.getPayeeRef());
				respBeneDetail.setSeqNum(refPayee.getSeqNum());
				
				if(null!=refPayee.getRespCode()&&!refPayee.getRespCode().isEmpty())
					respBeneDetail.setRespCode(refPayee.getRespCode());
				else
					respBeneDetail.setRespCode(resp.getErrCode());
				return respBeneDetail;
			}).collect(Collectors.toList());
			
		}else if(resp.getResult().equalsIgnoreCase("DEEMED")) {
			
			collect = resp.getRef().stream().filter(ref -> ref.getType().equals(RefType.PAYEE)).map(refPayee -> {
				
				ResponseBeneDetails respBeneDetail = new ResponseBeneDetails();
				respBeneDetail.setRespCode(refPayee.getRespCode());
				respBeneDetail.setSeqNum(refPayee.getSeqNum());
				respBeneDetail.setPayeeRRN(refPayee.getPayeeRef());
				
				return respBeneDetail;		
			}).collect(Collectors.toList());
			
		}else if(resp.getResult().equalsIgnoreCase("PARTIAL")) {
			
			collect = resp.getRef().stream().filter(ref -> ref.getType().equals(RefType.PAYEE)).map(refPayee -> {
				
				ResponseBeneDetails respBeneDetail = new ResponseBeneDetails();
				
				respBeneDetail.setBeneApprovalNum(refPayee.getApprovalNum());
				respBeneDetail.setRespCode(refPayee.getRespCode());
				respBeneDetail.setBeneName(refPayee.getRegName());
				respBeneDetail.setSeqNum(refPayee.getSeqNum());
				respBeneDetail.setPayeeRRN(refPayee.getPayeeRef());
				
				return respBeneDetail;
			}).collect(Collectors.toList());
			
		}else {
			
			collect = resp.getRef().stream().filter(ref -> ref.getType().equals(RefType.PAYEE)).map(refPayee -> {
				
				ResponseBeneDetails respBeneDetail = new ResponseBeneDetails();
				
				respBeneDetail.setRespCode(refPayee.getRespCode());
				respBeneDetail.setSeqNum(refPayee.getSeqNum());
				respBeneDetail.setPayeeRRN(refPayee.getPayeeRef());
				
				return respBeneDetail;
			}).collect(Collectors.toList());
			
		}
		
 		return payRespData;
	}
}
