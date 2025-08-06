package com.furkanbalaban.service.impl;

import java.util.Date;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.furkanbalaban.dto.DtoCar;
import com.furkanbalaban.dto.DtoCarIU;
import com.furkanbalaban.model.Car;
import com.furkanbalaban.repository.CarRepository;
import com.furkanbalaban.service.ICarService;

@Service
public class CarServiceImpl implements ICarService{
	
	@Autowired
private CarRepository carRepository;

	public Car createCar(DtoCarIU dtoCarIU) {
		Car car = new Car();
		car.setCreatTime(new Date());
		
	
		BeanUtils.copyProperties(dtoCarIU, car);
		
		
		return car;
	}
	
	
	
	@Override
	public DtoCar saveCar(DtoCarIU dtoCarIU) {
          DtoCar dtoCar = new DtoCar();
          
        Car savedCar =  carRepository.save(createCar(dtoCarIU));
          
          
          BeanUtils.copyProperties(savedCar, dtoCar);
          
		
		
		
		
		return dtoCar;
	}
	
	
	
	

}
