package olivecrypto.imps.bulkpayment.util;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



public class DateUtil {

	static Logger log = LoggerFactory.getLogger(DateUtil.class);
    public static XMLGregorianCalendar getDate() {

        GregorianCalendar c = new GregorianCalendar();
        c.setTime(new Date());
        XMLGregorianCalendar date2=null;
		try {
			date2 = DatatypeFactory.newInstance().newXMLGregorianCalendar(c);
		} catch (DatatypeConfigurationException e) {
			log.error("DatatypeConfigurationException ",e);
		}
        return date2;
    }
    
    public static String getDate(Date d) {

        GregorianCalendar c = new GregorianCalendar();
        c.setTime(d);
        XMLGregorianCalendar date2=null;
		try {
			date2 = DatatypeFactory.newInstance().newXMLGregorianCalendar(c);
		} catch (DatatypeConfigurationException e) {
			log.error("DatatypeConfigurationException ",e);
		}
		if(null!=date2)
			return date2.toString();
		return null;
    }
    
    
    public static Date getDate(String date) {

        GregorianCalendar c = new GregorianCalendar();
        c.setTime(new Date());
        XMLGregorianCalendar date2=null;
		try {
			date2 = DatatypeFactory.newInstance().newXMLGregorianCalendar(date);
		} catch (DatatypeConfigurationException e) {
			log.error("DatatypeConfigurationException ",e);
		}
		if(null!=date2)
			return getDate(date2);
		return null;
        
    }
    public static Date getDate(XMLGregorianCalendar xcal){
        return xcal.toGregorianCalendar().getTime();
    }
    
    /**
     * @param d date object to be formatted
     * @return date in YDDD format suitable for bit 31 or 37
     * depending on interchange
     */
    public static String getJulianDate(Date d) {
      String day = formatDate(d, "DDD", TimeZone.getDefault());
      String year = formatDate(d, "yy", TimeZone.getDefault());
      year = year.substring(1);
      return year + day;
    }
    public static String formatDate (Date d, String pattern, TimeZone timeZone) {
        SimpleDateFormat df = (SimpleDateFormat) DateFormat.getDateTimeInstance();
        df.setTimeZone(timeZone);
        df.applyPattern(pattern);
        return df.format(d);
     }
    /**
     * @param d date object to be formatted
     * @param timeZone for GMT for example, use TimeZone.getTimeZone("GMT")
     *       and for Uruguay use TimeZone.getTimeZone("GMT-03:00")
     * @return date in MMddHHmmss format suitable for FIeld 7
     */
    public static String getDateTime (Date d, TimeZone timeZone) {
        return formatDate (d, "MMddHHmmss", timeZone);
    }
    
    /**
     * @param d date object to be formatted
     * @param timeZone for GMT for example, use TimeZone.getTimeZone("IST")
     *       and for Uruguay use TimeZone.getTimeZone("GMT-03:00")
     * @return date in MMddHHmmss format suitable for FIeld 7
     */
    public static String getTime (Date d, TimeZone timeZone) {
        return formatDate (d, "HHmmss", timeZone);
    }
    
    public static String getDate(Date d, TimeZone timeZone) {
        return formatDate (d, "MMdd", timeZone);
    }
    
    
    public static String getGregorianDate(String dateTime,String format,TimeZone timeZone) throws ParseException {
    	
        SimpleDateFormat df = new SimpleDateFormat(format);
    	
		Date parse = df.parse(dateTime);
		Calendar cal = Calendar.getInstance(timeZone);
		if(format.contains("yy") || format.contains("yyyy"))cal.set(Calendar.MONTH,parse.getMonth());
		if(format.contains("MM") || format.contains("MMM"))cal.set(Calendar.MONTH,parse.getMonth());
		if(format.contains("dd"))cal.set(Calendar.DAY_OF_MONTH,parse.getDay());
		if(format.contains("HH"))cal.set(Calendar.HOUR_OF_DAY,  parse.getHours());
		if(format.contains("hh")) {
			cal.set(Calendar.HOUR,  parse.getHours());
			//cal.set(Calendar.AM_PM,  parse.);
		}
		if(format.contains("mm"))cal.set(Calendar.MINUTE, parse.getMinutes());
		if(format.contains("ss"))cal.set(Calendar.SECOND, parse.getSeconds());
		if(format.contains("sss"))cal.set(Calendar.MILLISECOND, 0);
        return getDate(cal.getTime());
    }
    
    public static void main(String[] args) throws ParseException {
    	
    	log.info(getGregorianDate("0212020623","MMddHHmmss{}",TimeZone.getTimeZone("IST")));
//       	String datetime = "0212070623";
//        SimpleDateFormat df = new SimpleDateFormat("MMddHHmmss");
//    	
//		Date parse = df.parse(datetime);
//		
//		Calendar cal = Calendar.getInstance(TimeZone.getTimeZone("IST"));
//		// cal.add(Calendar.MINUTE, -10);
//		cal.set(Calendar.MONTH,parse.getMonth());
//		cal.set(Calendar.DAY_OF_MONTH,parse.getDay());
//		cal.set(Calendar.HOUR_OF_DAY,  parse.getHours());
//		cal.set(Calendar.MINUTE, parse.getMinutes());
//		cal.set(Calendar.SECOND, parse.getSeconds());
//		cal.set(Calendar.MILLISECOND, 0);
//		log.info(cal.getTime());
//		 
//	    	
// log.info(getDate(cal.getTime()));
		
	//	log.info(  getDate("2022-01-23T00:26:23.049+05:30"));
	}
    
    /*
     * MMddHHmmss
     * 2021-04-30T13:18:37.000+05:30
     * 
     * 
     * */
    
	public static String getTxnDate() {
 		SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyyHHmmss");
 		String txnDate = sdf.format(new Date());
		return txnDate;
	}

}
