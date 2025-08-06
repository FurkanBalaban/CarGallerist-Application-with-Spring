package com.furkanbalaban.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.furkanbalaban.controller.IRestGalleristCarController;
import com.furkanbalaban.controller.RestBaseController;
import com.furkanbalaban.controller.RootEntity;
import com.furkanbalaban.dto.DtoGalleristCar;
import com.furkanbalaban.dto.DtoGalleristCarIU;
import com.furkanbalaban.service.IGalleristCarService;

import jakarta.validation.Valid;

@RequestMapping("/rest/api/galleristcar")
@RestController
public class RestGalleristCarController extends RestBaseController implements IRestGalleristCarController {
	
	@Autowired
	private IGalleristCarService galleristCarService;
	

	@PostMapping("/save")
	@Override
	public RootEntity<DtoGalleristCar> saveGalleristCar(@Valid @RequestBody DtoGalleristCarIU dtoGalleristCarIU) {


		return ok(galleristCarService.saveGallerist(dtoGalleristCarIU));
	}

}
