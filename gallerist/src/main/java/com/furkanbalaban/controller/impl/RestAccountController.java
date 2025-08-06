package com.furkanbalaban.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.furkanbalaban.controller.IRestAccountController;
import com.furkanbalaban.controller.RestBaseController;
import com.furkanbalaban.controller.RootEntity;
import com.furkanbalaban.dto.DtoAccount;
import com.furkanbalaban.dto.DtoAccountIU;
import com.furkanbalaban.service.IAccountService;

import jakarta.validation.Valid;

@RequestMapping("/rest/api/account")
@RestController
public class RestAccountController extends RestBaseController implements IRestAccountController {
    
	@Autowired
	private IAccountService ıaAccountService;
	
	
	
	@PostMapping("/save")
	@Override
	public RootEntity<DtoAccount> saveAccount(@Valid @RequestBody DtoAccountIU dtoAccountIU) {

		
		
		return ok(ıaAccountService.saveAccount(dtoAccountIU));
	}
	
	
	
	

}
