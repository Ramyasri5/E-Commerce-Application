package com.nareshit.demo.Dto;

import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "Data Transfer Object for uploaded file information")
public class FileDto {

    @Schema(description = "Unique identifier for the file", example = "1")
    private Long id;

    @Schema(description = "Original name of the uploaded file", example = "document.pdf")
    private String fileName;

    @Schema(description = "MIME type of the file", example = "application/pdf")
    private String fileType;

    @Schema(description = "Binary data of the file")
    private byte[] data;

    @Schema(description = "Date and time when the file was uploaded", example = "2025-10-16T10:15:30")
    private LocalDateTime createdDate;

    @Schema(description = "Date and time when the file was last updated", example = "2025-10-16T10:20:00")
    private LocalDateTime updatedDate;
}
