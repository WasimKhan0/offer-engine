package com.example.freeMock.services;

import com.example.freeMock.dto.MobDocumentRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class BulkMleOnboardingServiceV2 {

    public void processFile(MultipartFile file) throws Exception {
        Map<String, List<MobDocumentRequest>> groupedByMid = new LinkedHashMap<>();

        // Step 1: Read & group by MID
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            String line;
            boolean isHeader = true;
            while ((line = reader.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                String[] values = line.split(",", -1);
                String merchantId = values[0].trim();
                if (merchantId.isEmpty()) continue;

                MobDocumentRequest request = new MobDocumentRequest();
                request.setMid(merchantId);
                request.setBizType(getSafeValue(values, 1));
                request.setCategory(getSafeValue(values, 2));
                request.setType(getSafeValue(values, 3));
                request.setS3Link(getSafeValue(values, 4));
                request.setDocStatus(getSafeValue(values, 5));
                request.setName(getSafeValue(values, 6));
                request.setPanName(getSafeValue(values, 7));
                request.setPanDob(getSafeValue(values, 8));
                request.setAmlMatchStatus(getSafeValue(values, 9));
                request.setPepMatchStatus(getSafeValue(values, 10));
                request.setMaxTurnOverInLacs(getSafeValue(values, 11));

                groupedByMid.computeIfAbsent(merchantId, k -> new ArrayList<>()).add(request);
            }
        }

        // Step 2: Chunk by MIDs (50 MIDs per batch)
        Map<String, List<MobDocumentRequest>> currentBatch = new LinkedHashMap<>();
        int batchCount = 0;
        for (Map.Entry<String, List<MobDocumentRequest>> entry : groupedByMid.entrySet()) {
            currentBatch.put(entry.getKey(), entry.getValue());

            if (currentBatch.size() >= 10) {
                submitBatch(new LinkedHashMap<>(currentBatch), ++batchCount);
                currentBatch.clear();
//
//                Thread.sleep(5000);
            }
        }
        // Handle leftovers
        if (!currentBatch.isEmpty()) {
            submitBatch(currentBatch, ++batchCount);
        }

        log.info("✅ Finished processing {} unique MIDs into {} batches",
                groupedByMid.size(), batchCount);
    }

//    private void submitBatch(Map<String, List<MobDocumentRequest>> batch, int batchIndex) {
//        try {
//            File csv = writeChunkToCsv(batch, batchIndex);
//            try {
//                callBulkApi(csv);
//            } finally {
//                if (csv.exists() && !csv.delete()) {
//                    log.warn("Could not delete temp file {}", csv.getAbsolutePath());
//                }
//            }
//            log.info("✅ Batch {} completed with {} MIDs", batchIndex, batch.size());
//        } catch (Exception e) {
//            log.error("❌ Batch {} failed: {}", batchIndex, e.getMessage(), e);
//        }
//    }

    private void submitBatch(Map<String, List<MobDocumentRequest>> batch, int batchIndex) {
        String lastMid = null;
        try {
            // get last MID (LinkedHashMap preserves order)
//            lastMid = batch.keySet().stream()
//                    .reduce((first, second) -> second)
//                    .orElse(null);

            File csv = writeChunkToCsv(batch, batchIndex);
            try {
                callBulkApi(csv);
            } finally {
                if (csv.exists() && !csv.delete()) {
                    log.warn("Could not delete temp file {}", csv.getAbsolutePath());
                }
            }
            // also print to console explicitly (easy to copy)
//            System.out.println("LAST_PROCESSED_MID=" + lastMid);

        } catch (Exception e) {
            log.error(
                    "❌ Batch {} failed | LAST_ATTEMPTED_MID: {} | error: {}",
                    batchIndex,
                    lastMid,
                    e.getMessage(),
                    e
            );
        }
    }

    private File writeChunkToCsv(Map<String, List<MobDocumentRequest>> chunk, int index) throws IOException {
        File tempFile = File.createTempFile("mle_creation_request_" + index + "_", ".csv");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            // header
            writer.write("mid,bizType,category,type,s3Link,docStatus,name,panName,panDob");
            writer.newLine();

            for (Map.Entry<String, List<MobDocumentRequest>> entry : chunk.entrySet()) {
                for (MobDocumentRequest req : entry.getValue()) {
                    writer.write(String.join(",",
                            safe(req.getMid()),
                            safe(req.getBizType()),
                            safe(req.getCategory()),
                            safe(req.getType()),
                            safe(req.getS3Link()),
                            safe(req.getDocStatus()),
                            safe(req.getName()),
                            safe(req.getPanName()),
                            safe(req.getPanDob()),
                            safe(req.getAmlMatchStatus()),
                            safe(req.getPepMatchStatus()),
                            safe(req.getMaxTurnOverInLacs())
                    ));
                    writer.newLine();
                }
            }
        }
        return tempFile;
    }

    private void callBulkApi(File file) {
        log.info("📤 Sending file {} to bulk API", file.getName());

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("bulkMleOnboardingRequest", new FileSystemResource(file));
        body.add("secretKey", "A2AF188116EB8856");

        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

        ResponseEntity<String> response = restTemplate.postForEntity(
                "https://spg-merchant-prod.freecharge.in/api/spg/merchant/bulk/mle/onboarding",
                requestEntity,
                String.class
        );

        log.info("✅ API Response for file {}: [{}] {}", file.getName(),
                response.getStatusCode(), response.getBody());
    }


    private String getSafeValue(String[] values, int index) {
        if (values == null || index >= values.length) {
            return "";
        }
        String val = values[index];
        return val == null ? "" : val.trim();
    }

    private String safe(String val) {
        return val == null ? "" : val;
    }

}


