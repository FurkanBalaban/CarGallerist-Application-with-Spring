package com.furkanbalaban.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.furkanbalaban.controller.IRestSaledCarController;
import com.furkanbalaban.controller.RestBaseController;
import com.furkanbalaban.controller.RootEntity;
import com.furkanbalaban.dto.DtoSaledCar;
import com.furkanbalaban.dto.DtoSaledCarIU;
import com.furkanbalaban.service.ISaledCarService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("rest/api/saled-car")
public class RestSaledCarControllerImpl extends RestBaseController implements IRestSaledCarController {

	
	@Autowired
	private ISaledCarService saledCarService;
	
	@PostMapping("/save")
	@Override
	public RootEntity<DtoSaledCar> buycar(@Valid @RequestBody DtoSaledCarIU dtoSaledCarIU) {
		
	
		return ok(saledCarService.buyCar(dtoSaledCarIU));
	}

}
