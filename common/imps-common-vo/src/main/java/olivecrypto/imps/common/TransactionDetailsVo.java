package olivecrypto.imps.common;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Setter
@Getter
@NoArgsConstructor
public class TransactionDetailsVo {
	
	
	
	public String txnDate;
	public BigDecimal amount; 
	public String mccCode;
	public String status;
	public String rrn;
	public String cbsRc;
	public String rc;
	
	
}