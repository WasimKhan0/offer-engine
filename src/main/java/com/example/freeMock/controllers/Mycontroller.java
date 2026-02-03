package com.example.freeMock.controllers;

import com.example.freeMock.dto.MobDocumentRequest;
import com.example.freeMock.services.UpdateMerchantServiceConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.example.freeMock.services.DocValidation;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
public class Mycontroller {

    @Autowired
    private DocValidation docValidation;

    @Autowired
    private UpdateMerchantServiceConfig updateMerchantServiceConfig;


    @PostMapping("/validate/doc")
    public String bulkDocValidate(@RequestPart MultipartFile bulkMleOnboardingRequest) throws IOException {
        Map<String, List<MobDocumentRequest>> requestMap = docValidation.readExcelForMleOnboarding(bulkMleOnboardingRequest);
        // Step 2: Collect all missing docs for all MIDs
        Map<String, List<String>> allMissingDocsMap = new HashMap<>();

        for (Map.Entry<String, List<MobDocumentRequest>> entry : requestMap.entrySet()) {
            String mid = entry.getKey();
            List<MobDocumentRequest> documents = entry.getValue();

            // Get missing docs for this MID
            Map<String, List<String>> missingDocsForMid = updateMerchantServiceConfig.missingDocument(mid, documents);


            // Merge into global map
            allMissingDocsMap.putAll(missingDocsForMid);
        }
        log.info("docs: {}", allMissingDocsMap);

        // Step 3: Write all missing docs in one CSV
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String fileName = "missing_docs_" + timestamp + ".csv";

        updateMerchantServiceConfig.writeMissingDocsToCsv(allMissingDocsMap, "C:\\Users\\wasim.khan\\Documents", fileName);

        return "Missing docs written to CSV: " + fileName;

        }






}
