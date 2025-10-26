package com.nareshit.demo.Utility;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseMessage {

	private Integer StatusCode;
	private String Status;
	private String StatusMsg;
	private Object data;
	
	

}
