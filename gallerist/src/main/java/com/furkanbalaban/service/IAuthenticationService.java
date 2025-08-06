package com.furkanbalaban.service;

import com.furkanbalaban.dto.AuthRequest;
import com.furkanbalaban.dto.AuthResponse;
import com.furkanbalaban.dto.DtoUser;
import com.furkanbalaban.dto.RefreshTokenRequest;
import com.furkanbalaban.model.User;

public interface IAuthenticationService {
	
	 public DtoUser register(AuthRequest input);
	 
	 public AuthResponse authenticate(AuthRequest input);
	 
	 public AuthResponse refreshToken(RefreshTokenRequest input);
	 
	 

}
