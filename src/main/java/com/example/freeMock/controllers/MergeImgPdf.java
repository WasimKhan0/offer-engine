//package com.example.freeMock.controllers;
//
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.core.io.ByteArrayResource;
//import org.springframework.core.io.Resource;
//import org.springframework.http.ContentDisposition;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@Slf4j
//@RestController
//@RequestMapping("/api/merchant/V2")
//public class MergeImgPdf {
//
//    public static final String CAF_FILE_NAME = "Merchant_CAF.pdf";
//    public static final String CONTEXT_TYPE = "application/pdf";
//    public static final String CAF_POSITION = "TOP";
//
//    @PostMapping("/generate")
//    public ResponseEntity<Resource> generatePdfV2(@RequestBody CafGenerationFieldDtoV2 request) {
//        DocumentDtoPdfgenDtoV2 documentDto = getDocumentDtoResponseEntityV2(request);
//
////        demo(documentDto); // Optional logging
//
//        ByteArrayResource resource = (ByteArrayResource) documentDto.getFile();
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_PDF);
//        headers.setContentDisposition(
//                ContentDisposition.builder("attachment")
//                        .filename("caf_merged_pdf.pdf")
//                        .build()
//        );
//        return ResponseEntity.ok()
//                .headers(headers)
//                .contentLength(resource.contentLength())
//                .body(resource);
//    }
//
//}
