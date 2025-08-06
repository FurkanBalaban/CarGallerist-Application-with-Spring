package com.furkanbalaban.controller;

import com.furkanbalaban.dto.DtoCustomer;
import com.furkanbalaban.dto.DtoCustomerIU;

public interface IRestCustomerController {
	
	public RootEntity<DtoCustomer> saveCustomer(DtoCustomerIU dtoCustomerIU);

}
