package WebChat.Model;

public class ReactionChatDTO {
	String username , contents   ;
	long messageId ; 
	

	public long getMessgaeId() {
		return messageId;
	}

	public void setMessgaeId(long messgaeId) {
		this.messageId = messgaeId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getContents() {
		return contents;
	}

	public void setContents(String contents) {
		this.contents = contents;
	} 
	
}
