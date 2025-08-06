package com.furkanbalaban.service.impl;

import java.util.Date;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.furkanbalaban.dto.DtoAddress;
import com.furkanbalaban.dto.DtoCar;
import com.furkanbalaban.dto.DtoGallerist;
import com.furkanbalaban.dto.DtoGalleristCar;
import com.furkanbalaban.dto.DtoGalleristCarIU;
import com.furkanbalaban.dto.DtoGalleristIU;
import com.furkanbalaban.exception.BaseException;
import com.furkanbalaban.exception.ErrorMessage;
import com.furkanbalaban.exception.MessageType;
import com.furkanbalaban.model.Car;
import com.furkanbalaban.model.Gallerist;
import com.furkanbalaban.model.GalleristCar;
import com.furkanbalaban.repository.CarRepository;
import com.furkanbalaban.repository.GalleristCarRepository;
import com.furkanbalaban.repository.GalleristRepository;
import com.furkanbalaban.service.IGalleristCarService;

@Service
public class GalleristCarServiceImpl implements IGalleristCarService{
	
	@Autowired
	private GalleristRepository galleristRepository;
	
	@Autowired
	private  GalleristCarRepository galleristCarRepository;
	
	@Autowired
	private CarRepository carRepository;
	
private GalleristCar createGalleristCar(DtoGalleristCarIU dtoGalleristCarIU) {
		
		GalleristCar galleristCar = new GalleristCar();
		
		
		Optional<Gallerist> optGallerist = galleristRepository.findById(dtoGalleristCarIU.getGalleristId());
		
		if (optGallerist.isEmpty()) {

			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST,dtoGalleristCarIU.getGalleristId().toString()));
			
		}
	
		Optional<Car>  optCar = carRepository.findById(dtoGalleristCarIU.getCarId());
		
		if (optCar.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST,dtoGalleristCarIU.getCarId().toString()));
			
			
		}
		
		
		
		galleristCar.setCar(optCar.get());
		galleristCar.setGallerist(optGallerist.get());
		galleristCar.setCreatTime(new Date());
		
		
		
		
	
	
	
	return galleristCar ;
		
	}



	

	@Override
	public DtoGalleristCar saveGallerist(DtoGalleristCarIU dtoGalleristCarIU) {
		
		
		DtoGalleristCar dtoGalleristCar = new DtoGalleristCar();
		DtoGallerist dtoGallerist = new DtoGallerist();
		DtoCar dtoCar = new DtoCar();
		DtoAddress dtoAddress = new DtoAddress();
		
		
		GalleristCar savedGalleristCar = galleristCarRepository.save(createGalleristCar(dtoGalleristCarIU));
		
		
		
		
		
		BeanUtils.copyProperties(savedGalleristCar, dtoGalleristCar);
		BeanUtils.copyProperties(savedGalleristCar.getGallerist(), dtoGallerist);
		BeanUtils.copyProperties(savedGalleristCar.getCar(), dtoCar);
		BeanUtils.copyProperties(savedGalleristCar.getGallerist().getAddress_id(), dtoAddress);		
		
		dtoGallerist.setDtoAddress(dtoAddress);
		dtoGalleristCar.setCar(dtoCar);
		dtoGalleristCar.setGallerist(dtoGallerist);
		
		
		
		
		
		
		return dtoGalleristCar;
	}
	
	

}
