package com.nareshit.demo.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nareshit.demo.Entity.BookEntity;

public interface BookRepo extends JpaRepository<BookEntity,Long>{

	

}
