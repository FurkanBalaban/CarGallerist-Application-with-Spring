package com.furkanbalaban.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.furkanbalaban.dto.CurrencyRatesResponse;
import com.furkanbalaban.dto.DtoCar;
import com.furkanbalaban.dto.DtoCustomer;
import com.furkanbalaban.dto.DtoGallerist;
import com.furkanbalaban.dto.DtoSaledCar;
import com.furkanbalaban.dto.DtoSaledCarIU;
import com.furkanbalaban.enums.CarStatus;
import com.furkanbalaban.enums.CurrentType;
import com.furkanbalaban.exception.BaseException;
import com.furkanbalaban.exception.ErrorMessage;
import com.furkanbalaban.exception.MessageType;
import com.furkanbalaban.model.Car;
import com.furkanbalaban.model.Customer;
import com.furkanbalaban.model.SaledCar;
import com.furkanbalaban.repository.CarRepository;
import com.furkanbalaban.repository.CustomerRepository;
import com.furkanbalaban.repository.GalleristCarRepository;
import com.furkanbalaban.repository.GalleristRepository;
import com.furkanbalaban.repository.SaledCarRepository;
import com.furkanbalaban.service.ICurrencyRatesService;
import com.furkanbalaban.service.ISaledCarService;
import com.furkanbalaban.utils.DateUtils;

@Service
public class SaledCarServiceImpl implements ISaledCarService{

	@Autowired
	private SaledCarRepository saledCarRepository;
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private CarRepository carRepository;
	
	@Autowired
	private GalleristRepository galleristRepository;
	
	@Autowired
	private ICurrencyRatesService currencyRatesService;
	
	
	public  BigDecimal convertCustomerAmountToUsd(Customer customer) {
		
		CurrencyRatesResponse currencyRatesResponse = currencyRatesService.getCurrencyRates(DateUtils.getCurrentDate(new Date()), DateUtils.getCurrentDate(new Date()));
	    BigDecimal usd   = new BigDecimal(currencyRatesResponse.getItems().get(0).getUsd());
	     
	     
	   BigDecimal converted = customer.getAccount().getAmount().divide(usd, 2, RoundingMode.HALF_UP); 
	     
	     
		return converted;
		
	}
	
	public boolean checkCarStatus(Long carId) {
		
		Optional<Car> optcar = carRepository.findById(carId);
		
		if (optcar.isPresent() && optcar.get().getCarStatus().name().equals(CarStatus.SALED.name())) {
			
return false;
		}
		return true;
		

	}
	
	
	
	public BigDecimal remaningCustomerAmount(Customer customer, Car car) {
	    BigDecimal customerAmountTL = customer.getAccount().getAmount();

	    CurrencyRatesResponse currencyRatesResponse = currencyRatesService.getCurrencyRates(
	        DateUtils.getCurrentDate(new Date()), DateUtils.getCurrentDate(new Date())
	    );
	    BigDecimal usd = new BigDecimal(currencyRatesResponse.getItems().get(0).getUsd());

	    // Eğer araba TL fiyatlıysa doğrudan düş
	    if (car.getCurrentType().equals(CurrentType.TL)) {
	        return customerAmountTL.subtract(car.getPrice());
	    }
	    // Eğer araba USD fiyatlıysa önce TL'ye çevirip düş
	    else if (car.getCurrentType().equals(CurrentType.USD)) {
	        BigDecimal carPriceInTL = car.getPrice().multiply(usd); // USD → TL
	        return customerAmountTL.subtract(carPriceInTL);
	    }
	    else {
	        throw new BaseException(new ErrorMessage(MessageType.GENERAL_EXCEPTION, "Bilinmeyen para birimi: " + car.getCurrentType()));
	    }
	}
	public boolean checkAmount(DtoSaledCarIU dtoSaledCarIU) {
	    Optional<Customer> optCustomer = customerRepository.findById(dtoSaledCarIU.getCustomerId());
	    if (optCustomer.isEmpty()) {
	        throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoSaledCarIU.getCustomerId().toString()));
	    }

	    Optional<Car> optCar = carRepository.findById(dtoSaledCarIU.getCarId());
	    if (optCar.isEmpty()) {
	        throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoSaledCarIU.getCarId().toString()));
	    }

	    Customer customer = optCustomer.get();
	    Car car = optCar.get();

	    BigDecimal customerAmountTL = customer.getAccount().getAmount(); // TL

	    CurrencyRatesResponse currencyRatesResponse = currencyRatesService.getCurrencyRates(
	        DateUtils.getCurrentDate(new Date()), DateUtils.getCurrentDate(new Date())
	    );
	    BigDecimal usd = new BigDecimal(currencyRatesResponse.getItems().get(0).getUsd());

	    // Müşteri bakiyesini hem TL hem USD olarak al
	    BigDecimal customerAmountUSD = customerAmountTL.divide(usd, 2, RoundingMode.HALF_UP);

	    System.out.println("Müşteri TL bakiyesi: " + customerAmountTL);
	    System.out.println("Müşteri USD bakiyesi: " + customerAmountUSD);
	    System.out.println("Araba fiyatı: " + car.getPrice() + " " + car.getCurrentType());

	    // Arabanın fiyatı TL ise doğrudan TL ile karşılaştır
	    if (car.getCurrentType().equals(CurrentType.TL)) {
	        return customerAmountTL.compareTo(car.getPrice()) >= 0;
	    }
	    // Araba USD ise, müşteri USD bakiyesi ile karşılaştır
	    else if (car.getCurrentType().equals(CurrentType.USD)) {
	        return customerAmountUSD.compareTo(car.getPrice()) >= 0;
	    }
	    else {
	        throw new BaseException(new ErrorMessage(MessageType.GENERAL_EXCEPTION, "Bilinmeyen para birimi: " + car.getCurrentType()));
	    }
	}
	
	private SaledCar createSaledCar(DtoSaledCarIU dtoSaledCarIU) {
		SaledCar saledCar = new SaledCar();
		
		saledCar.setCreatTime(new Date());
		
		saledCar.setCustomer(customerRepository.findById(dtoSaledCarIU.getCustomerId()).orElse(null));
		saledCar.setGallerist(galleristRepository.findById(dtoSaledCarIU.getGalleristId()).orElse(null));
		saledCar.setCar(carRepository.findById(dtoSaledCarIU.getCarId()).orElse(null));
		
		
		
		return saledCar;
		
		
	}
	
	@Override
	public DtoSaledCar buyCar(DtoSaledCarIU dtoSaledCarIU) {
		
		
		if (!checkCarStatus(dtoSaledCarIU.getCarId())) {
			throw new BaseException(new ErrorMessage(MessageType.CAR_IS_ALREADY_SALED,dtoSaledCarIU.getCarId().toString())); 
			
		}

		if (!checkAmount(dtoSaledCarIU)) {
			throw new BaseException(new ErrorMessage(MessageType.CUSTOMER_AMOUNT_IS_NOT_ENOUGH, ""));
	
		}
		
		
		
  SaledCar saledCar =saledCarRepository.save(createSaledCar(dtoSaledCarIU));
  
      Car car = saledCar.getCar();
      car.setCarStatus(CarStatus.SALED);
      
      carRepository.save(car);
		
      
     Customer customer =  saledCar.getCustomer();
     
     customer.getAccount().setAmount(remaningCustomerAmount(customer, car));
      customerRepository.save(customer);
      
		return toDto(saledCar);
	}
	
	public DtoSaledCar toDto(SaledCar saledCar) {
		
		DtoSaledCar dtoSaledCar = new DtoSaledCar();
		DtoCustomer dtoCustomer = new DtoCustomer();
		DtoGallerist dtoGallerist = new DtoGallerist();
		DtoCar dtoCar = new DtoCar();
		
		
		BeanUtils.copyProperties(saledCar, dtoSaledCar);
	
		BeanUtils.copyProperties(saledCar.getCustomer(), dtoCustomer);
		BeanUtils.copyProperties(saledCar.getGallerist(), dtoGallerist);
		BeanUtils.copyProperties(saledCar.getCar(), dtoCar);
		
		dtoSaledCar.setCustomer(dtoCustomer);
		dtoSaledCar.setGallerist(dtoGallerist);
		dtoSaledCar.setCar(dtoCar);
	
		return dtoSaledCar;
		
		
		
		
	}
	
	

}
