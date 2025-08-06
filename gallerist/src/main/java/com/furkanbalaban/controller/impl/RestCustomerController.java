package com.furkanbalaban.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.furkanbalaban.controller.IRestCustomerController;
import com.furkanbalaban.controller.RestBaseController;
import com.furkanbalaban.controller.RootEntity;
import com.furkanbalaban.dto.DtoCustomer;
import com.furkanbalaban.dto.DtoCustomerIU;
import com.furkanbalaban.service.ICustomerService;

import jakarta.validation.Valid;

@RequestMapping("/rest/api/customer")
@RestController
public class RestCustomerController extends RestBaseController implements IRestCustomerController{
	
	@Autowired
	private ICustomerService customerService;

	@PostMapping("/save")
	@Override
	public RootEntity<DtoCustomer> saveCustomer(@Valid @RequestBody DtoCustomerIU dtoCustomerIU) {
		return ok(customerService.saveCustomer(dtoCustomerIU));
	}
	
	

}
