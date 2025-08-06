package com.furkanbalaban.service.impl;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.furkanbalaban.dto.AuthRequest;
import com.furkanbalaban.dto.AuthResponse;
import com.furkanbalaban.dto.DtoUser;
import com.furkanbalaban.dto.RefreshTokenRequest;
import com.furkanbalaban.exception.BaseException;
import com.furkanbalaban.exception.ErrorMessage;
import com.furkanbalaban.exception.MessageType;
import com.furkanbalaban.jwt.JwtService;
import com.furkanbalaban.model.RefreshToken;
import com.furkanbalaban.model.User;
import com.furkanbalaban.repository.RefreshTokenRepository;
import com.furkanbalaban.repository.UserRepository;
import com.furkanbalaban.service.IAuthenticationService;

@Service
public class AuthenticationServiceImpl implements IAuthenticationService{

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private AuthenticationProvider authenticationProvider;
	
	@Autowired
	private JwtService jwtService;  
	
	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;
	
	@Autowired
	private RefreshTokenRepository refreshTokenRepository;
	
	
	private User createUser(AuthRequest input) {
		
		User user =  new User();
		
		user.setCreatTime(new Date());
		user.setUsername(input.getUsername());
		user.setPassword(bCryptPasswordEncoder.encode(input.getPassword()));

		
		return user;
	}
	
	
	
	
	@Override
	public DtoUser register(AuthRequest input) {
DtoUser dtoUser = new DtoUser();
		
		User savedUser = userRepository.save(createUser(input));
		
		BeanUtils.copyProperties(savedUser, dtoUser);
		
		return dtoUser;
	}


public RefreshToken createRefreshToken(User user) {
	
	RefreshToken refreshToken = new RefreshToken();
	refreshToken.setCreatTime(new Date());
	refreshToken.setExpiredDate(new Date(System.currentTimeMillis()+1000*60*60*4));
	refreshToken.setRefreshToken(UUID.randomUUID().toString());
	refreshToken.setUser(user);
	return refreshToken;
	
}
	
	

	@Override
	public AuthResponse authenticate(AuthRequest input) {
try {
	UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(input.getUsername(), input.getPassword());
	authenticationProvider.authenticate(usernamePasswordAuthenticationToken);
	
Optional<User> optUser =  userRepository.findByUsername(input.getUsername());
	
	String accessToken = jwtService.generateToken(optUser.get());
	
	  RefreshToken savedRefreshToken = refreshTokenRepository.save(createRefreshToken(optUser.get()));
	
	  return new AuthResponse(accessToken, savedRefreshToken.getRefreshToken());

	
} catch (Exception e) {
	throw new BaseException(new ErrorMessage(MessageType.USERNAME_OR_PASSWORD_INVALID,e.getMessage()));
}
	}


public boolean isValidRefreshToken(Date expiredDate) {
	
	return new Date().before(expiredDate);
	
	
	
}
	
	

	@Override
	public AuthResponse refreshToken(RefreshTokenRequest input) {
		Optional<RefreshToken> optRefreshToken = refreshTokenRepository.findByRefreshToken(input.getRefreshToken());
		if (optRefreshToken.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.REFRESH_TOKEN_NOT_FOUND, input.getRefreshToken()));		}
		if (!isValidRefreshToken(optRefreshToken.get().getExpiredDate())) {
			throw new BaseException(new ErrorMessage(MessageType.REFRESH_TOKEN_IS_EXPIRED,input.getRefreshToken()));
			
		}
		User user = optRefreshToken.get().getUser();
		String accesToken = jwtService.generateToken(user);
	 RefreshToken savedRefreshToken	= refreshTokenRepository.save(createRefreshToken(user));
	 
		
		return new AuthResponse(accesToken,savedRefreshToken.getRefreshToken());
	}
	
	}

