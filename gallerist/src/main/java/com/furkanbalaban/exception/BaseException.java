package com.furkanbalaban.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter

public class BaseException extends RuntimeException {
	
	public BaseException(ErrorMessage errorMessage) {
		
		
		super(errorMessage.prepareErrorMessage());
	}
	

}
