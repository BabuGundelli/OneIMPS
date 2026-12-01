
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "",
   propOrder = {"head", "txn", "payer", "payee"}
)
@XmlRootElement(
   name = "ReqValAdd"
)
public class ReqValAdd {
   @XmlElement(
      name = "Head",
      required = true
   )
   protected HeadType head;
   @XmlElement(
      name = "Txn",
      required = true
   )
   protected PayTrans txn;
   @XmlElement(
      name = "Payer",
      required = true
   )
   protected PayerType payer;
   @XmlElement(
      name = "Payee",
      required = true
   )
   protected PayeeType payee;

   public HeadType getHead() {
      return this.head;// 61
   }

   public void setHead(HeadType value) {
      this.head = value;// 73
   }// 74

   public PayTrans getTxn() {
      return this.txn;// 85
   }

   public void setTxn(PayTrans value) {
      this.txn = value;// 97
   }// 98

   public PayerType getPayer() {
      return this.payer;// 109
   }

   public void setPayer(PayerType value) {
      this.payer = value;// 121
   }// 122

   public PayeeType getPayee() {
      return this.payee;// 133
   }

   public void setPayee(PayeeType value) {
      this.payee = value;// 145
   }// 146
}