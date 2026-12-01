package olivecrypto.imps.bulkpayment.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
@ConfigurationProperties(prefix = "imps.xml")
public class XmlSupportProperties {

	private String npciUrl;
	private String npciCert;
	private Signer signer;

	public String getNpciUrl() {
		return npciUrl;
	}

	public void setNpciUrl(String npciUrl) {
		this.npciUrl = npciUrl;
	}

	public String getNpciCert() {
		return npciCert;
	}

	public void setNpciCert(String npciCert) {
		this.npciCert = npciCert;
	}

	public Signer getSigner() {
		return signer;
	}

	public void setSigner(Signer signer) {
		this.signer = signer;
	}

	static class Signer {
		String keyFile;
		String password;
		String alias;

		public String getKeyFile() {
			return keyFile;
		}

		public void setKeyFile(String keyFile) {
			this.keyFile = keyFile;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}

		public String getAlias() {
			return alias;
		}

		public void setAlias(String alias) {
			this.alias = alias;
		}

	}
}