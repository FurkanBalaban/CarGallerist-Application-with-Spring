package com.furkanbalaban.controller;

import com.furkanbalaban.dto.DtoAccount;
import com.furkanbalaban.dto.DtoAccountIU;

public interface IRestAccountController {
	
	public RootEntity<DtoAccount> saveAccount(DtoAccountIU dtoAccountIU)
;
	
}
