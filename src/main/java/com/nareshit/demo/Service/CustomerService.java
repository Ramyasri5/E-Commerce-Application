package com.nareshit.demo.Service;

import com.nareshit.demo.Dto.CustomerDto;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomerService {

	CustomerDto createCustomer(CustomerDto customerDto);
    CustomerDto getCustomerById(Long id);
    CustomerDto updateCustomer(Long id, CustomerDto customerDto);
    Page<CustomerDto> getAllCustomersWithPaginaton(Pageable pageable);

}
