package com.furkanbalaban.controller;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.furkanbalaban.exception.ErrorMessage;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(value = Include.NON_NULL)
public class RootEntity <T> {
	
	private Integer status;
	
	private T payload;
	
	private String errorMessage;
	
	

	public static <T> RootEntity<T> ok(T payload){
		
		
		RootEntity<T> rootEntitity = new RootEntity<>();
		rootEntitity.setStatus(200);
		rootEntitity.setPayload(payload);
		rootEntitity.setErrorMessage(null);
		
		return rootEntitity;		
		
		
	}
	
	public static <T> RootEntity<T> error(String errorMessage){
		
		RootEntity<T> rootEntitity = new RootEntity<>();
		
		rootEntitity.setStatus(500);
		rootEntitity.setPayload(null);
		rootEntitity.setErrorMessage(errorMessage);
		
		return rootEntitity;
		

	}
	
	
	
	
	
	
	
	
	

}
