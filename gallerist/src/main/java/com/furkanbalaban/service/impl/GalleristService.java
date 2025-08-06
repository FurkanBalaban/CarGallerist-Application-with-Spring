package com.furkanbalaban.service.impl;

import java.util.Date;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.furkanbalaban.dto.DtoAddress;
import com.furkanbalaban.dto.DtoGallerist;
import com.furkanbalaban.dto.DtoGalleristIU;
import com.furkanbalaban.exception.BaseException;
import com.furkanbalaban.exception.ErrorMessage;
import com.furkanbalaban.exception.MessageType;
import com.furkanbalaban.model.Address;
import com.furkanbalaban.model.Gallerist;
import com.furkanbalaban.repository.AddressRepository;
import com.furkanbalaban.repository.GalleristRepository;
import com.furkanbalaban.service.IGalleristService;

@Service
public class GalleristService implements IGalleristService {

	
	
	@Autowired
	private AddressRepository addressRepository;
	
	@Autowired
	private GalleristRepository galleristRepository;
	
	public Gallerist createGallerist(DtoGalleristIU dtoGalleristIU) {
	  Optional<Address> optional = addressRepository.findById(dtoGalleristIU.getAddress_id());
	  
	  if (optional.isEmpty()) {
		  throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST,dtoGalleristIU.getAddress_id().toString()));
		
	}
	  
	  
		
		Gallerist gallerist = new Gallerist();
		BeanUtils.copyProperties(dtoGalleristIU, gallerist);
		
		gallerist.setAddress_id(optional.get());
		gallerist.setCreatTime(new Date());
		
		
		
		return gallerist;
	}

	@Override
	public DtoGallerist saveGallerist(DtoGalleristIU dtoGalleristIU) {
	
		DtoGallerist dtoGallerist = new DtoGallerist();
		DtoAddress dtoAddress = new DtoAddress();
		
	   Gallerist savedGallerist =galleristRepository.save(createGallerist(dtoGalleristIU));
	   
	   
	   BeanUtils.copyProperties(savedGallerist, dtoGallerist);
	   BeanUtils.copyProperties(savedGallerist.getAddress_id(), dtoAddress);
	   
	   
	   dtoGallerist.setDtoAddress(dtoAddress);
	   
	
	   
		return dtoGallerist;
	}
	
	
	
	
	

	

}
