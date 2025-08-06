package com.furkanbalaban.service.impl;

import java.util.Date;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.furkanbalaban.dto.DtoAccount;
import com.furkanbalaban.dto.DtoAddress;
import com.furkanbalaban.dto.DtoCustomer;
import com.furkanbalaban.dto.DtoCustomerIU;
import com.furkanbalaban.exception.BaseException;
import com.furkanbalaban.exception.ErrorMessage;
import com.furkanbalaban.exception.MessageType;
import com.furkanbalaban.model.Account;
import com.furkanbalaban.model.Address;
import com.furkanbalaban.model.Customer;
import com.furkanbalaban.repository.AccountRepository;
import com.furkanbalaban.repository.AddressRepository;
import com.furkanbalaban.repository.CustomerRepository;
import com.furkanbalaban.service.IAccountService;
import com.furkanbalaban.service.IAdressService;
import com.furkanbalaban.service.ICustomerService;

@Service
public class CustomerService implements ICustomerService{
	@Autowired
private CustomerRepository customerRepository;
	
	@Autowired
    private AddressRepository addressRepository;	
	@Autowired
	private AccountRepository accountRepository;
	
	
	public Customer createCustomer(DtoCustomerIU dtoCustomerIU) {
		Optional<Address> optAddress = addressRepository.findById(dtoCustomerIU.getAddressId());
		
		if (optAddress.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST,dtoCustomerIU.getAddressId().toString()));
			
		}
		
		Optional<Account> optAccount = accountRepository.findById(dtoCustomerIU.getAccountId());
		
		if (optAccount.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST,dtoCustomerIU.getAccountId().toString()));
			
		}
		
		
		
		Customer customer = new Customer();
		customer.setCreatTime(new Date());
		
		BeanUtils.copyProperties(dtoCustomerIU, customer);
		
		customer.setAddress(optAddress.get());
		customer.setAccount(optAccount.get());
		
		
		
		
		
		return customer;
	}
	
	
	
	@Override
	public DtoCustomer saveCustomer(DtoCustomerIU dtoCustomerIU) {
		DtoCustomer dtoCustomer = new DtoCustomer();
		DtoAddress dtoAddress = new DtoAddress();
		DtoAccount dtoAccount = new DtoAccount();
		
		Customer savedCustomer = customerRepository.save(createCustomer(dtoCustomerIU));
		
		BeanUtils.copyProperties(savedCustomer, dtoCustomer);
		BeanUtils.copyProperties(savedCustomer.getAddress(), dtoAddress);
		BeanUtils.copyProperties(savedCustomer.getAccount(), dtoAccount);
		
		dtoCustomer.setAccount(dtoAccount);
  		
        dtoCustomer.setAddress(dtoAddress);
        
		
		
		
		
		return dtoCustomer;
}
		

}
