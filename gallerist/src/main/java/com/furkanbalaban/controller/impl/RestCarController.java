package com.furkanbalaban.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.furkanbalaban.controller.IRestCarController;
import com.furkanbalaban.controller.RestBaseController;
import com.furkanbalaban.controller.RootEntity;
import com.furkanbalaban.dto.DtoCar;
import com.furkanbalaban.dto.DtoCarIU;
import com.furkanbalaban.service.ICarService;

import jakarta.validation.Valid;

@RequestMapping("/rest/api/car")
@RestController
public class RestCarController extends RestBaseController implements IRestCarController {
	
	@Autowired
	private ICarService carService;

	@PostMapping("/save")
	@Override
	public RootEntity<DtoCar> saveCar(@Valid @RequestBody DtoCarIU dtoCarIU) {
		return ok(carService.saveCar(dtoCarIU));
	}
	
	

	
	
	
	
	
	
}
