package olivecrypto.imps.bulkpayment.util;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import olivecrypto.imps.bulkpayment.api.ChkTxnRespData;
import olivecrypto.imps.bulkpayment.api.PayRespData;
import olivecrypto.imps.bulkpayment.exception.IMPSResponseCode;
import olivecrypto.imps.bulkpayment.model.TranLogOutward;
import olivecrypto.imps.bulkpayment.vo.CheckStatusApiRequest;
import olivecrypto.imps.bulkpayment.vo.CheckStatusApiResponse;
import olivecrypto.imps.bulkpayment.vo.PaymentRequest;
import olivecrypto.imps.bulkpayment.vo.PaymentResponse;
import olivecrypto.imps.bulkpayment.vo.ResponseBeneDetailsP2A;

public class ResponseUtil {

	public static PaymentResponse<ResponseBeneDetailsP2A> sendJsonResponse(String cbsRespCode, String rrn, Date txnDate,
			PaymentRequest paymentRequest, PayRespData payRespData) {

		String cbsMsg = null;
		if ((null != cbsRespCode) && "000".equals(cbsRespCode)) {
			cbsMsg = "Success";
		} else if ((null != cbsRespCode) && !"000".equals(cbsRespCode)) {
			cbsMsg = "Failure";
		}

		PaymentResponse<ResponseBeneDetailsP2A> response = new PaymentResponse<>();

		try {

			response.setRequestId(paymentRequest.getRequestId());
			response.setTxnDate(null != txnDate ?  txnDate.toString() : new Date().toString());
			response.setCbsStatus(cbsMsg);
			response.setCbsResponseCode(cbsRespCode);
			response.setRrn(rrn);

			List<ResponseBeneDetailsP2A> respListBeneDetailsP2A = null;

			if (null == payRespData) {
				System.out.println("Is null");
				respListBeneDetailsP2A = paymentRequest.getBeneficiaryDetails().stream().map(b -> {
					ResponseBeneDetailsP2A beneRespP2A = new ResponseBeneDetailsP2A();

					beneRespP2A.setBeneficiaryAccNo(b.getBeneficiaryAccNo());
					beneRespP2A.setNpciResponseCode(IMPSResponseCode.TIMEOUT.getCode());
					beneRespP2A.setNpciStatus(IMPSResponseCode.TIMEOUT.getDesc());

					return beneRespP2A;
				}).collect(Collectors.toList());
			} else {
				System.out.println("100 :: " + 100);
				List<ResponseBeneDetailsP2A> respListBeneP2A = new ArrayList<ResponseBeneDetailsP2A>();

				payRespData.getResponseBeneDetails().forEach(respBene -> {
					if ("00".equals(respBene.getRespCode())) {
						// setting each beneficiary response after npci response
						ResponseBeneDetailsP2A respBenedetail = new ResponseBeneDetailsP2A();
						respBenedetail.setNpciResponseCode(respBene.getRespCode());
						respBenedetail.setBeneficiaryAccNo(respBene.getBeneAccNum());
						respBenedetail.setBeneficiaryName(respBene.getBeneName());
						respBenedetail.setNpciStatus("SUCCESS");
						respBenedetail.setSeqNum(respBene.getSeqNum());
						respListBeneP2A.add(respBenedetail);

					} else if ("91".equals(respBene.getRespCode())) {

						// setting each beneficiary response after npci response
						ResponseBeneDetailsP2A respBenedetail = new ResponseBeneDetailsP2A();
						respBenedetail.setNpciResponseCode(respBene.getRespCode());
						respBenedetail.setBeneficiaryAccNo(respBene.getBeneAccNum());
						respBenedetail.setNpciStatus("TIMED OUT");
						respBenedetail.setSeqNum(respBene.getSeqNum());

						respListBeneP2A.add(respBenedetail);

					} else {

						// setting each beneficiary response after npci response
						ResponseBeneDetailsP2A respBenedetail = new ResponseBeneDetailsP2A();
						respBenedetail.setNpciResponseCode(respBene.getRespCode());
						respBenedetail.setBeneficiaryAccNo(respBene.getBeneAccNum());
						respBenedetail.setNpciStatus("FAILURE");
						respBenedetail.setSeqNum(respBene.getSeqNum());

						respListBeneP2A.add(respBenedetail);
					}
				});

				respListBeneDetailsP2A = respListBeneP2A;
			}

			response.setResponseBeneficiaryDetails(respListBeneDetailsP2A);

			String txnMsg = "Transaction Timed Out";

			if (null != respListBeneDetailsP2A) {
				boolean allMatched = respListBeneDetailsP2A.stream().map(resCode -> resCode.getNpciResponseCode())
						.allMatch(res -> res.contains("00"));
				if (allMatched) {
					txnMsg = "Transaction Successful";
				} else {
					boolean yes = respListBeneDetailsP2A.stream().map(resCode -> resCode.getNpciResponseCode())
							.anyMatch(res -> res.contains("00"));
					if (yes) {
						txnMsg = "Partially Transaction Successful";
					} else {
						txnMsg = "Transaction Timed Out";
					}
				}

			}

			response.setMessageHeader(txnMsg);

		} catch (Exception e) {
			System.out.println("Error while creating response for channel :: " + rrn);
			e.printStackTrace();
		}
		return response;
	}

	public static PaymentResponse<ResponseBeneDetailsP2A> sendFailJsonResponse(String cbsRespCode, String rrn,
			PaymentRequest channelRequest) {

		PaymentResponse<ResponseBeneDetailsP2A> response = new PaymentResponse<>();

		response.setRequestId(channelRequest.getRequestId());
		response.setTxnDate(new Date().toString());
		response.setCbsStatus(cbsRespCode.equals("000") ? "success" : "failure");
		response.setCbsResponseCode(cbsRespCode);
		response.setRrn(rrn);

		List<ResponseBeneDetailsP2A> respListBeneDetailsP2A = null;

		respListBeneDetailsP2A = channelRequest.getBeneficiaryDetails().stream().map(b -> {
			ResponseBeneDetailsP2A beneRespP2A = new ResponseBeneDetailsP2A();

			beneRespP2A.setBeneficiaryAccNo(b.getBeneficiaryAccNo());
			beneRespP2A.setNpciResponseCode(cbsRespCode);
			beneRespP2A.setNpciStatus(cbsRespCode.equals("000") ? "success" : "failure");

			return beneRespP2A;
		}).collect(Collectors.toList());

		return response;
	}

	public static CheckStatusApiResponse<ResponseBeneDetailsP2A> sendCheckStatusChannelResponse(String rrn,
			CheckStatusApiRequest apiRequest, ChkTxnRespData chkTxnRespData) {

		CheckStatusApiResponse<ResponseBeneDetailsP2A> response = new CheckStatusApiResponse<>();

		try {

			response.setRequestId(apiRequest.getRequestId());
			response.setTxnDate(new Date().toString());
			response.setParentRRN(rrn);

			List<ResponseBeneDetailsP2A> respListBeneDetailsP2A = null;

			if (null != chkTxnRespData) {
				System.out.println("100 :: " + 100);
				List<ResponseBeneDetailsP2A> respListBeneP2A = new ArrayList<ResponseBeneDetailsP2A>();

				chkTxnRespData.getResponseBeneDetails().forEach(respBene -> {
					if ("00".equals(respBene.getRespCode())) {
						// setting each beneficiary response after npci response
						ResponseBeneDetailsP2A respBenedetail = new ResponseBeneDetailsP2A();
						respBenedetail.setNpciResponseCode(respBene.getRespCode());
						respBenedetail.setBeneficiaryAccNo(respBene.getBeneAccNum());
						respBenedetail.setBeneficiaryName(respBene.getBeneName());
						respBenedetail.setNpciStatus("SUCCESS");
						respBenedetail.setSeqNum(respBene.getSeqNum());
						respListBeneP2A.add(respBenedetail);

					} else if ("91".equals(respBene.getRespCode())) {

						// setting each beneficiary response after npci response
						ResponseBeneDetailsP2A respBenedetail = new ResponseBeneDetailsP2A();
						respBenedetail.setNpciResponseCode(respBene.getRespCode());
						respBenedetail.setBeneficiaryAccNo(respBene.getBeneAccNum());
						respBenedetail.setNpciStatus("TIMED OUT");
						respBenedetail.setSeqNum(respBene.getSeqNum());

						respListBeneP2A.add(respBenedetail);

					} else {

						// setting each beneficiary response after npci response
						ResponseBeneDetailsP2A respBenedetail = new ResponseBeneDetailsP2A();
						respBenedetail.setNpciResponseCode(respBene.getRespCode());
						respBenedetail.setBeneficiaryAccNo(respBene.getBeneAccNum());
						respBenedetail.setNpciStatus("FAILURE");
						respBenedetail.setSeqNum(respBene.getSeqNum());

						respListBeneP2A.add(respBenedetail);
					}
				});

				respListBeneDetailsP2A = respListBeneP2A;
			}

			response.setResponseBeneficiaryDetails(respListBeneDetailsP2A);

			String txnMsg = "Transaction Timed Out";

			if (null != respListBeneDetailsP2A) {
				boolean allMatched = respListBeneDetailsP2A.stream().map(resCode -> resCode.getNpciResponseCode())
						.allMatch(res -> res.contains("00"));
				if (allMatched) {
					txnMsg = "Transaction Successful";
				} else {
					boolean yes = respListBeneDetailsP2A.stream().map(resCode -> resCode.getNpciResponseCode())
							.anyMatch(res -> res.contains("00"));
					if (yes) {
						txnMsg = "Partially Transaction Successful";
					} else {
						txnMsg = "Transaction Timed Out";
					}
				}

			}

			response.setMessageHeader(txnMsg);

		} catch (Exception e) {
			System.out.println("Error while creating chkTxn response for channel :: " + rrn);
			e.printStackTrace();
		}
		return response;
	}

	public static CheckStatusApiResponse<ResponseBeneDetailsP2A> sendTimeoutCheckStatusChannelResponse(String rrn,
			CheckStatusApiRequest apiRequest, List<TranLogOutward> trLogList) {

		CheckStatusApiResponse<ResponseBeneDetailsP2A> response = new CheckStatusApiResponse<>();

		try {

			response.setRequestId(apiRequest.getRequestId());
			response.setTxnDate(new Date().toString());
			response.setParentRRN(rrn);

			List<ResponseBeneDetailsP2A> respListBeneDetailsP2A = null;

			if (null != trLogList) {
				System.out.println("100 :: " + 100);
				List<ResponseBeneDetailsP2A> respListBeneP2A = new ArrayList<ResponseBeneDetailsP2A>();

				trLogList.forEach(respBene -> {
					if ("00".equals(respBene.getResponseCode())) {
						// setting each beneficiary response after npci response
						ResponseBeneDetailsP2A respBenedetail = new ResponseBeneDetailsP2A();
						respBenedetail.setNpciResponseCode(respBene.getResponseCode());
						respBenedetail.setBeneficiaryAccNo(respBene.getBeneAccountNumber());
						respBenedetail.setBeneficiaryName(respBene.getBeneName());
						respBenedetail.setNpciStatus("SUCCESS");
						respBenedetail.setSeqNum(respBene.getSeqId());
						respListBeneP2A.add(respBenedetail);

					} else if ("91".equals(respBene.getResponseCode())) {

						// setting each beneficiary response after npci response
						ResponseBeneDetailsP2A respBenedetail = new ResponseBeneDetailsP2A();
						respBenedetail.setNpciResponseCode(respBene.getResponseCode());
						respBenedetail.setBeneficiaryAccNo(respBene.getBeneAccountNumber());
						respBenedetail.setNpciStatus("TIMED OUT");
						respBenedetail.setSeqNum(respBene.getSeqId());

						respListBeneP2A.add(respBenedetail);

					} else {

						// setting each beneficiary response after npci response
						ResponseBeneDetailsP2A respBenedetail = new ResponseBeneDetailsP2A();
						respBenedetail.setNpciResponseCode(respBene.getResponseCode());
						respBenedetail.setBeneficiaryAccNo(respBene.getBeneAccountNumber());
						respBenedetail.setNpciStatus("FAILURE");
						respBenedetail.setSeqNum(respBene.getSeqId());

						respListBeneP2A.add(respBenedetail);
					}
				});

				respListBeneDetailsP2A = respListBeneP2A;
			}

			response.setResponseBeneficiaryDetails(respListBeneDetailsP2A);

			String txnMsg = "Transaction Timed Out";

			if (null != respListBeneDetailsP2A) {
				boolean allMatched = respListBeneDetailsP2A.stream().map(resCode -> resCode.getNpciResponseCode())
						.allMatch(res -> res.contains("00"));
				if (allMatched) {
					txnMsg = "Transaction Successful";
				} else {
					boolean yes = respListBeneDetailsP2A.stream().map(resCode -> resCode.getNpciResponseCode())
							.anyMatch(res -> res.contains("00"));
					if (yes) {
						txnMsg = "Partially Transaction Successful";
					} else {
						txnMsg = "Transaction Timed Out";
					}
				}

			}

			response.setMessageHeader(txnMsg);

		} catch (Exception e) {
			System.out.println("Error while creating chkTxn response for channel :: " + rrn);
			e.printStackTrace();
		}
		return response;
	}

}
