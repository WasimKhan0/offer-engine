package com.example.freeMock.controllers;

import com.example.freeMock.services.BulkMleOnboardingService;
import com.example.freeMock.services.BulkMleOnboardingServiceV2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class CreateMle {

    @Autowired
    private BulkMleOnboardingService bulkMleOnboardingService;


    @Autowired
    private BulkMleOnboardingServiceV2 bulkMleOnboardingServiceV2;


    @PostMapping("/bulk/upload")
    public ResponseEntity<String> uploadCsv(@RequestParam("file") MultipartFile file) {
        try {
            bulkMleOnboardingServiceV2.processFile(file);
            return ResponseEntity.ok("File processed in batches of 50 and sent to API.");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
        }
    }
}
