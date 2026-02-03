package com.example.freeMock.services;

import com.example.freeMock.dto.MobDocumentRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;


import java.io.*;
import java.util.*;
import java.util.concurrent.*;

@Slf4j
@Service
public class BulkMleOnboardingService {

    private final ExecutorService executor = Executors.newFixedThreadPool(5); // 5 workers
    private final Semaphore tpsSemaphore = new Semaphore(5); // allows 5 permits per second

public void processFile(MultipartFile file) throws Exception {
    Map<String, List<MobDocumentRequest>> groupedByMid = new LinkedHashMap<>();

    // Step 1: Read & group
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

            groupedByMid.computeIfAbsent(merchantId, k -> new ArrayList<>()).add(request);
        }
    }

    // Step 2: Chunk by MIDs (50 MIDs per batch)
    Map<String, List<MobDocumentRequest>> currentBatch = new LinkedHashMap<>();
    int batchCount = 0;

    for (Map.Entry<String, List<MobDocumentRequest>> entry : groupedByMid.entrySet()) {
        currentBatch.put(entry.getKey(), entry.getValue());

        if (currentBatch.size() >= 50) {
            submitBatch(new LinkedHashMap<>(currentBatch));
            currentBatch.clear();
            batchCount++;
        }
    }
    // Handle leftovers
    if (!currentBatch.isEmpty()) {
        submitBatch(currentBatch);
        batchCount++;
    }


    executor.shutdown();
    executor.awaitTermination(6, TimeUnit.HOURS);
    log.info("✅ Finished processing {} rows into {} batches", groupedByMid.size(), batchCount);
}

    private String getSafeValue(String[] values, int index) {
        if (values == null || index >= values.length) {
            return ""; // missing column → empty string
        }
        String val = values[index];
        return val == null ? "" : val.trim(); // null-safe + trim
    }


    public BulkMleOnboardingService() {
        // refill permits every second
        Executors.newSingleThreadScheduledExecutor()
                .scheduleAtFixedRate(() -> {
                    int toRelease = 5 - tpsSemaphore.availablePermits();
                    if (toRelease > 0) {
                        tpsSemaphore.release(toRelease);
                    }
                }, 1, 1, TimeUnit.SECONDS);
    }

    private void submitBatch(Map<String, List<MobDocumentRequest>> batch) {
        executor.submit(() -> {
            try {
                // throttle here
                tpsSemaphore.acquire();

                File csv = writeChunkToCsv(batch, (int) System.nanoTime());
                callBulkApi(csv);
                csv.delete();
            } catch (Exception e) {
                log.error("Batch failed", e);
            }
        });
    }

    private File writeChunkToCsv(Map<String, List<MobDocumentRequest>> chunk, int index) throws IOException {
        File tempFile = File.createTempFile("mle_creation_request_" + index, ".csv");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            writer.write("mid,bizType,category,type,s3Link,docStatus,name,panName,panDob");
            writer.newLine();
            for (Map.Entry<String, List<MobDocumentRequest>> entry : chunk.entrySet()) {
                for (MobDocumentRequest req : entry.getValue()) {
                    writer.write(String.join(",",
                            Optional.ofNullable(req.getMid()).orElse(""),
                            Optional.ofNullable(req.getBizType()).orElse(""),
                            Optional.ofNullable(req.getCategory()).orElse(""),
                            Optional.ofNullable(req.getType()).orElse(""),
                            Optional.ofNullable(req.getS3Link()).orElse(""),
                            Optional.ofNullable(req.getDocStatus()).orElse(""),
                            Optional.ofNullable(req.getName()).orElse(""),
                            Optional.ofNullable(req.getPanName()).orElse(""),
                            Optional.ofNullable(req.getPanDob()).orElse("")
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

        log.info("✅ API Response for file {}: [{}] {}", file.getName(), response.getStatusCode(), response.getBody());
    }
}
