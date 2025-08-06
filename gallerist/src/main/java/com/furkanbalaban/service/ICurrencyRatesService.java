package com.furkanbalaban.service;

import com.furkanbalaban.dto.CurrencyRatesResponse;

public interface ICurrencyRatesService {

	public CurrencyRatesResponse getCurrencyRates(String startDate,String endDate) ;
}
