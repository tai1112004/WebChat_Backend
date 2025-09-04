package WebChat.Request;

import java.util.List;

public class CreateGroupRequest {
	String name   ; 
	List<Long> memberId ;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}

	public List<Long> getMemberId() {
		return memberId;
	}
	public void setMemberId(List<Long> memberId) {
		this.memberId = memberId;
	} 
	
}
