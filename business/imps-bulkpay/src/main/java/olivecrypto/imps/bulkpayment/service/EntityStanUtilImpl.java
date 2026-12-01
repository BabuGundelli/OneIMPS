package olivecrypto.imps.bulkpayment.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Service;

import olivecrypto.imps.bulkpayment.util.StringUtils;

@Service
public class EntityStanUtilImpl implements EntityStanUtil {

	@Autowired
	private JdbcTemplate template;

	@Override
	public String getNPCINextStan() {
		SimpleJdbcCall simpleJdbcCall = new SimpleJdbcCall(template).withProcedureName("NPCI_SEQ_PRO");

		Map<String, Object> out = simpleJdbcCall.execute();
		String stan = "" + out.get("NPCISEQVAL");
		stan = StringUtils.zeropad(stan, 6);
		return stan;
	}

	@Override
	public String getCBSNextStan() {
		SimpleJdbcCall simpleJdbcCall = new SimpleJdbcCall(template).withProcedureName("CBS_SEQ_PRO");

		Map<String, Object> out = simpleJdbcCall.execute();
		return "" + out.get("CBSSEQVAL");
	}

}
