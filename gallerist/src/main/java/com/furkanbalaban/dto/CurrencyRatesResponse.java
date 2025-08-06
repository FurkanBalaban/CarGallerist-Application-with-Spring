package com.furkanbalaban.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CurrencyRatesResponse {
	
	
	private Integer totalCount;
	
	private List<CurrencyRatesItems> items;
	
	
	
	
	
//responsumuz bu şekilde
	/*{
    "totalCount": 1,
    "items": [
        {
            "Tarih": "01-02-2024",
            "TP_DK_USD_A_YTL": "30.2952",
            "UNIXTIME": {
                "$numberLong": "1706734800"
            }
        }
    ]
}
	*/
	
	
}
