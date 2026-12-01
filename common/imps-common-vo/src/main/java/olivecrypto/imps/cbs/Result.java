package olivecrypto.imps.cbs;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class Result<T> {
  private String code;
  
  private String desciption;
  
  private String requestid;
  
  private String txndate;
  
  private String benename;
  
  private String rrn;
  
  private Object data;
  
  private String latency;
  
  private T t;
}
