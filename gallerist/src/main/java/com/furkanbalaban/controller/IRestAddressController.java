package com.furkanbalaban.controller;

import com.furkanbalaban.dto.DtoAddress;
import com.furkanbalaban.dto.DtoAddressIU;

public interface IRestAddressController {
	
	public RootEntity <DtoAddress> saveAddress(DtoAddressIU dtoAddressIU) ;

}
