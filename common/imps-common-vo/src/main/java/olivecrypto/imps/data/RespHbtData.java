package olivecrypto.imps.data;


import lombok.Getter;
import lombok.Setter;
import olivecrypto.imps.msg.RespHbt;
@Setter
@Getter
public class RespHbtData extends ReqHbtData {
  public Resp resp;
  
  public RespHbtData() {
    this.head = new Head();
    this.txn = new Txn();
    this.hbtMsg = new HbtMsg();
  }
  
  public RespHbtData(RespHbt respHbt) {}
  
  public RespHbtData(ReqHbtData reqHbtData) {
    this.head = reqHbtData.head;
    this.txn = reqHbtData.txn;
    this.hbtMsg = reqHbtData.hbtMsg;
  }
}
