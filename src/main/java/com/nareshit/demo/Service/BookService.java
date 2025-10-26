package com.nareshit.demo.Service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.nareshit.demo.Dto.BookDto;

public interface BookService {

	public BookDto createBook(BookDto dto);
	
	public BookDto getBookById(Long id);
	
	public List<BookDto> getAllBooks();
	
	public void deleteById(Long id);
	
	public BookDto updateById(Long id,BookDto dto);

	public Page<BookDto> getAllBooks(Pageable pageable);


}
