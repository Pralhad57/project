package com.spring.ExceptionHandler;

@SuppressWarnings("serial")
public class PresentationNotPresent extends RuntimeException {

	private String msg;

	public PresentationNotPresent(String msg) {
		super();
		this.setMsg(msg);
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

}
