package com.nareshit.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.nareshit.demo.Dto.FileDto;
import com.nareshit.demo.Service.FileService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;


@RestController
@RequestMapping("/api/fileuplaod")
@Tag(name = "File Upload APIs", description = "APIs for uploading single and multiple files")
@Slf4j
public class FileController {

	@Autowired
	private FileService fileservice;
	
	@PostMapping("/single")
	 @Operation(summary = "Upload a single file", description = "Accepts a single file and returns saved file info")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "File uploaded successfully"),
        @ApiResponse(responseCode = "500", description = "File upload failed")
    })
	public ResponseEntity<FileDto> uploadFile(@RequestParam("file") MultipartFile file)
	{
		try {
			log.info("Received request to upload single file: {}", file.getOriginalFilename());
		FileDto fileDto=fileservice.uploadFile(file);
		log.info("File uploaded successfully: {}", fileDto);
		return ResponseEntity.ok(fileDto);
		}
		catch(Exception e){
			log.error("Failed to upload file: {}", file.getOriginalFilename(), e);
			throw new RuntimeException("Failed to upload file: " + file.getOriginalFilename(), e);		}
	}
	
	@PostMapping("/multi")
	@Operation(summary = "Upload multiple files", description = "Accepts multiple files and returns list of saved file info")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Files uploaded successfully"),
        @ApiResponse(responseCode = "500", description = "File upload failed")
    })
	public ResponseEntity<?> uploadMultipleFiles(@RequestParam("files") MultipartFile[] files) {
        log.info("Received request to upload {} files", files.length);
        try {
            // Optional: Collect responses for each file
            for (MultipartFile file : files) {
                log.debug("Uploading file: {}", file.getOriginalFilename());
                fileservice.uploadFile(file);
            }
            log.info("All files uploaded successfully");
            return ResponseEntity.ok("All files uploaded successfully");
        } catch (Exception e) {
            log.error("Failed to upload one or more files", e);
            throw new RuntimeException("Failed to upload one or more files", e);
        }
    }
}
