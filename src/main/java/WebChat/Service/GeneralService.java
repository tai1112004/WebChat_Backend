package WebChat.Service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import WebChat.Model.ChatInforDTO;
import WebChat.Model.FriendsDTO;
import WebChat.Model.ProfileDTO;
import WebChat.Model.UserDTO;
import WebChat.Request.CreateGroupRequest;

public interface GeneralService {
	// xem thong tin ca nhan 
	public ProfileDTO getProfile(String token)  ; 
	// xem danh sach nguoi dung 
	public List<UserDTO> getListUser(String token)  ; 
	//chi tiet nguoi dung 
	public ProfileDTO getDetailUser(long id)  ; 
	// gui loi moi ket ban
	public String requestFriends(long id , String token) ;
	// xem danh sach loi moi chap nhan ket ban
	public List<FriendsDTO> getListFriends(String token)  ; 
	//chap nhan or tu choi 
	public String reponseInvite(long id , String reponse , String token) ; 
	//xem ds ban be 
	public List<FriendsDTO> getFriends(String token) ; 
	// tao cuoc tro chuyen 
	// direct messages : nhan tin rieng 
	// gui tin nhan rieng 
	public String sendsDirectMessages(long idRecevice , String token, String contens , MultipartFile file_image, MultipartFile file_url , Long idReply ) throws IOException ;
	//xem toan bo chat 
	public List<ChatInforDTO> TotalChat(String token)  ; 
	// xem chi tiet chat 
	public ChatInforDTO DetailChat(String token , long idConversation)  ; 
	// tao nhom chat
	public long CreateGroup(String  nameGroup , String token, MultipartFile image , List<Long> id) ; 
	// gui tin nhan trong nhom 
	public String sendsGroups(String contents ,MultipartFile file , String token , long idGroups, Long idReply ) ; 
	// them thanh vien trong nhom
	public String addMember(String token , List<Long> idMember , long idGroups)  ; 
	// xoa thanh vien 
	public String delMember(String token , long idGroups , long idUser)  ;
	// xoa tin nhan
	public String delMessages(String token , long idMessages)  ; 
	// khoi phuc tin nhan 
	public String RecoverMessages(String token , long idMessages)  ; 
	// thay doi chat
	public String ChangeChat(long idMessages , String token ,String contents , MultipartFile file  )  ; 
	//  like doan chat
	public String likeChat(String contents , String token , long idChat)  ; 
	} 
	
