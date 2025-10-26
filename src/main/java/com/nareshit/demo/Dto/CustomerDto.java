package com.nareshit.demo.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDto {
	
	    private Long id;
	    
	    @NotBlank(message = "Name is required")
	    private String name;
	    
	    @Email(message = "Email should be valid")
		 @NotBlank(message = "Email is required")
	    private String email;
	    
	    @NotNull(message = "phone number is required")
	    private Long phone;
	    
}
