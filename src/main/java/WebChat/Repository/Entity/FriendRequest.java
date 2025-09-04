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
@Table(name ="friend_request")
public class FriendRequest {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id ; 
	@Column(name ="status")
	private String status ;
	@Column(name ="created_at")
	private LocalDate createdAt ;
	@Column(name ="update_at")
	private LocalDate updateAt;
	@ManyToOne
	@JoinColumn(name ="sender_id")
	private User senderId; 
	
	@ManyToOne
	@JoinColumn(name ="recevice_id")
	private User receiverId; 
	
	public User getSenderId() {
		return senderId;
	}
	public void setSenderId(User senderId) {
		this.senderId = senderId;
	}
	public User getReceviceId() {
		return receiverId;
	}
	public void setReceviceId(User receiverId) {
		this.receiverId = receiverId;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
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
