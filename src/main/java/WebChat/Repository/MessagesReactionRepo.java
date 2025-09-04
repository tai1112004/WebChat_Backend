package WebChat.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import WebChat.Repository.Entity.MessageReaction;
import WebChat.Repository.Entity.Messages;

public interface MessagesReactionRepo extends JpaRepository<MessageReaction, Long>
{
	@Query("select mr from MessageReaction mr where mr.userId.id =:senderId and mr.messagesId.id = :messagesId")
	public MessageReaction getMessagesReactionByUserIdAndMessagesId(@Param("senderId") long sender, @Param("messagesId") long messagesId) ;
	@Query("select mr from MessageReaction mr join mr.messagesId m where m.id = :messagesId") 
	public List<MessageReaction> getListMessagesReactionByMessagesId(@Param("messagesId") long messagesId) ; 
}
