package com.furkanbalaban.dto;

import java.util.Date;

import com.furkanbalaban.model.Account;
import com.furkanbalaban.model.Address;

import jakarta.persistence.Column;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DtoCustomer extends DtoBase {

	
	
	private String firstName;
	
	private String lastName;
	
	private String tckn;
	
	private Date birthOfDate;
	
	private DtoAddress address;
	
	private DtoAccount account;
}
