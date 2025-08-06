package com.furkanbalaban.dto;

import com.furkanbalaban.model.Car;
import com.furkanbalaban.model.Gallerist;

import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class DtoGalleristCarIU {
	
	private Long galleristId;
	
	private Long carId;

}
