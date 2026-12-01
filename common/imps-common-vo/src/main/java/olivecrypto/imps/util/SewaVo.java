package olivecrypto.imps.util;
public class SewaVo {
 
	public String username;
	public String password;
	
	public SewaVo(String username, String password) {
		super();
		this.username = username;
		this.password = password;
	}
 
	public SewaVo() {
	}
 
	@Override
	public String toString() {
		return "SewaVo [username=" + username + ", password=" + password + "]";
	}
	
	
}