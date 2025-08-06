package com.furkanbalaban.controller;

import com.furkanbalaban.dto.DtoCar;
import com.furkanbalaban.dto.DtoCarIU;

public interface IRestCarController {
	public RootEntity<DtoCar> saveCar(DtoCarIU dtoCarIU);
	
	
	
	

}
