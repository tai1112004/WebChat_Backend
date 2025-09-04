package WebChat.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import WebChat.Model.LoginDTO;
import WebChat.Request.LoginRequest;
import WebChat.Request.RegisterRequest;

public interface AuthenticationService {
	public String Register(RegisterRequest register ,MultipartFile image) ; 
	public LoginDTO login(LoginRequest login) ;
} 
