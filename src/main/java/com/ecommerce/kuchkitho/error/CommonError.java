package com.ecommerce.kuchkitho.error;

public class CommonError {

	private String message;
	private int  scode;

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
