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
@Table(name="conversation")
public class Conversation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id ; 
	@Column(name ="type")
	private String type  ;
	@Column(name ="name ")
	private String name ; 
	@Column(name = "avatar_url")
	private String avatarUrl ;
	@Column(name ="update_at")
	private LocalDate updateAt ;
	@Column(name="created_at")
	private LocalDate createdAt  ; 
	@ManyToOne
	@JoinColumn(name ="created_by")
	private User createBy; 
	@OneToMany(mappedBy ="conversationId" ,cascade = CascadeType.ALL )
	private List<ConversationMember> conversationMember ;
	@OneToMany(mappedBy="conversationId",cascade=CascadeType.ALL)
	private List<Messages> messages ;
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAvatarUrl() {
		return avatarUrl;
	}
	public void setAvatarUrl(String avatarUrl) {
		this.avatarUrl = avatarUrl;
	}
	public LocalDate getUpdateAt() {
		return updateAt;
	}
	public void setUpdateAt(LocalDate updateAt) {
		this.updateAt = updateAt;
	}
	public LocalDate getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}
	public User getCreateBy() {
		return createBy;
	}
	public void setCreateBy(User createBy) {
		this.createBy = createBy;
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
	
}
