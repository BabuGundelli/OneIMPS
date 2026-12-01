
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "",
   propOrder = {"head", "resp", "txn"}
)
@XmlRootElement(
   name = "RespValAdd"
)
public class RespValAdd {
   @XmlElement(
      name = "Head",
      required = true
   )
   protected HeadType head;
   @XmlElement(
      name = "Resp",
      required = true
   )
   protected RespTypeValAddr resp;
   @XmlElement(
      name = "Txn",
      required = true
   )
   protected PayTrans txn;

   public HeadType getHead() {
      return this.head;// 57
   }

   public void setHead(HeadType value) {
      this.head = value;// 69
   }// 70

   public RespTypeValAddr getResp() {
      return this.resp;// 81
   }

   public void setResp(RespTypeValAddr value) {
      this.resp = value;// 93
   }// 94

   public PayTrans getTxn() {
      return this.txn;// 105
   }

   public void setTxn(PayTrans value) {
      this.txn = value;// 117
   }// 118
}
