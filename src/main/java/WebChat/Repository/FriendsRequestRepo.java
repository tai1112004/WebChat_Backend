package WebChat.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import WebChat.Repository.Entity.FriendRequest;
import WebChat.Repository.Entity.User;

public interface FriendsRequestRepo extends JpaRepository<FriendRequest, Long>{
	@Query(value ="select count(*) from friend_request as fr where fr.sender_id = :senderId and fr.recevice_id = :receviceId and fr.`status`=\"pending\"",nativeQuery = true)
	public int checkRequest(@Param("senderId") long senderId , @Param("receviceId") long receviceId) ; 
	@Query(value="select* from friend_request as fr where fr.recevice_id =:receviceId and fr.sender_id = :senderId",nativeQuery = true) 
	public FriendRequest getRepone(@Param("receviceId") long receviceId , @Param("senderId") long senderId ) ; 
	@Query("SELECT u FROM User u \r\n" + 
			"    WHERE u.id != :idUser \r\n" + 
			"    AND u.id NOT IN (\r\n" + 
			"        SELECT fr.senderId.id FROM FriendRequest fr WHERE fr.receiverId.id = :idUser\r\n" + 
			"    )\r\n" + 
			"    AND u.id NOT IN (\r\n" + 
			"        SELECT fr.receiverId.id FROM FriendRequest fr WHERE fr.senderId.id = :idUser\r\n" + 
			"    )\r\n" + 
			"" ) 
	public List<User> getListUnlinkedUser(@Param("idUser") long id) ; 
}
