package olivecrypto.imps.util.test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.util.DateUtils;

@ExtendWith(MockitoExtension.class)
public class DateUtilsTest {

	@InjectMocks
	DateUtils dateUtils;
	
	@Test
	public void testApiresptxndateF1() {
		String date = dateUtils.apiresptxndate("16-10-2026 06:47:43");
		System.out.println(date);
	}
	
	@Test
	public void testApiresptxndateF2() {
		String date = dateUtils.apiresptxndate("2026-10-16 16:47:43.204");
		System.out.println(date);
	}
	
	@Test
	public void testApiresptxndateF3() {
		String date = dateUtils.apiresptxndate("23-APR-25 08.59.29.596000000 AM");
		System.out.println(date);
	}
	
	@Test
	public void testApiresptxndateInvalid() {
	    String date = dateUtils.apiresptxndate("invalid-date");
	    System.out.println(date.equals("invalid-date"));
	}
}
