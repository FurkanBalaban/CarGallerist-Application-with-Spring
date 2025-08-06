package com.furkanbalaban.dto;

import java.math.BigDecimal;

import com.furkanbalaban.enums.CarStatus;
import com.furkanbalaban.enums.CurrentType;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class DtoCarIU {

	
	
	@NotNull
	private String plaka;
	@NotNull
	private String brand;
	@NotNull
	private String model;
	@NotNull
	private int productionYear;
	@NotNull
	private BigDecimal price;
	@NotNull
	private BigDecimal damagePrice;
	@NotNull
	private CurrentType currentType;
	@NotNull
	private CarStatus carStatus;
	
	
}
