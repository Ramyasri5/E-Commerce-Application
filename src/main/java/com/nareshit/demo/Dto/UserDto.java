package com.nareshit.demo.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

	
	private Long id;
	
	@NotBlank(message = "First name is required")
	private String firstname;
	
	@NotBlank(message = "Password is required")
	private String lastname;
	
	 @Email(message = "Email should be valid")
	 @NotBlank(message = "Email is required")
	public String email;
	 
	 @NotBlank(message = "Password is required")
	private String password;
	 
	 @NotNull(message = "Mobile number is required")
	private Long mobile;	
	

}
