package com.nareshit.demo.ServiceImpl;

import java.util.List;


import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.nareshit.demo.Dto.BookDto;
import com.nareshit.demo.Entity.BookEntity;
import com.nareshit.demo.Exception.BookIdNotFoundException;
import com.nareshit.demo.Mapper.BookMapper;
import com.nareshit.demo.Repo.BookRepo;
import com.nareshit.demo.Service.BookService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class BookServiceImpl implements BookService {

	
	@Autowired
	private BookRepo bookRepo;
	
	@Override
	public BookDto createBook(BookDto dto) {
		log.info("Creating book: {}", dto);
		BookEntity book=BookMapper.mapToEntity(dto);
		log.info("Book created successfully: {}",book );
		BookEntity saved=bookRepo.save(book);
		return BookMapper.mapToDto(saved);	
	}

	@Override
	public BookDto getBookById(Long id) {
		log.info("Fetching book with ID: {}", id);
		BookEntity book= bookRepo.findById(id).orElseThrow(()->
		{
			log.warn("Book Not Found with given Id:{}",id);
			return new BookIdNotFoundException("No User Exist With the Given Id");
		});
		return BookMapper.mapToDto(book);
	}

	@Override
	public List<BookDto> getAllBooks() {
		log.info("Fetching all books");
		 List<BookDto> books= bookRepo.findAll().stream().map(BookMapper::mapToDto).collect(Collectors.toList());
		 log.info("Total books fetched: {}", books.size());
		 return books;
		
	}

	@Override
	public void deleteById(Long id) {
		log.info("Deleting book with ID: {}", id);
		if(!bookRepo.existsById(id))
		{
			log.warn("Book not found with Id:{}",id);
			throw new BookIdNotFoundException("No User Exist With the Given Id");
		}
		bookRepo.deleteById(id);
		log.info("Book deleted successfully with ID: {}", id);
	}

	@Override
	public BookDto updateById(Long id,BookDto dto) {
		log.info("Updating book with ID: {} using data: {}", id, dto);
		BookEntity existing=bookRepo.findById(id).orElseThrow(()->
		{
			log.warn("Book not found for update with ID: {}", id);
		 return new BookIdNotFoundException("Book Id doesn't exist");
		});
		//fetch from user enter dto update to exisiting entity//
		existing.setId(dto.getId());
		existing.setName(dto.getName());
		existing.setAuthor(dto.getAuthor());
		existing.setPrice(dto.getPrice());
		
		//after upfdating save to repo//
		BookEntity updated=bookRepo.save(existing);
		log.info("Book updated successfully: {}", updated);
		return BookMapper.mapToDto(updated);
	}

	@Override
	public Page<BookDto> getAllBooks(Pageable pageable) {
		Page<BookEntity> bookpage=bookRepo.findAll(pageable);
		return bookpage.map(BookMapper::mapToDto);
	}

	
}
