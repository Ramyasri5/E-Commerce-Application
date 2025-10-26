package com.nareshit.demo.Dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookDto {

	@NotBlank(message = "Id name is required")
	private Long id;
	
	
	@NotBlank(message = "Name is required")
	private String name;
	
	
	@NotBlank(message = "Author is required")
	private String author;

	
	@NotBlank(message = "Price must be Greater than Zero")
	private Double price;

}
