package com.nareshit.demo.ServiceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.nareshit.demo.Dto.FileDto;
import com.nareshit.demo.Entity.FileEntity;
import com.nareshit.demo.Mapper.FileMapper;
import com.nareshit.demo.Repo.FileRepo;
import com.nareshit.demo.Service.FileService;

@Service
public class FileServiceImpl implements FileService {

	@Autowired
	private FileRepo fileRepo;
	
	@Override
	public FileDto uploadFile(MultipartFile file) throws Exception {
		//convert dto to enity
		//set values to entity->But here value are stored in MultiPartFile file so
		//fetch from file and then create enity by setting values and save enity//
		FileEntity filee=new FileEntity();
		filee.setFileName(file.getOriginalFilename()); //->built in methods
		filee.setFileType(file.getContentType());
		filee.setData(file.getBytes());
		FileEntity saved=fileRepo.save(filee);
		return FileMapper.MapToDto(saved);
	}

	@Override
	public List<FileDto> uploadMultipleFiles(List<MultipartFile> files) throws Exception {
	    return files.stream()
	            .map(file -> {
	                try {
	                    return uploadFile(file);  // your existing method
	                } catch (Exception e) {
	                    throw new RuntimeException("Failed to upload file: " + file.getOriginalFilename(), e);
	                }
	            })
	            .collect(Collectors.toList());
	}


	

}
