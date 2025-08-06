package com.furkanbalaban.controller;

import com.furkanbalaban.dto.DtoGallerist;
import com.furkanbalaban.dto.DtoGalleristIU;

public interface IRestGalleristController {
	
	public RootEntity<DtoGallerist> savedGallerist(DtoGalleristIU dtoGalleristIU);

}
