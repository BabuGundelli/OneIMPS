package olivecrypto.imps.bulkpayment.util;

import java.util.HashMap;
 

public class TxnContext extends HashMap<String,Object>{
 
private static final long serialVersionUID = 9196688104163693121L;
public static final String ORIGINAL_REQUEST = "ORIGINALREQUEST"; 
public static final String DEFERRED_RESULT ="DEFERRED_RESULT"; 
public static final String REQUEST_DATA="REQUEST_DATA";
public static final String REMITTER_DETAILS="REMITTER_DETAILS";
public static final String BENEFICIARY_DETAILS="BENEFICIARY_DETAILS";
public static final String CBS_ORIGINAL_REQUEST="CBS_ORIGINAL_REQUEST";
public static final String VALIDATION_FAIL_DETAILS = "VALIDATION_FAIL_DETAILS";
 
public <T> T get(String key,Class<T> requiredType){
	 Object o = super.get(key);
    if( o == null ) return null;
    if( !requiredType.isAssignableFrom(o.getClass()) ) return null;
    return requiredType.cast(o);
}

}
