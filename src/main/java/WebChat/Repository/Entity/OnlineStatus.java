package WebChat.Repository.Entity;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name ="online_status")
public class OnlineStatus {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id ;
	
	@OneToOne
	@JoinColumn(name ="user_id")
	private User userId; 
	@Column(name ="last_activity")
	private LocalDate lastActivity ;
	@Column(name = "socket")
	private String socket ;
	public User getUserId() {
		return userId;
	}
	public void setUserId(User userId) {
		this.userId = userId;
	}
	public LocalDate getLastActivity() {
		return lastActivity;
	}
	public void setLastActivity(LocalDate lastActivity) {
		this.lastActivity = lastActivity;
	}
	public String getSocket() {
		return socket;
	}
	public void setSocket(String socket) {
		this.socket = socket;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	} 
	
	
}
