package com.nareshit.demo.Exception;

import java.net.HttpURLConnection;
import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.nareshit.demo.Utility.Constants;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(UserIdNotFoundException.class)
	public ResponseEntity<ErrorMessage> handleIdException(UserIdNotFoundException ex)
	{
		ErrorMessage err=new ErrorMessage(
			HttpURLConnection.HTTP_BAD_REQUEST,
			Constants.FAILED,
			"User Id doesn't exist",
			null,
			LocalDateTime.now()
				);
	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);

}
	
	@ExceptionHandler(CustomerIdNotFoundException.class)
	public ResponseEntity<ErrorMessage> handleIdException(CustomerIdNotFoundException ex)
	{
		ErrorMessage err=new ErrorMessage(
			HttpURLConnection.HTTP_BAD_REQUEST,
			Constants.FAILED,
			"Customer Id doesn't exist",
			null,
			LocalDateTime.now()
				);
	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);

}
	@ExceptionHandler(BookIdNotFoundException.class)
	 public ResponseEntity<ErrorMessage> handleException(BookIdNotFoundException exe)
	 {
		 ErrorMessage err=new ErrorMessage(
				 HttpURLConnection.HTTP_BAD_REQUEST,
				 Constants.FAILED,
				 "Book Id doesn't exists",
				 null,
				 LocalDateTime.now()
				 );
		 return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);

	 }
	
	
	@ExceptionHandler(InvalidBookDataException.class)
	 public ResponseEntity<ErrorMessage> handleException(InvalidBookDataException exe)
	 {
		 ErrorMessage err=new ErrorMessage(
				 HttpURLConnection.HTTP_BAD_REQUEST,
				 Constants.FAILED,
				 "Book data is Invalid Please provide Accurate Data",
				 null,
				 LocalDateTime.now()
				 );
		 return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);

	 }
}
