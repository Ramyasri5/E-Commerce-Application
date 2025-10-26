package com.nareshit.demo.Mapper;

import com.nareshit.demo.Dto.BookDto;
import com.nareshit.demo.Entity.BookEntity;

public class BookMapper {

	public static BookDto mapToDto(BookEntity book)
	{
		BookDto dto=new BookDto();
		dto.setId(book.getId());
		dto.setName(book.getName());
		dto.setAuthor(book.getAuthor());
		dto.setPrice(book.getPrice());
		return dto;
	}

	public static BookEntity mapToEntity(BookDto dto)
	{
		BookEntity book=new BookEntity();
		book.setId(dto.getId());
		book.setName(dto.getName());
		book.setAuthor(dto.getAuthor());
		book.setPrice(dto.getPrice());
		return book;
	}

}
