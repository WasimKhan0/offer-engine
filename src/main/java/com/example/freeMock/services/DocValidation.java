package com.example.freeMock.services;

import com.example.freeMock.dto.MobDocumentRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class DocValidation {

    @Autowired
    private UpdateMerchantServiceConfig updateMerchantServiceConfig;


    public String bulkMleOnboarding(MultipartFile mleOnboardingRequest) throws IOException {
        Map<String, List<MobDocumentRequest>> requestMap = readExcelForMleOnboarding(mleOnboardingRequest);
        String response = null;
        for (Map.Entry<String, List<MobDocumentRequest>> entry : requestMap.entrySet()) {
            String mid = entry.getKey();
            List<MobDocumentRequest> documents = entry.getValue();
            log.info("documents {}",documents);
            updateMerchantServiceConfig.missingDocument(mid, documents);
        }
        return response;
    }

    public Map<String, List<MobDocumentRequest>> readExcelForMleOnboarding(MultipartFile mleOnboardingRequest) throws IOException {
        Map<String, List<MobDocumentRequest>> requestMap = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(mleOnboardingRequest.getInputStream()))) {
            String line;
            boolean isHeader = true;

            while ((line = reader.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue; // Skip header row
                }

                String[] values = line.split(",", -1);
                if (values.length < 9) {
                    continue;
                }

                String merchantId = values[0].trim();
                if (merchantId.isEmpty()) {
                    continue;
                }

                // Always get or create a list for this MID
                List<MobDocumentRequest> list = requestMap.computeIfAbsent(merchantId, k -> new ArrayList<>());

                // Create request object
                MobDocumentRequest request = new MobDocumentRequest();
                request.setMid(merchantId);
                request.setBizType(values[1].trim());
                request.setCategory(values[2].trim());
                request.setType(values[3].trim());
                request.setS3Link(values[4].trim());
                request.setDocStatus(values[5].trim());
                request.setName(values[6].trim());
                request.setPanName(values[7].trim());
                request.setPanDob(values[8].trim());
                // Add to the same MID’s list
                list.add(request);
            }
        }
        return requestMap;
    }

}
