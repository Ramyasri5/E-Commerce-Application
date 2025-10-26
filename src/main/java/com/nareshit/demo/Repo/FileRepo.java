package com.nareshit.demo.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nareshit.demo.Entity.FileEntity;

public interface FileRepo extends JpaRepository<FileEntity,Long> {



}
