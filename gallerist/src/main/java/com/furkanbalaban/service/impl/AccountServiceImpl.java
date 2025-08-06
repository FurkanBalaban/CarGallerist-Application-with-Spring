package com.furkanbalaban.service.impl;

import java.util.Date;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.furkanbalaban.dto.DtoAccount;
import com.furkanbalaban.dto.DtoAccountIU;
import com.furkanbalaban.model.Account;
import com.furkanbalaban.model.Address;
import com.furkanbalaban.repository.AccountRepository;
import com.furkanbalaban.repository.AddressRepository;
import com.furkanbalaban.service.IAccountService;

@Service
public class AccountServiceImpl implements IAccountService{

	@Autowired
	private AccountRepository accountRepository;
	public Account createAccount (DtoAccountIU dtoAccountIU) {
		
		Account account = new Account();
		account.setCreatTime(new Date());
		
		BeanUtils.copyProperties(dtoAccountIU, account);

	return account;	
	}	
	
	@Override
	public DtoAccount saveAccount(DtoAccountIU dtoAccountIU) {
           DtoAccount dtoAccount = new DtoAccount();
           
          Account savedAccount  = accountRepository.save(createAccount(dtoAccountIU));
           

          BeanUtils.copyProperties(savedAccount, dtoAccount);          
		
		return dtoAccount;
	}

	
	
	
}
