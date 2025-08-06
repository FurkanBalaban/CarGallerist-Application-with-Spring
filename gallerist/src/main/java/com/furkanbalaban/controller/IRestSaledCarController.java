package com.furkanbalaban.controller;

import com.furkanbalaban.dto.DtoSaledCar;
import com.furkanbalaban.dto.DtoSaledCarIU;
import com.furkanbalaban.model.SaledCar;

public interface IRestSaledCarController {
	
	
	RootEntity<DtoSaledCar> buycar(DtoSaledCarIU dtoSaledCarIU); 

}
