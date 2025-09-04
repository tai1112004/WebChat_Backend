package WebChat.Repository.Entity;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
@Entity
@Table(name ="conversation_member")
public class ConversationMember {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY )
	private long id ; 
	@Column(name ="role")
	private String role ; 
	@Column(name = "join_at")
	private LocalDate joinAt;
	@Column(name ="left_at")
	private LocalDate leftAt ;
	@Column(name ="is_out")
	private Boolean isOut ;
	@ManyToOne
	@JoinColumn(name = "user_id")
	private User userId; 
	@ManyToOne
	@JoinColumn(name ="conversation_id")
	private Conversation conversationId ;
	@ManyToOne
	@JoinColumn(name ="last_read_messages_id")
	private Messages lastReadMessagesId ; 
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public LocalDate getJoinAt() {
		return joinAt;
	}
	public void setJoinAt(LocalDate joinAt) {
		this.joinAt = joinAt;
	}
	public LocalDate getLeftAt() {
		return leftAt;
	}
	public void setLeftAt(LocalDate leftAt) {
		this.leftAt = leftAt;
	}
	public Boolean getIsOut() {
		return isOut;
	}
	public void setIsOut(Boolean isOut) {
		this.isOut = isOut;
	}
	public User getUserId() {
		return userId;
	}
	public void setUserId(User userId) {
		this.userId = userId;
	}
	public Conversation getConversationId() {
		return conversationId;
	}
	public void setConversationId(Conversation conversationId) {
		this.conversationId = conversationId;
	}
	public Messages getLastReadMessagesId() {
		return lastReadMessagesId;
	}
	public void setLastReadMessagesId(Messages lastReadMessagesId) {
		this.lastReadMessagesId = lastReadMessagesId;
	}
	
	
	
	
	
}
