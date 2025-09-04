package WebChat.Service.Implements;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.sql.Template;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import WebChat.Exception.DulicateUserException;
import WebChat.Model.ChatDetailsDTO;
import WebChat.Model.ChatInforDTO;
import WebChat.Model.FriendsDTO;
import WebChat.Model.ProfileDTO;
import WebChat.Model.ReactionChatDTO;
import WebChat.Model.ReplyChatDTO;
import WebChat.Model.UserDTO;
import WebChat.Repository.ConversationMemberRepo;
import WebChat.Repository.ConversationRepo;
import WebChat.Repository.FriendsRequestRepo;
import WebChat.Repository.MessagesReactionRepo;
import WebChat.Repository.MessagesRepo;
import WebChat.Repository.UserRepo;
import WebChat.Repository.Entity.Conversation;
import WebChat.Repository.Entity.ConversationMember;
import WebChat.Repository.Entity.FriendRequest;
import WebChat.Repository.Entity.MessageReaction;
import WebChat.Repository.Entity.Messages;
import WebChat.Repository.Entity.User;
import WebChat.Request.CreateGroupRequest;
import WebChat.Service.GeneralService;
import WebChat.Service.JWTService;
@Service
public class GeneralServiceIMPL implements GeneralService {
	@Autowired
    private SimpMessagingTemplate messagingTemplate;
	@Autowired
	UserRepo userRepo ; 
	@Autowired
	JWTService jwtService ; 
	@Autowired
	ModelMapper model ;
	@Autowired
	FriendsRequestRepo friendsRepo ; 
	@Autowired
	ConversationRepo conversationRepo ; 
	@Autowired
	ConversationMemberRepo cmRepo ; 
	@Autowired 
	MessagesRepo messagesRepo ; 
	@Autowired
	MessagesReactionRepo messagesReactionRepo  ;  
	@Override
	public ProfileDTO getProfile(String token) {
		String username = jwtService.extractUserName(token)  ; 
		User userDataBase = userRepo.findByUsername(username) ; 
		ProfileDTO profile = model.map(userDataBase, ProfileDTO.class)  ; 
		List<FriendsDTO> listFriendsDTO = new ArrayList<>()  ;
		List<FriendsDTO> listPendingInviteDTO = new ArrayList<>()  ; 
		List<FriendsDTO> listAcceptInviteDTO = new ArrayList<>()  ; 
		List<User> getListFriends = userRepo.getListFriends("agree", userDataBase.getId())  ; 
		List<User> getListPendingInvite = userRepo.getListPendingInvite(userDataBase.getId()) ; 
		List<User> getListAcceptInvite = userRepo.getListAcceptInvite(userDataBase.getId()) ; 
		for(User user:getListFriends)
		{
			FriendsDTO friends = model.map(user, FriendsDTO.class)  ;
			listFriendsDTO.add(friends) ; 
		}
		for(User user:getListPendingInvite)
		{
			FriendsDTO friends = model.map(user, FriendsDTO.class)  ;
			listPendingInviteDTO.add(friends) ; 
		}
		for(User user:getListAcceptInvite)
		{
			FriendsDTO friends = model.map(user, FriendsDTO.class)  ;
			listAcceptInviteDTO.add(friends) ; 
		}
		profile.setPendingFriends(listPendingInviteDTO);
		profile.setAcceptFriends(listAcceptInviteDTO);
		profile.setFriends(listFriendsDTO);
		
		return profile;
	}
	@Override
	public List<UserDTO> getListUser(String token ) {
		String username = jwtService.extractUserName(token)  ; 
		User userFinded = userRepo.findByUsername(username) ; 
		List<User> userDataBase = friendsRepo.getListUnlinkedUser(userFinded.getId()) ; 
		List<UserDTO> userListDTO = new ArrayList<>() ; 
		for(User user:userDataBase)
		{
			UserDTO userDTO = model.map(user, UserDTO.class)  ; 
			userListDTO.add(userDTO) ; 
		}
		return userListDTO;
	}
	@Override
	public ProfileDTO getDetailUser(long id) {
		User userDataBase = userRepo.findById(id).orElse(null) ; 
		ProfileDTO profileDTO =model.map(userDataBase, ProfileDTO.class)  ; 
		List<User> friendsListDataBase = userRepo.getListFriends("agree",id) ; 
		List<FriendsDTO> friendListDTO = new ArrayList<>()  ; 
		for(User user:friendsListDataBase)
		{
			FriendsDTO friendsDTO = model.map(user, FriendsDTO.class)  ; 
			friendListDTO.add(friendsDTO) ; 
 		}
		profileDTO.setFriends(friendListDTO);
 		return profileDTO;
	}
	@Override
	public String requestFriends(long id, String token) {
		String username = jwtService.extractUserName(token) ; 
		User sender = userRepo.findByUsername(username) ;
		if(id == sender.getId()) throw new DulicateUserException("khong hop le !!!!") ; 
		User recevice = userRepo.findById(id).orElse(null)  ;  
		if(friendsRepo.checkRequest(sender.getId(), id) > 0 ) 
		{
			throw new DulicateUserException("ban da gui loi moi ket ban roi")  ; 
		}
		FriendRequest friendRequest  = new FriendRequest()  ;
		friendRequest.setCreatedAt(LocalDate.now());
		friendRequest.setUpdateAt(LocalDate.now());
		friendRequest.setReceviceId(recevice);
		friendRequest.setSenderId(sender);
		friendRequest.setStatus("pending");
		FriendRequest save = friendsRepo.save(friendRequest) ; 
		FriendsDTO friendsDTO = new FriendsDTO() ; 
		friendsDTO.setUsername(username);
		friendsDTO.setId(sender.getId());
		friendsDTO.setAvatarUrl(sender.getAvatarUrl());
		friendsDTO.setCreatedAt(save.getCreatedAt().toString());
		friendsDTO.setEmail(sender.getEmail());
		friendsDTO.setFullName(sender.getFullName());
		System.out.println("nguoi nhan: " + recevice.getUsername())  ; 
		
		messagingTemplate.convertAndSendToUser(
				username, 
				"/queue/sendsInvite", 
				friendsDTO);
		messagingTemplate.convertAndSendToUser(
				recevice.getUsername(), 
				"/queue/sendsInvite", 
				friendsDTO);
		return "done";
	}
	@Override
	public List<FriendsDTO> getListFriends(String token) {
		String username = jwtService.extractUserName(token) ; 
		long idUser = userRepo.findByUsername(username).getId()  ; 
		List<User> listUserAcceptInvite = userRepo.getListFriends("pending", idUser) ; 
		List<FriendsDTO> friendsRequest = new ArrayList<>()  ; 
		for(User user: listUserAcceptInvite)
		{
			FriendRequest friends = friendsRepo.getRepone(idUser, user.getId()) ; 
			FriendsDTO friendsDTO = model.map(user, FriendsDTO.class) ;
			friendsDTO.setCreatedAt(friends.getCreatedAt().toString());
			friendsRequest.add(friendsDTO) ; 
		}
		return friendsRequest ;
	}
	@Override
	public String reponseInvite(long id, String reponse , String token) {
		String username = jwtService.extractUserName(token)  ; 
		User userDataBase = userRepo.findByUsername(username)  ;
		User userRecevice = userRepo.findById(id).orElse(null) ;
 		FriendRequest friendRequestDataBase = friendsRepo.getRepone(userDataBase.getId(), id)  ; 
		if(reponse == null) friendsRepo.deleteById(friendRequestDataBase.getId());
		else 
		{
			if(reponse.equals("agree"))
			{
				Conversation conversationDataBase = new Conversation()  ; 
				conversationDataBase.setType("dm");
				conversationDataBase.setCreateBy(userDataBase);
				conversationDataBase.setUpdateAt(LocalDate.now());
				conversationDataBase.setCreatedAt(LocalDate.now());
				Conversation save = conversationRepo.save(conversationDataBase)  ;
				for(int i = 0 ; i<2 ; i ++)
				{
					ConversationMember cmDataBase= new ConversationMember() ; 
					cmDataBase.setConversationId(conversationDataBase);
					if(i==0) 
					{
						cmDataBase.setUserId(userDataBase);
					}
					else 
					{
						cmDataBase.setUserId(userRepo.findById(id).orElse(null));
					}
					
					cmDataBase.setIsOut(false);
					cmDataBase.setJoinAt(LocalDate.now());
					cmRepo.save(cmDataBase)  ;
				}
				Map<String,Object> updateUser = new HashMap<>() ; 
				List<ChatDetailsDTO> chatDetails = new ArrayList<>()  ; 
				updateUser.put("id", save.getId())  ; 
				updateUser.put("idRecevice" , id)  ; 
				updateUser.put("name",userRecevice.getUsername()) ; 
				updateUser.put("file_image", userRecevice.getAvatarUrl());
				updateUser.put("type", "dm") ; 
				updateUser.put("chatDetails", chatDetails) ;
				messagingTemplate.convertAndSendToUser(
						userRecevice.getUsername(), 
						"/queue/friend/reponseInvite", 
						 updateUser);
				messagingTemplate.convertAndSendToUser(
						userDataBase.getUsername(), 
						"/queue/friend/reponseInvite", 
						 updateUser);
				
			}
			friendRequestDataBase.setStatus(reponse);
			friendRequestDataBase.setUpdateAt(LocalDate.now()); 
			friendsRepo.save(friendRequestDataBase) ;
		}
		
		return "done";
	}
	@Override
	public String sendsDirectMessages(long idRecevice, String token , String contens , MultipartFile file_images , MultipartFile file_url , Long idReply) throws IOException {
		String username = jwtService.extractUserName(token)  ; 
		User userDataBase = userRepo.findByUsername(username) ;
		ConversationMember cmDataBase = conversationRepo.checkExist(idRecevice, userDataBase.getId())  ; 
		if(cmDataBase == null )
		{
			
			Conversation conversationDataBase = new Conversation()  ; 
			conversationDataBase.setType("dm");
			conversationDataBase.setCreateBy(userDataBase);
			conversationDataBase.setUpdateAt(LocalDate.now());
			conversationDataBase.setCreatedAt(LocalDate.now());
			conversationRepo.save(conversationDataBase)  ;
			for(int i = 0 ; i<2 ; i ++)
			{
				cmDataBase= new ConversationMember() ; 
				cmDataBase.setConversationId(conversationDataBase);
				if(i==0) 
				{
					cmDataBase.setUserId(userDataBase);
				}
				else 
				{
					cmDataBase.setUserId(userRepo.findById(idRecevice).orElse(null));
				}
				
				cmDataBase.setIsOut(false);
				cmDataBase.setJoinAt(LocalDate.now());
				cmRepo.save(cmDataBase)  ;
			}
			 
		}
		Messages messagesDataBase = new Messages()  ; 
		if(contens!=null)
		{
			messagesDataBase.setContent(contens);
			messagesDataBase.setFileSize(contens);
		}
		if(file_images!=null)
		{
			messagesDataBase.setContent(file_images.getOriginalFilename());
			messagesDataBase.setFileName(file_images.getOriginalFilename());
		}
		if(idReply!=null)
		{
			Messages messagesReply = messagesRepo.findById(idReply).orElse(null)  ;
			messagesDataBase.setReplyMessageId(messagesReply);
		}
		messagesDataBase.setConversationId(cmDataBase.getConversationId());
		messagesDataBase.setSenderId(userDataBase);
		messagesDataBase.setIsEdit(false);
		messagesDataBase.setIsDelete(false)  ; 
		messagesDataBase.setCreatedAt(LocalDate.now());
		messagesDataBase.setUpdateAt(LocalDate.now());
		Messages savedMessage = messagesRepo.save(messagesDataBase);
		List<MessageReaction> listMessagesReaction = messagesReactionRepo.getListMessagesReactionByMessagesId(savedMessage.getId())  ; 
		List<ReactionChatDTO> listReactionChatDTO = new ArrayList<>()  ; 
		for(MessageReaction messagesReaction:listMessagesReaction )
		{
			ReactionChatDTO reactionChatDTO = new ReactionChatDTO() ; 
			reactionChatDTO.setContents(messagesReaction.getReaction());
			reactionChatDTO.setUsername(messagesReaction.getUserId().getUsername());
			listReactionChatDTO.add(reactionChatDTO) ; 
		}
        
        try {
        	String replyContent = savedMessage.getReplyMessageId() != null 
        	        ? savedMessage.getReplyMessageId().getContent() 
        	        : null;
        	    
            Map<String, Object> messageData = new HashMap<>();
            messageData.put("id", savedMessage.getId());
            messageData.put("reply_contents", replyContent);
            messageData.put("content", savedMessage.getContent());
            messageData.put("sender", savedMessage.getSenderId().getUsername());
            messageData.put("createAt", savedMessage.getCreatedAt().toString());
            messageData.put("reactionChat",listReactionChatDTO );
            
            
            messagingTemplate.convertAndSend(
                "/topic/chat/" + savedMessage.getConversationId().getId(), 
                messageData
            );
            ReplyChatDTO replyChat = new ReplyChatDTO() ; 
            replyChat.setReplyChat(replyContent);
            if(savedMessage.getFileName()!=null)
            {
            	replyChat.setType("image");
            }
            else if(savedMessage.getFileSize()!=null)
            {
            	replyChat.setType("string");
            }
            
            Map<String, Object> chatUpdate = new HashMap<>();
            chatUpdate.put("id", savedMessage.getId());
            chatUpdate.put("conversation", cmDataBase.getConversationId().getId()) ; 
            chatUpdate.put("reply_contents", replyChat);
            chatUpdate.put("contents", savedMessage.getContent());
            chatUpdate.put("sender", savedMessage.getSenderId().getUsername());
            chatUpdate.put("createdAt", savedMessage.getCreatedAt().toString());
            chatUpdate.put("reactionChat",listReactionChatDTO );
            chatUpdate.put("isEdit", savedMessage.getIsEdit()) ; 
            if(savedMessage.getFileName() !=null)
            {
            	chatUpdate.put("type", "image") ; 
            }
            else chatUpdate.put("type", "string") ; 

            User receiverUser = userRepo.findById(idRecevice).orElse(null);

            System.out.println("WEBSOCKET SEND DEBUG ===");
            System.out.println(" Sender: " + userDataBase.getUsername() + " (ID: " + userDataBase.getId() + ")");
            System.out.println(" Receiver ID: " + idRecevice);

            if (receiverUser != null) {
                System.out.println(" Receiver: " + receiverUser.getUsername());
                System.out.println(" Sending to: /user/" + receiverUser.getUsername() + "/queue/chatUpdates");
                
                messagingTemplate.convertAndSendToUser(
                    receiverUser.getUsername(),       
                    "/queue/chatUpdates", 
                    chatUpdate
                );
                System.out.println("Message sent to receiver: " + receiverUser.getUsername());
            } else {
                System.out.println(" Receiver not found for ID: " + idRecevice);
            }

            System.out.println(" Sending to sender: /user/" + userDataBase.getUsername() + "/queue/chatUpdates");
            messagingTemplate.convertAndSendToUser(
                userDataBase.getUsername(),          
                "/queue/chatUpdates", 
                chatUpdate
            );
            System.out.println("Message sent to sender: " + userDataBase.getUsername());
            System.out.println(" ChatUpdate data: " + chatUpdate);

            System.out.println("Message sent via WebSocket successfully");
            
            System.out.println("Message sent via WebSocket successfully");
            
        } catch (Exception e) {
            System.err.println("Error sending WebSocket message: " + e.getMessage());
       
        }
		
		
		return "done";
	}
	@Override
	public List<ChatInforDTO> TotalChat(String token) {
		String username = jwtService.extractUserName(token)  ; 
		User userDataBase = userRepo.findByUsername(username)  ; 
		List<Conversation> getListUserConversation = conversationRepo.getListUserConversation(userDataBase.getId())  ; 
		List<ChatInforDTO> chatListInforDTO = new ArrayList<>() ; 
		for(Conversation conversation:getListUserConversation)
		{
		
			
			ChatInforDTO chatInforDTO = new ChatInforDTO() ; 
			chatInforDTO.setId(conversation.getId());
			chatInforDTO.setType(conversation.getType());
			if(conversation.getType().equals("dm")) 
			{
				User  userChat = cmRepo.getUserChat(conversation.getId(), username)  ;
				chatInforDTO.setName(userChat.getUsername());
				chatInforDTO.setFile_image(userChat.getAvatarUrl());
				chatInforDTO.setIdRecevice(userChat.getId());
				
			}
			else if(conversation.getType().equals("gm")) 
			{
				chatInforDTO.setName(conversation.getName());
				chatInforDTO.setFile_image(conversation.getAvatarUrl());
				
			}
			List<ChatDetailsDTO> listChatDetailsDTO = new ArrayList<>()  ; 
			List<Messages> ListChat = messagesRepo.ChatList(conversation.getId()) ; 
			for(Messages chat : ListChat)
			{
				if(chat.getIsDelete()) continue  ;
				List<MessageReaction> listMessagesReaction = messagesReactionRepo.getListMessagesReactionByMessagesId(chat.getId())  ; 
				List<ReactionChatDTO> listReactionChatDTO = new ArrayList<>()  ; 
				for(MessageReaction messagesReaction:listMessagesReaction )
				{
					ReactionChatDTO reactionChatDTO = new ReactionChatDTO() ; 
					reactionChatDTO.setContents(messagesReaction.getReaction());
					reactionChatDTO.setUsername(messagesReaction.getUserId().getUsername());
					reactionChatDTO.setMessgaeId(chat.getId());
					listReactionChatDTO.add(reactionChatDTO) ; 
				}
				ChatDetailsDTO chatDetailsDTO = new ChatDetailsDTO()  ; 
				chatDetailsDTO.setId(chat.getId());
				chatDetailsDTO.setConversation(chat.getConversationId().getId());
				chatDetailsDTO.setSender(chat.getSenderId().getUsername());
				chatDetailsDTO.setContents(chat.getContent());
				chatDetailsDTO.setCreateAt( chat.getCreatedAt().toString());
				chatDetailsDTO.setIsEdit(chat.getIsEdit());
				if(chat.getFileName()!=null)
				{
					chatDetailsDTO.setType("image");
				}
				else if(chat.getFileName()==null)
				{
					chatDetailsDTO.setType("string");
				}
				if(chat.getReplyMessageId()!=null)
				{
					ReplyChatDTO replyDTO = new ReplyChatDTO() ; 
					replyDTO.setReplyChat(chat.getReplyMessageId().getContent());
					if(chat.getReplyMessageId().getFileName() !=null)
		            {
						replyDTO.setType("image") ; 
		            }
		            else replyDTO.setType("string");
							
					chatDetailsDTO.setReply_contents(replyDTO);
				}
				chatDetailsDTO.setReactionChat(listReactionChatDTO);
				listChatDetailsDTO.add(chatDetailsDTO) ; 
			}
			chatInforDTO.setChatDetails(listChatDetailsDTO);
			chatListInforDTO.add(chatInforDTO) ; 
		
			
		}
		return chatListInforDTO;
	}
	@Override
	public long CreateGroup(String nameGroup, String token , MultipartFile image , List<Long> idMember) {
		String username = jwtService.extractUserName(token)  ; 
		User createBy = userRepo.findByUsername(username)  ; 
		Conversation conversation = new Conversation() ; 
		conversation.setName(nameGroup);
		conversation.setAvatarUrl(image.getOriginalFilename());
		conversation.setCreateBy(createBy);
		conversation.setCreatedAt(LocalDate.now()); 
		conversation.setType("gm");
		conversation.setUpdateAt(LocalDate.now());
		Conversation save = conversationRepo.save(conversation) ; 
		ConversationMember conversationMember = new ConversationMember()  ; 
		conversationMember.setConversationId(conversation);
		conversationMember.setJoinAt(LocalDate.now());
		conversationMember.setUserId(createBy);
		conversationMember.setRole("create");
		conversationMember.setIsOut(false);
		cmRepo.save(conversationMember) ; 
		for(long id:idMember)
		{
			User member = userRepo.findById(id).orElse(null)  ;
			ConversationMember conversationMember1 = new ConversationMember()  ; 
			conversationMember1.setConversationId(conversation);
			conversationMember1.setJoinAt(LocalDate.now());
			conversationMember1.setUserId(member);
			conversationMember1.setRole("member");
			conversationMember1.setIsOut(false);
			cmRepo.save(conversationMember1) ; 
		}
		Map<String,Object> updateUser = new HashMap<>() ; 
		List<ChatDetailsDTO> chatDetails = new ArrayList<>()  ; 
		updateUser.put("id", save.getId())  ; 
		updateUser.put("idRecevice" , 0)  ; 
		updateUser.put("name",save.getName()) ; 
		updateUser.put("file_image", save.getAvatarUrl());
		updateUser.put("type", "gm") ; 
		updateUser.put("chatDetails", chatDetails) ;
		messagingTemplate.convertAndSendToUser(
				username ,
				"/queue/addGroups" ,
				 updateUser);
		for(long id : idMember)
		{
			User userMember = userRepo.findById(id).orElse(null)  ; 
			messagingTemplate.convertAndSendToUser(
					userMember.getUsername() ,
					"/queue/addGroups" ,
					 updateUser);
		}
		
		return save.getId(); 
	}
	@Override
	public List<FriendsDTO> getFriends(String token) {
		String username = jwtService.extractUserName(token)  ; 
		long id = userRepo.findByUsername(username).getId()  ; 
		List<User> friendsList = userRepo.ListFriends("agree", id)  ; 
		List<FriendsDTO> getListFriends = new ArrayList<>()  ; 
		for(User user:friendsList)
		{
			FriendsDTO friends = model.map(user, FriendsDTO.class)  ; 
			getListFriends.add(friends)  ; 
		}
 		return getListFriends;
	}
	@Override
	public String sendsGroups(String contents, MultipartFile file, String token , long idGroups, Long idReply ) {
		String username = jwtService .extractUserName(token) ; 
		User sender = userRepo.findByUsername(username) ; 
		if(cmRepo.checkOutGroups(idGroups, sender.getId())) 
		{
			throw new DulicateUserException("ban da out nhom nay roi")  ; 
		}
		Messages messages = new Messages()  ; 
		messages.setConversationId(conversationRepo.findById(idGroups).orElse(null));
		messages.setCreatedAt(LocalDate.now());
		messages.setIsDelete(false) ; 
		messages.setSenderId(sender);
		messages.setIsEdit(false) ; 
		messages.setUpdateAt(LocalDate.now());
		if(contents !=null)
		{
			messages.setContent(contents);
			messages.setFileSize(contents);
		}
		else if(file!=null)
		{
			messages.setContent(file.getOriginalFilename());
			messages.setFileName(file.getOriginalFilename() );
		}
		if(idReply!=null)
		{
			Messages messagesReply = messagesRepo.findById(idReply).orElse(null)  ;
			messages.setReplyMessageId(messagesReply);
		}
		Messages savedMessage = messagesRepo.save(messages);
		List<MessageReaction> listMessagesReaction = messagesReactionRepo.getListMessagesReactionByMessagesId(savedMessage.getId())  ; 
		List<ReactionChatDTO> listReactionChatDTO = new ArrayList<>()  ; 
		for(MessageReaction messagesReaction:listMessagesReaction )
		{
			ReactionChatDTO reactionChatDTO = new ReactionChatDTO() ; 
			reactionChatDTO.setContents(messagesReaction.getReaction());
			reactionChatDTO.setUsername(messagesReaction.getUserId().getUsername());
			listReactionChatDTO.add(reactionChatDTO) ; 
		}
        
        try {
        	String replyContent = savedMessage.getReplyMessageId() != null 
        	        ? savedMessage.getReplyMessageId().getContent() 
        	        : null;
            ReplyChatDTO replyChat = new ReplyChatDTO() ; 
            replyChat.setReplyChat(replyContent);
            if(savedMessage.getFileName()!=null)
            {
            	replyChat.setType("image");
            }
            else if(savedMessage.getFileSize()!=null)
            {
            	replyChat.setType("string");
            }
            
            Map<String, Object> chatUpdate = new HashMap<>();
            chatUpdate.put("id", savedMessage.getId());
            chatUpdate.put("conversation", idGroups) ; 
            chatUpdate.put("reply_contents", replyChat);
            chatUpdate.put("contents", savedMessage.getContent());
            chatUpdate.put("sender", savedMessage.getSenderId().getUsername());
            chatUpdate.put("createdAt", savedMessage.getCreatedAt().toString());
            chatUpdate.put("reactionChat",listReactionChatDTO );
            chatUpdate.put("isEdit", savedMessage.getIsEdit()) ; 
            if(savedMessage.getFileName() !=null)
            {
            	chatUpdate.put("type", "image") ; 
            }
            else chatUpdate.put("type", "string") ; 

            messagingTemplate.convertAndSend(
            	    "/topic/group/" + idGroups, 
            	    chatUpdate
            	);

           
           
            
        } catch (Exception e) {
            System.err.println("Error sending WebSocket message: " + e.getMessage());
       
        }
		return "done";
	}
	@Override
	public String addMember(String token, List<Long> idMember, long idGroups) {
		String username = jwtService.extractUserName(token)  ; 
		Conversation conversationDataBase = conversationRepo.getGroupsByIdAndCreated(username, idGroups) ; 
		
		if(conversationDataBase ==null) throw new DulicateUserException("chi admin moi co quyen them thanh vien")  ; 
		for (Long id : idMember)
		{
			
			User member = userRepo.findById(id).orElse(null) ; 
			ConversationMember conversationMember = cmRepo.getConversationMemberinUser(idGroups, id) ; 
			if(conversationMember !=null)
			{
				if(conversationMember.getIsOut())
				{
					conversationMember.setIsOut(false);  
					conversationMember.setJoinAt(LocalDate.now());
					conversationMember.setLeftAt(null); 
					
				}
				else  throw new DulicateUserException("nguoi dung " + member.getUsername() + " da ton tai trong nhom roi !!!")  ; 
			}
			else 
			{
				conversationMember = new ConversationMember() ; 
				conversationMember.setConversationId(conversationDataBase);
				conversationMember.setUserId(member); 
				conversationMember.setIsOut(false);
				conversationMember.setJoinAt(LocalDate.now());
				conversationMember.setRole("member");
			
			}
			cmRepo.save(conversationMember) ; 
			
		}
		return "done";
	}
	@Override
	public String delMember(String token, long idGroups, long idUser) {
		String username = jwtService.extractUserName(token)  ; 
		User userDataBase = userRepo.findByUsername(username) ; 
		if(userDataBase.getId()!=idUser && cmRepo.countAuthorUserInGroups(idGroups, userDataBase.getId())==0)
		{
			throw new DulicateUserException("ban khong co quyen xoa nguoi khac ra khoi nhom")  ; 
		}
		ConversationMember conversationMember = cmRepo.getConversationMemberinUser(idGroups, idUser) ; 
		conversationMember.setIsOut(true); 
		conversationMember.setLeftAt(LocalDate.now()); 
		cmRepo.save(conversationMember)  ; 
 		return "done";
	}
	@Override
	public ChatInforDTO DetailChat(String token, long idConversation) {
		String username = jwtService.extractUserName(token) ; 
		Conversation conversation = conversationRepo.findById(idConversation).orElse(null)  ; 
		ChatInforDTO chatInforDTO = new ChatInforDTO() ; 
		chatInforDTO.setId(conversation.getId());
		if(conversation.getType().equals("dm")) 
		{
			User  userChat = cmRepo.getUserChat(conversation.getId(), username)  ;
			chatInforDTO.setName(userChat.getUsername());
			chatInforDTO.setFile_image(userChat.getAvatarUrl());
		}
		else if(conversation.getType().equals("gm")) 
		{
			chatInforDTO.setName(conversation.getName());
			chatInforDTO.setFile_image(conversation.getAvatarUrl());
			
		}
		List<ChatDetailsDTO> listChatDetailsDTO = new ArrayList<>()  ; 
		List<Messages> ListChat = messagesRepo.ChatList(conversation.getId()) ; 
		for(Messages chat : ListChat)
		{
			
			if(chat.getIsDelete()) continue  ; 
			List<MessageReaction> listMessagesReaction = messagesReactionRepo.getListMessagesReactionByMessagesId(chat.getId())  ; 
			List<ReactionChatDTO> listReactionChatDTO = new ArrayList<>()  ; 
			for(MessageReaction messagesReaction:listMessagesReaction )
			{
				ReactionChatDTO reactionChatDTO = new ReactionChatDTO() ; 
				reactionChatDTO.setContents(messagesReaction.getReaction());
				reactionChatDTO.setUsername(messagesReaction.getUserId().getUsername());
				listReactionChatDTO.add(reactionChatDTO) ; 
			}
 			ChatDetailsDTO chatDetailsDTO = new ChatDetailsDTO()  ; 
			chatDetailsDTO.setId(chat.getId());
			chatDetailsDTO.setSender(chat.getSenderId().getUsername());
			chatDetailsDTO.setContents(chat.getContent());
			if(chat.getReplyMessageId()!=null)
			{
				ReplyChatDTO replyDTO = new ReplyChatDTO() ; 
				replyDTO.setReplyChat(chat.getReplyMessageId().getContent());
				if(chat.getReplyMessageId().getFileName() !=null)
	            {
					replyDTO.setType("image") ; 
	            }
	            else replyDTO.setType("string");
						
				chatDetailsDTO.setReply_contents(replyDTO);
			}
			chatDetailsDTO.setReactionChat(listReactionChatDTO);
			
			listChatDetailsDTO.add(chatDetailsDTO) ; 
		}
		chatInforDTO.setChatDetails(listChatDetailsDTO);
		return chatInforDTO;
	}
	@Override
	public String delMessages(String token, long idMessages) {
		String username = jwtService.extractUserName(token)  ; 
		Messages messages = messagesRepo.getChatByIdAndIdSender(idMessages, username) ; 
		if(messages==null) 
		{
			throw new DulicateUserException("doan tin nhan nay khong phai do ban nhan, nen khong the chinh sua lai duoc!!!")  ; 
		}
		messages.setIsDelete(true);
		messages.setUpdateAt(LocalDate.now());
		messagesRepo.save(messages)  ; 
		return "done";
	}
	@Override
	public String RecoverMessages(String token, long idMessages) {
		String username = jwtService.extractUserName(token)  ; 
		Messages messages = messagesRepo.getChatByIdAndIdSender(idMessages, username) ; 
		if(messages==null) 
		{
			throw new DulicateUserException("doan tin nhan nay khong phai do ban nhan, nen khong the chinh sua lai duoc!!!")  ; 
		}
		messages.setIsDelete(false);
		messages.setUpdateAt(LocalDate.now());
		messagesRepo.save(messages)  ; 
		return "done";
	}
	@Override
	public String ChangeChat(long idMessages, String token, String contents, MultipartFile file) {
		String username = jwtService.extractUserName(token)  ; 
		Messages messages = messagesRepo.getChatByIdAndIdSender(idMessages, username) ; 
		if(messages==null) 
		{
			throw new DulicateUserException("doan tin nhan nay khong phai do ban nhan, nen khong the chinh sua lai duoc!!!")  ; 
		}
		if(contents!=null)
		{
			messages.setContent(contents);
			messages.setFileSize(contents);
		}
		else if(file!=null) 
		{
			messages.setContent(file.getOriginalFilename());
			messages.setFileName(file.getOriginalFilename());
		}
		messages.setUpdateAt(LocalDate.now()); 
		return "done";
	}
	@Override
	public String likeChat(String contents, String token , long idChat) {
		String username = jwtService.extractUserName(token) ; 
		User sender = userRepo.findByUsername(username)  ; 
		Messages messages = messagesRepo.findById(idChat).orElse(null)  ; 
		MessageReaction messagesReaction = messagesReactionRepo.getMessagesReactionByUserIdAndMessagesId(sender.getId(), idChat) ; 
		if(messagesReaction== null )
		{
			messagesReaction = new MessageReaction()  ; 
			messagesReaction.setCreatedAt(LocalDate.now());  
			messagesReaction.setReaction(contents); 
			messagesReaction.setMessagesId(messages);
			messagesReaction.setUserId(sender); 
		}
		else 
		{
			messagesReaction.setCreatedAt(LocalDate.now());  
			messagesReaction.setReaction(contents); 
		}
		MessageReaction save = messagesReactionRepo.save(messagesReaction)  ;
		ChatDetailsDTO chatDetails = new ChatDetailsDTO() ; 
		chatDetails.setContents(messages.getContent());
		chatDetails.setConversation(messages.getConversationId().getId());
		chatDetails.setCreateAt(messages.getCreatedAt().toString()); 
		if(messages.getIsEdit())
		{
			chatDetails.setIsEdit(messages.getIsEdit()); 
		}
		
		chatDetails.setId(messages.getId());
		chatDetails.setSender(messages.getSenderId().getUsername());
		List<ReactionChatDTO> reactionListDTO = new ArrayList<>() ; 
		
			
		ReplyChatDTO  replyDTO = new ReplyChatDTO() ;
		if(messages.getReplyMessageId()!=null)
		{
			replyDTO.setReplyChat(messages.getReplyMessageId().getContent());
			if(messages.getReplyMessageId().getFileName() !=null)
	        {
				replyDTO.setType("image") ; 
	        }
	        else replyDTO.setType("string");
		}
		
		chatDetails.setReply_contents(replyDTO);
		List<MessageReaction> reactionMessages = messages.getMessageReaction() ; 
		if(!reactionMessages.isEmpty())
		{
			for(MessageReaction reaction : messages.getMessageReaction())
			{
				ReactionChatDTO reactionDTO = new ReactionChatDTO()  ; 
				reactionDTO.setContents(reaction.getReaction());
				reactionDTO.setMessgaeId(messages.getId()); 
				reactionDTO.setUsername(reaction.getUserId().getUsername());
				reactionListDTO.add(reactionDTO)  ; 
			}
		}
		
		ReactionChatDTO reactionDTO = new ReactionChatDTO()  ; 
		reactionDTO.setContents(save.getReaction());
		reactionDTO.setMessgaeId(messages.getId()); 
		reactionDTO.setUsername(save.getUserId().getUsername());
		reactionListDTO.add(reactionDTO)  ; 
		chatDetails.setReactionChat(reactionListDTO);
		
				
	
		messagingTemplate.convertAndSend(
				"/topic/updateReaction/" + messages.getConversationId().getId() , 
				chatDetails 
				)  ; 
		return "done";
	}
	
	

}

