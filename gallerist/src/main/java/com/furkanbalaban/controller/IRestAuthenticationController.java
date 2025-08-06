package com.furkanbalaban.controller;

import com.furkanbalaban.dto.AuthRequest;
import com.furkanbalaban.dto.AuthResponse;
import com.furkanbalaban.dto.DtoUser;
import com.furkanbalaban.dto.RefreshTokenRequest;

public interface IRestAuthenticationController {
	
	public RootEntity<DtoUser> register(AuthRequest input);
	
	public RootEntity<AuthResponse> authenticate(AuthRequest input);
	
	public RootEntity<AuthResponse> refreshToken(RefreshTokenRequest input);
	
	

}
