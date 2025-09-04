package WebChat.Repository.Entity;

import java.time.LocalDate;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "messages")
public class Messages {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id ; 
	@Column(name = "content")
	private String content ; 
	@Column(name ="file_size")
	private String fileSize ; 
	@Column(name="file_name")
	private String fileName ;
	@Column(name="file_url")
	private String fileURL ;
	@Column(name ="is_edit")
	private Boolean isEdit ;
	@Column(name= "is_delete" )
	private Boolean isDelete ;
	@Column(name ="created_at")
	private LocalDate createdAt ;
	@Column(name ="update_at")
	private LocalDate updateAt ;
	@ManyToOne
	@JoinColumn(name ="conversation_id")
	private Conversation conversationId ; 
	@ManyToOne
	@JoinColumn(name ="sender_id")
	private User senderId ; 
	
	@OneToMany(mappedBy= "lastReadMessagesId",cascade =CascadeType.ALL)
	private List<ConversationMember> conversationMember ; 
	@OneToMany(mappedBy="messagesId",cascade=CascadeType.ALL)
	private List<MessageReaction> messageReaction ;
	
	@ManyToOne
	@JoinColumn(name ="reply_message_id")
	private Messages replyMessageId ; 
	
	@OneToMany(mappedBy= "replyMessageId",cascade= CascadeType.ALL)
	private List<Messages> messages; 
	
	public Messages getReplyMessageId() {
		return replyMessageId;
	}
	public void setReplyMessageId(Messages replyMessageId) {
		this.replyMessageId = replyMessageId;
	}
	public List<Messages> getMessages() {
		return messages;
	}
	public void setMessages(List<Messages> messages) {
		this.messages = messages;
	}
	public Conversation getConversationId() {
		return conversationId;
	}
	public void setConversationId(Conversation conversationId) {
		this.conversationId = conversationId;
	}
	public User getSenderId() {
		return senderId;
	}
	public void setSenderId(User senderId) {
		this.senderId = senderId;
	}
	public List<ConversationMember> getConversationMember() {
		return conversationMember;
	}
	public void setConversationMember(List<ConversationMember> conversationMember) {
		this.conversationMember = conversationMember;
	}
	public List<MessageReaction> getMessageReaction() {
		return messageReaction;
	}
	public void setMessageReaction(List<MessageReaction> messageReaction) {
		this.messageReaction = messageReaction;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public String getFileSize() {
		return fileSize;
	}
	public void setFileSize(String fileSize) {
		this.fileSize = fileSize;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public String getFileURL() {
		return fileURL;
	}
	public void setFileURL(String fileURL) {
		this.fileURL = fileURL;
	}
	public Boolean getIsEdit() {
		return isEdit;
	}
	public void setIsEdit(Boolean isEdit) {
		this.isEdit = isEdit;
	}
	public Boolean getIsDelete() {
		return isDelete;
	}
	public void setIsDelete(Boolean isDelete) {
		this.isDelete = isDelete;
	}
	public LocalDate getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}
	public LocalDate getUpdateAt() {
		return updateAt;
	}
	public void setUpdateAt(LocalDate updateAt) {
		this.updateAt = updateAt;
	}
	
}
