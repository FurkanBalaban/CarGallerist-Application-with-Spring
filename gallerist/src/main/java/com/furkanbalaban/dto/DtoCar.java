package com.furkanbalaban.dto;

import java.math.BigDecimal;

import com.furkanbalaban.enums.CarStatus;
import com.furkanbalaban.enums.CurrentType;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class DtoCar extends DtoBase {

	
    private String plaka;
	
	private String brand;
	
	private String model;
	
	private int productionYear;
	
	private BigDecimal price;
	
	private BigDecimal damagePrice;
	
	private CurrentType currentType;
	
	private CarStatus carStatus;
	
	
}
