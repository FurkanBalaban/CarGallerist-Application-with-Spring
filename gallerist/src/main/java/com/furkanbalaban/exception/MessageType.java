package com.furkanbalaban.exception;

import lombok.Getter;

@Getter
public enum MessageType {
	
	NO_RECORD_EXIST("1004" , "kayıt bulunamadı"),
	IS_TOKEN_EXPIRED("1005" , "token geçersiz"),
	USERNAME_NOT_FOUND("1006", "kullanıcı bulunamadı"),
	USERNAME_OR_PASSWORD_INVALID("1007","kullanıcı adı veya şifre hatalı"),
	REFRESH_TOKEN_NOT_FOUND("1008","refresh token bulunamadı"),
	REFRESH_TOKEN_IS_EXPIRED("1009","refresh tokenin süresi bitmiştir."),
	CURRENCY_RATES_IS_OCCURED("1010","döviz kuru alınamadı"),
	CUSTOMER_AMOUNT_IS_NOT_ENOUGH("1011","araba satın almak için paranız yetersiz"),
	CAR_IS_ALREADY_SALED("1012","bu araba daha önceden zaten satılmış"),
	GENERAL_EXCEPTION("9999" , "genel bir hata oluştu");
	
	
	private String code;
	private String message;
	
	private MessageType(String code,String message) {
		this.code = code;
		this.message = message;
	}
	
}
