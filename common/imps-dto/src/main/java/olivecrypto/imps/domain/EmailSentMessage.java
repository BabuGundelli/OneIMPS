package olivecrypto.imps.domain;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@NoArgsConstructor
@Getter
public class EmailSentMessage {

	private Long id;

	public String toEmailId;

	public String emailSubject;

	public String emailData;

	public String appRefName;

	public String appRefId;

	public String fromEmailId;

	public String sentStatus;

	public String failureReason;

}