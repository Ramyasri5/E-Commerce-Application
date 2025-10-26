package com.nareshit.demo.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="Allfiles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FileEntity {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="fileName")
	private String fileName;
	
	@Column(name="fileType")
	private String fileType;
	
	@Column(name="data")
	private byte[] data;
	
	@Column(name="createdDate")
	private LocalDateTime createdDate;
	
	@Column(name="updatedDate")
	private LocalDateTime updatedDate;
	

}
