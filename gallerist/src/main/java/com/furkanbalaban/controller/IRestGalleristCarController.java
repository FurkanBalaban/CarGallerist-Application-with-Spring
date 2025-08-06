package com.furkanbalaban.controller;

import com.furkanbalaban.dto.DtoGalleristCar;
import com.furkanbalaban.dto.DtoGalleristCarIU;

public interface IRestGalleristCarController {
	
	public RootEntity<DtoGalleristCar> saveGalleristCar(DtoGalleristCarIU dtoGalleristCarIU);

}
