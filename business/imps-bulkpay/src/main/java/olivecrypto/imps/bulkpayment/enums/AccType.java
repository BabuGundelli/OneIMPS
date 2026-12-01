package olivecrypto.imps.bulkpayment.enums;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

public enum AccType {
	DEFAULT("00"),
	SAVINGS("10"),
	CURRENT("20"),
	CREDIT("30"),
	NRE("43"),
	NRO("40"),
	SB("10"),
	CA("11"),
	OD("12"),
	CC("13"),
	LA("14"),
	
	/*DEFAULT("00"),
	SB("10"),
	CA("11"),
	OD("12"),
	CC("13"),
	LA("14"),
	NRE("40");*/
	
	PPIWALLET("00"),
	BANKWALLET("00"),
	SOD("00"), //
	UOD("00"),//
	SEMICLOSEDPPIWALLET("00"),
	SEMICLOSEDBANKWALLET("00"),
	SNRR("00");
	
	   private String code;

	    private static final Map<String,AccType> lookup  = new HashMap<String,AccType>();

	    static {
	         for(AccType s : EnumSet.allOf(AccType.class)){
	              lookup.put(s.getCode(), s);
	         }
	    }
	    /**
	     * Creates a new instance of UniversalTag.
	     *
	     * @param value The tag value
	     */
	    private AccType(String code )
	    {
	        this.code = code;
	    }
	    public static AccType fromCode(String code){
	    	return lookup.get(code);
	    }
	    /**
	     * @return The UniversalTag value
	     */
	    public String getCode()
	    {
	        return code;
	    }
}
