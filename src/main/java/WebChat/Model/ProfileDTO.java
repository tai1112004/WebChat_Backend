package WebChat.Model;

import java.util.List;

public class ProfileDTO {
	String username , fullname , avatarUrl , email , createdAt , updateat  ; 
	List<FriendsDTO> friends ;
	List<FriendsDTO> pendingFriends ; 
	List<FriendsDTO> acceptFriends  ; 
	
	public List<FriendsDTO> getAcceptFriends() {
		return acceptFriends;
	}
	public void setAcceptFriends(List<FriendsDTO> acceptFriends) {
		this.acceptFriends = acceptFriends;
	}
	public List<FriendsDTO> getPendingFriends() {
		return pendingFriends;
	}
	public void setPendingFriends(List<FriendsDTO> pendingFriends) {
		this.pendingFriends = pendingFriends;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getFullname() {
		return fullname;
	}
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	public String getAvatarUrl() {
		return avatarUrl;
	}
	public void setAvatarUrl(String avatarUrl) {
		this.avatarUrl = avatarUrl;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public List<FriendsDTO> getFriends() {
		return friends;
	}
	public void setFriends(List<FriendsDTO> friends) {
		this.friends = friends;
	}
	public String getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}
	public String getUpdateat() {
		return updateat;
	}
	public void setUpdateat(String updateat) {
		this.updateat = updateat;
	} 
	
}
