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
@Table(name ="message_reaction")
public class MessageReaction {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id ; 
	@Column(name = "reaction")
	private String reaction ;
	@Column(name = "created_at")
	private LocalDate createdAt ;
	@ManyToOne
	@JoinColumn(name ="user_id")
	private User userId ; 
	@ManyToOne
	@JoinColumn(name ="messages_id")
	private Messages messagesId ; 
	
	public User getUserId() {
		return userId;
	}
	public void setUserId(User userId) {
		this.userId = userId;
	}
	public Messages getMessagesId() {
		return messagesId;
	}
	public void setMessagesId(Messages messagesId) {
		this.messagesId = messagesId;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getReaction() {
		return reaction;
	}
	public void setReaction(String reaction) {
		this.reaction = reaction;
	}
	public LocalDate getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}
	
}
