package WebChat.Service.Implements;

import java.time.LocalDate;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import WebChat.Exception.DulicateUserException;
import WebChat.Model.LoginDTO;
import WebChat.Repository.UserRepo;
import WebChat.Repository.Entity.User;
import WebChat.Request.LoginRequest;
import WebChat.Request.RegisterRequest;
import WebChat.Service.AuthenticationService;
import WebChat.Service.JWTService;
@Service
public class AuthenticationIMPL implements AuthenticationService {
	@Autowired
	private UserRepo userRepo  ; 
	@Autowired
	private ModelMapper model; 
	@Autowired
	private JWTService jwtService; 
	private BCryptPasswordEncoder bcyn= new BCryptPasswordEncoder(12) ;  
	@Override
	public String Register(RegisterRequest register ,MultipartFile image) {
		User  user = userRepo.findByUsername(register.getUsername()) ; 
		if(user == null)
		{
			user = model.map(register, User.class)  ; 
			user.setPassword(bcyn.encode(register.getPassword()));
			user.setCreatedAt(LocalDate.now());
			user.setUpdateat(LocalDate.now());
			user.setAvatarUrl("C:\\Users\\taih1\\Desktop\\hinhanh\\avatar\\"+image.getOriginalFilename());
			userRepo.save(user)  ; 
			return "da tao tai khoan thanh cong" ; 
		}
		throw new DulicateUserException("tai khoan da ton tai") ; 
	}
	@Override
	public LoginDTO login(LoginRequest login) {
		User user = userRepo.findByUsername(login.getUsername()) ;
		if(login.getPassword()==null)
		{
			throw new DulicateUserException("mat khau chua nhap")  ; 
		}
		if(user==null)
		{
			throw new DulicateUserException("ten nguoi dung khong dung") ; 
		}
		boolean isCheck = bcyn.matches(login.getPassword(),user.getPassword() ) ;  
		if(!isCheck)
		{
			throw new DulicateUserException("mat khau khong dung , xin nhap lai")  ;
		}
		LoginDTO loginDTO = model.map(user, LoginDTO.class) ; 
		loginDTO.setToken(jwtService.getToken(user)) ; 
		
		return loginDTO ;
	}

}
