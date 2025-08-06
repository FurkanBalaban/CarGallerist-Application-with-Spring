package com.furkanbalaban.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.furkanbalaban.controller.IRestAuthenticationController;
import com.furkanbalaban.controller.RestBaseController;
import com.furkanbalaban.controller.RootEntity;
import com.furkanbalaban.dto.AuthRequest;
import com.furkanbalaban.dto.AuthResponse;
import com.furkanbalaban.dto.DtoUser;
import com.furkanbalaban.dto.RefreshTokenRequest;
import com.furkanbalaban.service.IAuthenticationService;
import com.furkanbalaban.service.impl.AuthenticationServiceImpl;

import jakarta.validation.Valid;


@RestController
public class RestAuthenticationControllerImpl extends RestBaseController implements IRestAuthenticationController{

	@Autowired
	private AuthenticationServiceImpl authenticationService;
	
	
	
	@PostMapping("/register")
	@Override
	public RootEntity<DtoUser> register(@Valid @RequestBody AuthRequest input) {
		
	

		return ok(authenticationService.register(input));
	}



	@PostMapping("/authenticate")
	@Override
	public RootEntity<AuthResponse> authenticate(@Valid @RequestBody AuthRequest input) {
		return ok(authenticationService.authenticate(input));
	}


    @PostMapping("refreshToken")
	@Override
	public RootEntity<AuthResponse> refreshToken(@Valid @RequestBody RefreshTokenRequest input) {

		return ok(authenticationService.refreshToken(input));
	}
	
	
	
	
	
	

}
