package olivecrypto.imps.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "imps")
public record ImpsProperties(String bankCode, String orgId, String bankNbin, String mux, String npciUrl,String udirUrl,
		String beneNpciUrl,String BeneAcquirerid,String remitterIfsc,String note,String channelAddr,String webclientAddrMeta,int webclientCodecMaxInMemorySize,String refUrl,String apiTimeOut,String udirrefurl) {

}