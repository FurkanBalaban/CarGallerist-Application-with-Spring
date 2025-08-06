package com.furkanbalaban.model;

import java.math.BigDecimal;

import com.furkanbalaban.enums.CarStatus;
import com.furkanbalaban.enums.CurrentType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "car")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Car extends BaseEntitiy{
	
	@Column(name = "plaka")
	private String plaka;
	
	@Column(name = "brand")
	private String brand;
	
	@Column(name = "model")
	private String model;
	
	@Column(name = "production_year")
	private int productionYear;
	
	@Column(name = "price")
	private BigDecimal price;
	
	@Column(name = "damage_price")
	private BigDecimal damagePrice;
	
	@Column(name = "current_type")
	@Enumerated(EnumType.STRING)
	private CurrentType currentType;
	
	@Column(name = "carStatus")
	@Enumerated(EnumType.STRING)
	private CarStatus carStatus;
	
	
	
	
	

}
