package com.nareshit.demo.Exception;

public class BookIdNotFoundException extends RuntimeException{

	private static final long serialVersionUID = 1L;

	public BookIdNotFoundException(String msg) {
		super(msg);
	}

}
