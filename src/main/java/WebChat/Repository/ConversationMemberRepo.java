package WebChat.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import WebChat.Repository.Entity.ConversationMember;
import WebChat.Repository.Entity.User;

public interface ConversationMemberRepo extends JpaRepository<ConversationMember, Long> {
	@Query("select cm.userId from ConversationMember cm join cm.conversationId c where c.id = :conversationId and cm.userId.username not like :myAcount")
	public User getUserChat(@Param("conversationId") long conversationId , @Param("myAcount") String name) ; 
	@Query("select cm.isOut from ConversationMember cm where cm.conversationId.id =:idGroups and cm.userId.id = :idUser")
	public Boolean checkOutGroups(@Param("idGroups") long idGroups , @Param("idUser") long idUser) ; 
	@Query("SELECT COUNT(cm) FROM ConversationMember cm WHERE cm.conversationId.id = :idGroups AND cm.userId.id = :userId AND cm.role = 'create'")
	public Long countAuthorUserInGroups(@Param("idGroups") long idGroups, @Param("userId") long idUser);
	@Query("select cm  from  ConversationMember cm where cm.conversationId.id = :idGroups and cm.userId.id = :userId ") 
	public ConversationMember getConversationMemberinUser(@Param("idGroups") long idGroups , @Param("userId") long idUser) ; 
}
