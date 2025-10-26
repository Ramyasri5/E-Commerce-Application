package com.nareshit.demo.Controller;

import java.net.HttpURLConnection;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nareshit.demo.Dto.BookDto;
import com.nareshit.demo.Exception.InvalidBookDataException;
import com.nareshit.demo.Service.BookService;
import com.nareshit.demo.Utility.Constants;
import com.nareshit.demo.Utility.ResponseMessage;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.extern.slf4j.Slf4j;


@RestController
@Slf4j
public class BookController {

	@Autowired
	private BookService bookService;
	
	@PostMapping("/createbook")
	//add generic<?> so that you can return wht ever you want object/ string//
	
	@Operation(summary = "Create a new Book", description = "Register new user in the system")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Book created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid Book data")
    })
	//Ressponsemessage prints in a structured way->You can also take BookDto no problem//
	public ResponseEntity<ResponseMessage> createBook(@RequestBody BookDto dto)
	{
		log.info("Requested to create a new book:{}",dto);
		if(dto.getName()==null || dto.getName().isEmpty())
		{
			log.warn("Book creation failed.Name is Empty :{}",dto.getName());
			throw new InvalidBookDataException("Book Data cannot be Empty");
		}
		if(dto.getPrice()==null ||dto.getPrice()>0)
		{
			log.warn("Book creation failed.Price is less than Zero :{}",dto.getPrice());
			throw new InvalidBookDataException("Book Price cannot be Zero or less than Zero");
		}
			BookDto createdBook=bookService.createBook(dto);
			log.info("Book Created succesfully",createdBook);
			return  ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED,Constants.SUCCESS,"Book created Successfully",createdBook));
	}
	
	@GetMapping("/book/{id}")
	@Operation(summary = "Get book by ID", description = "Retrieves a book by their unique ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "book deatils found"),
        @ApiResponse(responseCode = "404", description = "book details not found")
    })
	@Cacheable(cacheNames = "bookbyId", key = "#root.args[0]")
	//cacheable defines how many times we hit that api and prints that many times in console->to vaoid use @enableCache in main method()//
	public ResponseEntity<ResponseMessage> getBookById(@PathVariable Long id)
	{
		log.info("Received request to fetch book with ID: {}", id);
		BookDto dto=bookService.getBookById(id);
		log.info("Fetched book: {}", dto);
		return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK,Constants.SUCCESS,"Book With given Id fetched Successfully",dto));
	}
	
	
	
	@GetMapping("/allbooks")
	@Cacheable(value="getAllBooks")
	@Operation(summary = "Get all books", description = "Retrieves all books")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "book  fetched succesfully"),
        @ApiResponse(responseCode = "404", description = "book doesn't fetched succesfully")
    })
	public ResponseEntity <ResponseMessage> getAllBooks()
	{
		log.info("Received request to fetch all books");
		List<BookDto> dto=bookService.getAllBooks();
		log.info("Total books fetched: {}", dto.size());
		return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK,Constants.SUCCESS,"All Books are fetched successfully",dto));
	}
	
	
	@DeleteMapping("/deletebook/{id}")
	@Operation(summary = "delete a  book", description = "delete the book with unique id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "book deletion succesfull"),
        @ApiResponse(responseCode = "404", description = "book deletion unsucessfull")
    })
	public ResponseEntity<String> DeleteBook(@PathVariable Long id)
	{
		 log.info("Received request to delete book with ID: {}", id);
		bookService.deleteById(id);
		log.info("Book deleted with ID: {}", id);
		return ResponseEntity.ok("Book Deleted Successfully");
	}
	
	@PutMapping("/updatebook/{id}")
	@Operation(summary = "update a  book", description = "update the book with unique id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "book updated succesfully"),
        @ApiResponse(responseCode = "404", description = "book updation unsucessfull")
    })
	public ResponseEntity<ResponseMessage> updateById(@PathVariable Long id,@RequestBody BookDto dto)
	{
		log.info("Received request to update book with ID: {} and data: {}", id, dto);
		BookDto updatedto=bookService.updateById(id, dto);
		log.info("Book updated successfully: {}", updatedto);
		return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK,Constants.SUCCESS,"Given Book Id updated successfully",updatedto));
	}
	
	@GetMapping("/bookswithPagination")
	public ResponseEntity <?> getAllBooksWithPagination(int page,int size,String sortField,String sortOrder)
	{
		Sort sort=sortOrder.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortField).ascending() : Sort.by(sortField).descending();
		
		//craete pageable object
		Pageable pageable=PageRequest.of(page,size,sort);
		Page<BookDto> dto=bookService.getAllBooks(pageable);
		return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK,Constants.SUCCESS,"All Books With Pagination  are fetched successfully",dto));
	}
}
