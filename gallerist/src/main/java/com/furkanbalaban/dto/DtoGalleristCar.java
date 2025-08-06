package com.furkanbalaban.dto;

import com.furkanbalaban.model.Car;
import com.furkanbalaban.model.Gallerist;

import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DtoGalleristCar extends DtoBase {
	
	
	private DtoGallerist gallerist;
	
	private DtoCar car;
	

}
