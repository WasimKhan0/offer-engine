package com.example.freeMock.dto;


import lombok.*;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class PdfDocumentGenerationDto {
    private MultipartFile uploadedFile;
    private transient Resource file;
}
