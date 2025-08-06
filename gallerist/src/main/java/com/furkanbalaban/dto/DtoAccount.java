package com.furkanbalaban.dto;

import java.math.BigDecimal;

import com.furkanbalaban.enums.CurrentType;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DtoAccount extends DtoBase{
	
	
	private String accountNo;
	
	private String iban;
	
	private BigDecimal amount;
	
	private CurrentType currentType;
	

}
