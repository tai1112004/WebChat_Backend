package WebChat.API;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import WebChat.Model.LoginDTO;
import WebChat.Request.LoginRequest;
import WebChat.Request.RegisterRequest;
import WebChat.Service.AuthenticationService;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class AuthenticationAPI {
	@Autowired
	private AuthenticationService authenService ;
	@PostMapping("/api/register")
	public String register(@RequestPart("register") RegisterRequest register , @RequestPart("avatar") MultipartFile image)
	{
		return authenService.Register(register , image) ; 
	}
	@PostMapping("api/login")
	public LoginDTO login (@RequestBody LoginRequest login)
	{
		return authenService.login(login)  ; 
	}
}
