package com.nareshit.demo.Mapper;

import com.nareshit.demo.Dto.CustomerDto;
import com.nareshit.demo.Entity.CustomerEntity;

public class CustomerMapper {

    // Method to convert Entity to DTO
    public static CustomerDto mapToCustomerDto(CustomerEntity customer) {
        if (customer == null) {
            return null;
        }
        return new CustomerDto(
            customer.getId(),
            customer.getName(),
            customer.getEmail(),
            customer.getPhone()
        );
    }

    // Method to convert DTO to Entity
    public static CustomerEntity mapToCustomerEntity(CustomerDto customerDto) {
        if (customerDto == null) {
            return null;
        }
        CustomerEntity customer = new CustomerEntity();
        customer.setId(null); // Set ID to null for new entity creation
        customer.setName(customerDto.getName());
        customer.setEmail(customerDto.getEmail());
        customer.setPhone(customerDto.getPhone());
        return customer;
    }
}

