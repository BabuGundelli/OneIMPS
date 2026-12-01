package olivecrypto.imps.domain;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class AccountsTypeConfig {
  private Long id;
  private String schemetype;
  private String description;
  private String accounttype;
  private String createdate;
  private String updateddate;
}
