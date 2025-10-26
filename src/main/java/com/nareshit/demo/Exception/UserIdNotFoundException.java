package com.nareshit.demo.Exception;

public class UserIdNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public UserIdNotFoundException(String msg) {
		super(msg);
	}

}
