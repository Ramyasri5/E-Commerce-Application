package com.nareshit.demo.Exception;

public class InvalidBookDataException extends RuntimeException {


	private static final long serialVersionUID = 1L;

	public InvalidBookDataException(String msg) {
		super(msg);
	}

}
