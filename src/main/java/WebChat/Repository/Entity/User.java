package WebChat.Repository.Entity;

import java.time.LocalDate;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name="user")
public class User {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY) 
	private long id ; 
	@Column(name ="username") 
	private String username ; 
	@Column(name ="email") 
	private String email ; 
	@Column(name = "password")
	private String password ; 
	@Column(name = "fullname") 
	private String fullName ; 
	@Column(name="avater_url")
	private String avatarUrl ;
	@Column(name = "last_seen")
	private LocalDate lastseen ;
	@Column(name = "created_at")
	private LocalDate createdAt ;
	@Column(name ="update_at")
	private LocalDate updateat ;
	
	@OneToMany(mappedBy="createBy",cascade =CascadeType.ALL)
	private List<Conversation> conversation ; 
	@OneToMany(mappedBy="userId",cascade = CascadeType.ALL)
	private List<ConversationMember> conversationMember ; 
	@OneToMany(mappedBy="senderId",cascade=CascadeType.ALL)
	private List<Messages> messages ; 
	@OneToMany(mappedBy="userId",cascade=CascadeType.ALL)
	private List<MessageReaction> messagesReaction ; 
	@OneToMany(mappedBy="senderId",cascade=CascadeType.ALL)
	private List<FriendRequest> senderRequest; 
	@OneToMany(mappedBy="receiverId",cascade=CascadeType.ALL)
	private List<FriendRequest> receiverRequest ;
	@OneToMany(mappedBy="userId",cascade=CascadeType.ALL)
	private List<OnlineStatus> onlineStatus; 
	
	public List<Conversation> getConversation() {
		return conversation;
	}
	public void setConversation(List<Conversation> conversation) {
		this.conversation = conversation;
	}
	public List<ConversationMember> getConversationMember() {
		return conversationMember;
	}
	public void setConversationMember(List<ConversationMember> conversationMember) {
		this.conversationMember = conversationMember;
	}
	public List<Messages> getMessages() {
		return messages;
	}
	public void setMessages(List<Messages> messages) {
		this.messages = messages;
	}
	public List<MessageReaction> getMessagesReaction() {
		return messagesReaction;
	}
	public void setMessagesReaction(List<MessageReaction> messagesReaction) {
		this.messagesReaction = messagesReaction;
	}
	public List<FriendRequest> getSenderRequest() {
		return senderRequest;
	}
	public void setSenderRequest(List<FriendRequest> senderRequest) {
		this.senderRequest = senderRequest;
	}
	public List<FriendRequest> getReceiverRequest() {
		return receiverRequest;
	}
	public void setReceiverRequest(List<FriendRequest> receiverRequest) {
		this.receiverRequest = receiverRequest;
	}
	public List<OnlineStatus> getOnlineStatus() {
		return onlineStatus;
	}
	public void setOnlineStatus(List<OnlineStatus> onlineStatus) {
		this.onlineStatus = onlineStatus;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getAvatarUrl() {
		return avatarUrl;
	}
	public void setAvatarUrl(String avatarUrl) {
		this.avatarUrl = avatarUrl;
	}
	public LocalDate getLastseen() {
		return lastseen;
	}
	public void setLastseen(LocalDate lastseen) {
		this.lastseen = lastseen;
	}
	public LocalDate getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}
	public LocalDate getUpdateat() {
		return updateat;
	}
	public void setUpdateat(LocalDate updateat) {
		this.updateat = updateat;
	}
	
	
}
