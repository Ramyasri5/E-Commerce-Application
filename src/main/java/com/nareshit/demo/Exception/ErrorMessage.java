package com.nareshit.demo.Exception;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorMessage {

	private int statuscode;
	private String status;
	private String msg; 
	private List<?> list;
	private LocalDateTime timestamp;

}
