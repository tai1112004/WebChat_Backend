package WebChat.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import WebChat.Repository.Entity.Conversation;
import WebChat.Repository.Entity.ConversationMember;

public interface ConversationRepo extends JpaRepository<Conversation,Long> {
	@Query("SELECT cm FROM ConversationMember cm JOIN cm.conversationId c WHERE ((cm.userId.id = :id1 AND c.createBy.id = :id2) OR (cm.userId.id = :id2 AND c.createBy.id = :id1)) AND c.type = 'dm'")
	public ConversationMember checkExist(@Param("id1") long id1, @Param("id2") long id2);
	
	@Query("SELECT c FROM ConversationMember cm JOIN cm.conversationId c WHERE cm.userId.id = :id")
	public List<Conversation> getListUserConversation(@Param("id") long id);
	
	@Query("select c from Conversation c where c.createBy.username = :username  and c.id = :idGroups ") 
	public Conversation getGroupsByIdAndCreated(@Param("username") String username , @Param("idGroups") long idGroups) ; 
}
