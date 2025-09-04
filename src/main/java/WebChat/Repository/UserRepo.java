package WebChat.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import WebChat.Repository.Entity.User;
@Repository
public interface UserRepo extends JpaRepository<User,Long> {
	User findByUsername(String username)  ; 
	@Query(value="select u2.* from friend_request as fr join `user` as u1 on  fr.recevice_id = u1.id join `user` as u2 on fr.sender_id = u2.id where  fr.`status` = :nameStatus and fr.recevice_id=:userId and fr.sender_id != :userId", nativeQuery = true)
	public List<User> getListFriends(@Param("nameStatus") String nameStatus , @Param("userId") long userId) ; 
	@Query(value="SELECT u.* FROM user u JOIN friend_request fr ON (u.id = fr.sender_id AND fr.recevice_id = :userId) OR (u.id = fr.recevice_id AND fr.sender_id = :userId) WHERE fr.status = :nameStatus", nativeQuery = true)
	public List<User> ListFriends(@Param("nameStatus") String nameStatus , @Param("userId") long userId) ; 
	@Query(value ="select u.*  from friend_request as fr join `user` as u on u.id = fr.sender_id where fr.`status` = \"pending\" and fr.recevice_id =:receviceId ",nativeQuery = true) 
	public List<User> getListAcceptInvite(@Param("receviceId") long receviceId) ; 
	@Query(value ="select u.*  from friend_request as fr join `user` as u on u.id = fr.sender_id where fr.`status` = \"pending\" and fr.sender_id =:senderId ",nativeQuery = true) 
	public List<User> getListPendingInvite(@Param("senderId") long senderId) ; 
}
