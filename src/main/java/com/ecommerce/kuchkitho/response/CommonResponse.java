package com.ecommerce.kuchkitho.response;

public class CommonResponse {

	private String message;

	private int  scode;
	
	public CommonResponse(String message, int scode) {
		super();
		this.message = message;
		this.scode = scode;
	}
	

	public int getScode() {
		return scode;
	}

	public void setScode(int scode) {
		this.scode = scode;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
}