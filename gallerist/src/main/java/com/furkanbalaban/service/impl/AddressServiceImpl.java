package com.furkanbalaban.service.impl;

import java.util.Date;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.furkanbalaban.dto.DtoAddress;
import com.furkanbalaban.dto.DtoAddressIU;
import com.furkanbalaban.exception.BaseException;
import com.furkanbalaban.exception.ErrorMessage;
import com.furkanbalaban.exception.MessageType;
import com.furkanbalaban.model.Address;
import com.furkanbalaban.repository.AddressRepository;
import com.furkanbalaban.service.IAdressService;

@Service
public class AddressServiceImpl implements IAdressService{
	
	@Autowired
	private AddressRepository addressRepository;

	
	private Address createAddress(DtoAddressIU dtoAddressIU) {
		Address address = new Address();
		address.setCreatTime(new Date());
		
		BeanUtils.copyProperties(dtoAddressIU, address);
		
		
		
		return address;
		
	}
	
	
	@Override
	public DtoAddress saveAddress(DtoAddressIU dtoAddressIU) {
		DtoAddress dtoAddress = new DtoAddress();
		
	Address saveAddress	=  addressRepository.save(createAddress(dtoAddressIU));
		
		BeanUtils.copyProperties(saveAddress, dtoAddress);
		return dtoAddress;
	}
	


}

