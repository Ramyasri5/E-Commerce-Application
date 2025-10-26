package com.nareshit.demo.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nareshit.demo.Entity.CustomerEntity;

public interface CustomerRepo extends JpaRepository<CustomerEntity, Long>{

}
