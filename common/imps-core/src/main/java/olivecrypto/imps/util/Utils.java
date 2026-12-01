package olivecrypto.imps.util;

import java.util.List;

import olivecrypto.imps.msg.Ref;
import olivecrypto.imps.msg.RefType;



public class Utils {

	public static Ref getRef(List<Ref> list, RefType refType) {
		if (list == null || list.isEmpty())
			return null;
		for (Ref ref : list) {
			if (ref.getType().equals(refType))
				return ref;
		}
		return null;
	}
}
