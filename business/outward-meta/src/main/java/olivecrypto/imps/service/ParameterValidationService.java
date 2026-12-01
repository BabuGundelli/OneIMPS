package olivecrypto.imps.service;

import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2AEnquiryRequest;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2P.P2PEnquiryRequest;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;

public interface ParameterValidationService {
	/**
	 * if true continue the process 
	 * otherwise declining with perticular responsecode 
	 * */
	default boolean parameterValidationP2PNameEnq(P2PNamingEnquiryRequest req) throws IMPSException{
		
		return false;
	}
	/**
	 * if true continue the process
	 * otherwise declining with perticular responsecode 
	 * */
	default boolean parameterValidationP2ANameEnq(P2ANamingInquiryRequest req) throws IMPSException {
		
		return false;
	}
	default void parameterValidationP2AEnq(P2AEnquiryRequest enquiryRequest) {
		
	}
	default void parameterValidationP2PEnq(P2PEnquiryRequest enquiryRequest) {
		
	}
}
