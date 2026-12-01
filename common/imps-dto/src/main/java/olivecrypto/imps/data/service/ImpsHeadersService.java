package olivecrypto.imps.data.service;

import olivecrypto.imps.domain.IMPSGPSHeaders;
/**
 * Axis IMPS GPS Service intended
 */
public interface ImpsHeadersService {
	
	default void refreshAll() {
	}

	default IMPSGPSHeaders findByClientIdAndClientKey( String clientId, String clientKey) {
		return null;
	}
	
}