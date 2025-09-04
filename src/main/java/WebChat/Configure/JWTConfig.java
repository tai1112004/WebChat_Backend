package WebChat.Configure;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import WebChat.Service.JWTService;
import WebChat.Service.Implements.MyUserDetailsService;
import io.jsonwebtoken.Claims;

@Component
public class JWTConfig extends OncePerRequestFilter {
	@Autowired
	JWTService jwtService  ; 
	@Autowired
	ApplicationContext context ; 
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
			String authen = request.getHeader("Authorization") ; 
			String Token = null; 
			String Username = null ; 
			if(authen!=null && authen.startsWith("Bearer "))
			{
				Token = authen.substring(7) ; 
				Username = jwtService.extractUserName(Token) ; 
			}
			if(Username!=null && SecurityContextHolder.getContext().getAuthentication()==null)
			{
				UserDetails userDetail = context.getBean(MyUserDetailsService.class).loadUserByUsername(Username) ; 
				if(jwtService.validateToken(Token,userDetail)) 
				{
					UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetail, null, userDetail.getAuthorities());
					authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
					SecurityContextHolder.getContext().setAuthentication(authToken);
				}
				
			}
			filterChain.doFilter(request, response);
	}
	
}