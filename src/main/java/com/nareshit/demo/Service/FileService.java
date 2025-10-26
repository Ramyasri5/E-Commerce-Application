package com.nareshit.demo.Service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.nareshit.demo.Dto.FileDto;

public interface FileService {

	FileDto uploadFile(MultipartFile file)throws Exception;
	
	List<FileDto> uploadMultipleFiles(List<MultipartFile> files) throws Exception;
}
