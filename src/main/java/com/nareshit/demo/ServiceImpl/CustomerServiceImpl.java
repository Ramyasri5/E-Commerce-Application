package com.nareshit.demo.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.nareshit.demo.Dto.CustomerDto;
import com.nareshit.demo.Entity.CustomerEntity;
import com.nareshit.demo.Exception.CustomerIdNotFoundException;
import com.nareshit.demo.Mapper.CustomerMapper;
import com.nareshit.demo.Repo.CustomerRepo;
import com.nareshit.demo.Service.CustomerService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepo customerRepo;

    @Override
    public CustomerDto createCustomer(CustomerDto customerDto) {
        // Convert DTO to Entity (user input → DB object)
        CustomerEntity customer = CustomerMapper.mapToCustomerEntity(customerDto);
        log.info("Creating a new customer with email: {}", customerDto.getEmail());


        // Save entity to DB
        CustomerEntity saved = customerRepo.save(customer);
        log.info("Customer created successfully with ID: {}", saved.getId());

        // Convert saved entity back to DTO
        return CustomerMapper.mapToCustomerDto(saved);
    }

    @Override
    public CustomerDto getCustomerById(Long id) {
        try {
        	log.info("Fetching customer with ID: {}", id);
            CustomerEntity customer = customerRepo.findById(id)
                    .orElseThrow(() ->
                    new CustomerIdNotFoundException("No customer exists with the given id"));
            return CustomerMapper.mapToCustomerDto(customer);
        } catch (DataAccessException dae) {
            throw new RuntimeException("Database error while fetching customer", dae);
        }
    }

    @Override
    public CustomerDto updateCustomer(Long id, CustomerDto customerDto) {
        CustomerEntity customer = customerRepo.findById(id)
                .orElseThrow(() -> new CustomerIdNotFoundException("No customer exists with the given id"));

        // Update fields
        customer.setName(customerDto.getName());
        customer.setEmail(customerDto.getEmail());
        customer.setPhone(customerDto.getPhone());

        // Save updated customer
        CustomerEntity updated = customerRepo.save(customer);
        return CustomerMapper.mapToCustomerDto(updated);
    
    }

    @Override
    public Page<CustomerDto> getAllCustomersWithPaginaton(Pageable pageable) {
        Page<CustomerEntity> customersPage = customerRepo.findAll(pageable);
        return customersPage.map(CustomerMapper::mapToCustomerDto);
    }

}
