package com.nareshit.demo.Repo;

import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;

import com.nareshit.demo.Entity.UserEntity;

public interface UserRepo extends JpaRepository<UserEntity,Long>{

	Optional<UserEntity> findByEmail(String email);

}
