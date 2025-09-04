package WebChat.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import WebChat.Repository.Entity.Messages;

public interface MessagesRepo extends JpaRepository<Messages, Long> {
	@Query("select m from Messages m join m.conversationId c where c.id = :conversationId")
	public List<Messages> ChatList(@Param("conversationId") long conversationId) ;
	@Query("select m from Messages m join m.senderId u where m.id = :idMessages and u.username = :sender")
	public Messages getChatByIdAndIdSender(@Param("idMessages") long idMessages , @Param("sender") String username)  ; 
}
