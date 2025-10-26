package com.nareshit.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.nareshit.demo.Dto.CustomerDto;
import com.nareshit.demo.Service.CustomerService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


@RestController
@RequestMapping("/api/customers")
@Tag(name = "Customer APIs", description = "Operations related to customer management")
@Slf4j
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // Create customer
    @PostMapping("/createcustomer")
    @Operation(summary = "Create a new customer", description = "Registers a new customer and returns the created customer object")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Customer created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    public ResponseEntity<CustomerDto> createCustomer(@RequestBody CustomerDto customerDto) {
    	log.info("passed request to create customer :{}",customerDto);
        CustomerDto createdCustomer = customerService.createCustomer(customerDto);
        log.info("customer created successfully with ID:{}",createdCustomer.getId());
        return ResponseEntity.ok(createdCustomer);
    }

    // Get customer by ID
    @GetMapping("/customer/{id}")
    @Operation(summary = "Get customer by ID", description = "Retrieves a customer by their unique ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Customer found"),
        @ApiResponse(responseCode = "404", description = "Customer not found")
    })
    public ResponseEntity<CustomerDto> getCustomerById(@PathVariable Long id) {
    	log.info("Fetching customer by ID:{}",id);
        CustomerDto customer = customerService.getCustomerById(id);
        log.info("customer retreieved succesfully {}",customer);
        return ResponseEntity.ok(customer);
    }

    // Update customer
    @PutMapping("/customerupdate/{id}")
    @Operation(summary = "Update customer", description = "Updates an existing customer's information based on ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Customer updated successfully"),
        @ApiResponse(responseCode = "404", description = "Customer not found"),
        @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    public ResponseEntity<CustomerDto> updateCustomer(@PathVariable Long id,
                                                      @RequestBody CustomerDto customerDto) {
    	log.info("request sent to update the customer with ID:{} and Details:{}",id,customerDto);
        CustomerDto updatedCustomer = customerService.updateCustomer(id, customerDto);
        log.info("customer updated succesfully:{}",updatedCustomer);
        return ResponseEntity.ok(updatedCustomer);
    }
    
    @GetMapping("/customerpagination")
    public ResponseEntity<Page<CustomerDto>> getAllCustomersWithPagination(int page,int size,String sortField,String sortOrder) {
    	log.info("Fetching customers with pagination -Page:{},Size:{},SortField:{},SortOrder:{}",page,size,sortField,sortOrder);
		Sort sort=sortOrder.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortField).ascending() : Sort.by(sortField).descending();
		
		//create Pageable class object
		Pageable pageable=PageRequest.of(page,size,sort);
		Page<CustomerDto> customersPage =customerService.getAllCustomersWithPaginaton(pageable);
		log.info("Recieved customers on page:{}",customersPage.getNumberOfElements(),page);
    	return ResponseEntity.ok(customersPage);
    			
		
    }
}

