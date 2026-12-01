package olivecrypto.imps.util;

import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.TimeZone;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

import org.jpos.iso.ISOException;

import olivecrypto.imps.udir.Ref;
import olivecrypto.imps.udir.RefType;
import olivecrypto.imps.udir.RespChkTxn;
import olivecrypto.imps.udir.RespComplaint;

public class UdirUtil {

	public static String getStanForTerminalId(String string) {
		
		return null;
	}

	public static boolean isNotNullorEmpty(String name) {
		if (name != null && !name.isEmpty())
			return true;
		return false;
	}
	public static String getNAmount(BigDecimal amt)throws ISOException{
	    
	    BigDecimal amt1;
	    if(amt.compareTo(BigDecimal.ZERO)<0){
	        amt1=amt.setScale(0,BigDecimal.ROUND_HALF_EVEN);
	    }else{
	        amt1=amt.setScale(0,BigDecimal.ROUND_HALF_EVEN);
	    }
	    return amt1.toString();    
	}
	
	public static String convertPaisasToRs(String paisas){
	    String displayAmount =new BigDecimal(paisas).movePointLeft(2).toPlainString();  
	    return displayAmount;
	}
	public static String toPaisa(String amount) {
		BigDecimal bd = new BigDecimal(amount);
		return bd.movePointRight(2).toPlainString();
	}

	public static XMLGregorianCalendar getDate() {

        GregorianCalendar c = new GregorianCalendar();
        c.setTime(new Date());
        XMLGregorianCalendar date2=null;
		try {
			date2 = DatatypeFactory.newInstance().newXMLGregorianCalendar(c);
		} catch (DatatypeConfigurationException e) {
			e.printStackTrace();
		}
        return date2;
    }
	
	public static String firstN(int n,String string) {
		if(n<string.length())
		   return string.substring(0,n);
		else
		   return string;
	}

	public static String getDateTime(Date d, TimeZone timeZone) {
		return formatDate (d, "YYYYmmdd", timeZone);
	}
	
	public static String formatDate (Date d, String pattern, TimeZone timeZone) {
        SimpleDateFormat df = (SimpleDateFormat) DateFormat.getDateTimeInstance();
        df.setTimeZone(timeZone);
        df.applyPattern(pattern);
        return df.format(d);
     }
	
	public static RespComplaint.Resp.Ref getRef(RespComplaint.Resp resp, RefType refType) {
		RespComplaint.Resp.Ref filter;
		try {
			List<RespComplaint.Resp.Ref> ref2 = resp.getRef();
			filter = ref2.stream().filter(ref->ref.getType().equalsIgnoreCase(refType.name())).findFirst().get();
		} catch (Exception e) {
			return null;
		}
		
		return filter;
	}
	
	public static Ref getcheckRef(RespChkTxn.Resp resp, RefType refType) {
		List<Ref> ref2 = resp.getRef();
		Ref filter;
		try {
			filter = ref2.stream().filter(ref->ref.getType().equalsIgnoreCase(refType.name())).findFirst().get();
		} catch (Exception e) {
			return null;
		}
		System.out.println(filter);
		return filter;
	}
}
