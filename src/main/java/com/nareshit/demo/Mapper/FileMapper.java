package com.nareshit.demo.Mapper;

import com.nareshit.demo.Dto.FileDto;
import com.nareshit.demo.Entity.FileEntity;

public class FileMapper {

    public static FileDto MapToDto(FileEntity filee) {
        if (filee == null) {
            return null;
        }

        return FileDto.builder()
        	.id(filee.getId())
            .fileName(filee.getFileName())
            .fileType(filee.getFileType())
            .data(filee.getData())
            .createdDate(filee.getCreatedDate())
            .updatedDate(filee.getUpdatedDate())
            .build();
    }

    public static FileEntity MapToEntity(FileDto fileDto) {
        if (fileDto == null) {
            return null;
        }

        FileEntity filee = new FileEntity();
        filee.setId(null);
        filee.setFileName(fileDto.getFileName());
        filee.setFileType(fileDto.getFileType());
        filee.setData(fileDto.getData());

        return filee;
}
}
