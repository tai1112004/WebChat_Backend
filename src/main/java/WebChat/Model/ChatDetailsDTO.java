package WebChat.Model;

import java.util.List;

public class ChatDetailsDTO {
	long id , conversation ; 
	String Sender  , Contents , createAt, updateAt , type   ;
	ReplyChatDTO reply_contents ; 
	Boolean isEdit ; 
	List<ReactionChatDTO> reactionChat ; 
	
	public Boolean getIsEdit() {
		return isEdit;
	}

	public void setIsEdit(Boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public long getConversation() {
		return conversation;
	}

	public void setConversation(long conversation) {
		this.conversation = conversation;
	}

	public String getUpdateAt() {
		return updateAt;
	}

	public void setUpdateAt(String updateAt) {
		this.updateAt = updateAt;
	}

	public String getCreateAt() {
		return createAt;
	}

	public void setCreateAt(String createAt) {
		this.createAt = createAt;
	}

	public List<ReactionChatDTO> getReactionChat() {
		return reactionChat;
	}

	public void setReactionChat(List<ReactionChatDTO> reactionChat) {
		this.reactionChat = reactionChat;
	}

	public long getId() {
		return id;
	}
	
	


	public ReplyChatDTO getReply_contents() {
		return reply_contents;
	}

	public void setReply_contents(ReplyChatDTO reply_contents) {
		this.reply_contents = reply_contents;
	}

	public void setId(long id) {
		this.id = id;
	}
	public String getSender() {
		return Sender;
	}
	public void setSender(String sender) {
		Sender = sender;
	}
	
	public String getContents() {
		return Contents;
	}
	public void setContents(String contents) {
		Contents = contents;
	} 
	
}
