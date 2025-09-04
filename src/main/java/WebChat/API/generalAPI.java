package WebChat.API;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.websocket.server.PathParam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import WebChat.Model.ChatInforDTO;
import WebChat.Model.FriendsDTO;
import WebChat.Model.ProfileDTO;
import WebChat.Model.UserDTO;
import WebChat.Request.CreateGroupRequest;
import WebChat.Service.GeneralService;
import org.springframework.http.MediaType;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class generalAPI {
	@Autowired
	private GeneralService service ; 
	// xem thong tin cua minh 
	@GetMapping("/api/user/getProfile")
	public ProfileDTO getProfile(@RequestHeader("Authorization") String auth)
	{
		String token = auth.replace("Bearer ", "")  ; 
		return service.getProfile(token) ; 
	}
	// danh sach nguoi dung chua la ban be 
	@GetMapping("/api/getUser")
	public List<UserDTO> getListUser(@RequestHeader("Authorization") String auth)
	{
		String token = auth.replace("Bearer ", "")  ; 
		return service.getListUser(token) ; 
	}
	// xem chi tiet nguoi dung
	@GetMapping("/api/getUser/{id}")
	public ProfileDTO getDetailUser(@PathVariable("id") long id)
	{
		return service.getDetailUser(id) ; 
	}
	// gui yeu cau ket ban
	@PostMapping("/api/requestFriends/{id}")
	public String requestFriends(@PathVariable("id") long id ,@RequestHeader("Authorization") String auth )
	{
		String token = auth.replace("Bearer ", "")  ; 
		return service.requestFriends(id, token) ; 
	}
	//xem danh sach loi moi chap nhan ket ban
	@GetMapping("/api/listInvite")
	public List<FriendsDTO> getListFriends(@RequestHeader("Authorization") String auth)
	{
		String token = auth.replace("Bearer ", "")  ; 
		return service.getListFriends(token) ; 
	}
	
	// hien thi ds ban be 
	@GetMapping("/api/getFriends")
	public List<FriendsDTO> getFriends(@RequestHeader("Authorization") String auth)
	{
		String token  = auth.replace("Bearer ","") ; 
		return service.getFriends(token);
	}
	// chap nhan/tu choi loi moi ket ban
	@PatchMapping("/api/reponseInvite")
	public String reponeInvite(@RequestParam("id") long id , @RequestParam("reponse") String status ,@RequestHeader("Authorization") String auth)
	{
		String token = auth.replace("Bearer ", "")  ; 
		return service.reponseInvite(id, status, token) ; 
	}
	// tao cuoc tro chuyen 
	// direct messages : nhan rieng 
	@PostMapping(value = "/api/sendsDirectMessages/{idRecevice}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public String SendsDirectMessages(@PathVariable("idRecevice") long idRecevice ,@RequestHeader("Authorization") String auth , @RequestPart(value ="contents" , required=false) String contents , @RequestPart(value="file_images",required = false) MultipartFile file_image , @RequestPart(value="file_url",required = false) MultipartFile file_url , @RequestPart(value= "reply", required = false)  Long idReply ) throws IOException
	{
		String token = auth.replace("Bearer ", "")  ; 
		
		
		return service.sendsDirectMessages(idRecevice, token, contents, file_image, file_url, idReply) ; 
	}
	// hien thi tin nhan
	@GetMapping("/api/getTotalChat")
	public List<ChatInforDTO> TotalChat(@RequestHeader("Authorization") String auth)
	{
		String token = auth.replace("Bearer ", "")  ;  
		return service.TotalChat(token) ; 
	}
	// chat chi tiet 
	@GetMapping("/api/getTotalChat/{idConversation}")
	public ChatInforDTO DetailChat(@RequestHeader("Authorization") String auth , @PathVariable("idConversation") long idConversation)
	{
		String token = auth.replace("Bearer ", "")  ; 
		return service.DetailChat(token, idConversation) ; 
	}
	// tao nhom
	@PostMapping(value= "/api/createsGroup" , consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public long CreateGroup(@RequestPart("name_group") String nameGroup , @RequestPart("image_group") MultipartFile image , @RequestHeader("Authorization") String auth , @RequestParam("member") List<Long> id)
	{
		String token = auth.replace("Bearer ", "")  ; 
		return service.CreateGroup(nameGroup, token , image , id) ; 
	}
	// nhan tin trong nhom 
	@PostMapping("/api/sendsGroups")
	public String sendsGroups(@RequestPart(value= "contents", required = false   ) String contents , @RequestPart(value = "file_images",required = false ) MultipartFile file  , @RequestHeader("Authorization") String auth , @RequestParam("idGroups") long idGroups ,  @RequestPart(value = "reply" , required=false) Long idReply)
	{
		String token = auth.replace("Bearer ", "")  ; 
		return service.sendsGroups(contents, file, token, idGroups, idReply) ; 
	}
	
	// them thanh vien trong nhom 
	@PostMapping("/api/addMember/{idGroups}")
	public String addMember(@RequestHeader("Authorization") String auth , @RequestPart("idMember") List<Long> idMember ,@PathVariable("idGroups") long idGroups) 
	{
		String token = auth.replace("Bearer ", "")  ; 
		return service.addMember(token, idMember, idGroups) ; 
	}
	// xoa thanh vien  
	@PatchMapping("/api/delMember")
	public String delMember(@RequestHeader("Authorization") String auth , @RequestParam("idGroups") long idGroups , @RequestParam("idUser") long idUser ) 
	{
		String token = auth.replace("Bearer ", "")  ; 
		return service.delMember(token, idGroups, idUser) ;
	}
	// xoa tin nhan 
	@PatchMapping("/api/delChat/{idMessages}")
	public String delMessages(@PathVariable("idMessages") long idMessages  , @RequestHeader("Authorization") String auth)
	{
		String token = auth.replace("Bearer ", "")  ; 
		return service.delMessages(token, idMessages) ; 
	}
	// khoi phuc lai tin nhan recoverChat
	@PatchMapping("/api/recoverChat/{idMessages}")
	public String RecoverMessages(@PathVariable("idMessages") long idMessages  , @RequestHeader("Authorization") String auth)
	{
		String token = auth.replace("Bearer ", "")  ; 
		return service.RecoverMessages(token, idMessages) ; 
	}
	// chinh sua lai chat
	@PatchMapping("/api/changeChat/{idMessages}")
	public String ChangeMessages(@PathVariable("idMessages") long idMessages , @RequestHeader("Authorization") String auth , @RequestPart(value = "contents", required = false) String contents , @RequestPart("file") MultipartFile file )
	{
		String token = auth.replace("Bearer ", "")  ; 
		return service.ChangeChat(idMessages, token, contents, file) ; 
	}
	// like doan chat
	@PostMapping("/api/reactionChat/{idChat}")
	public String likeChat(@RequestParam("reaction") String contents , @RequestHeader("Authorization") String auth, @PathVariable("idChat") long idChat )
	{
		String token = auth.replace("Bearer ", "")  ; 
		return service.likeChat(contents, token, idChat) ;
	}
	
}
