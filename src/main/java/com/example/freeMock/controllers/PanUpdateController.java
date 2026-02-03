package com.example.freeMock.controllers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/mock")
@Slf4j
public class PanUpdateController {


    public static String prodUrl = "https://spg-merchant-prod.freecharge.in/api/spg/merchant/execute/dynamic/query";
    public static String stgUrl = "https://spg-merchant-staging.fcinternal.in/api/spg/merchant/execute/dynamic/query";

    private final RestTemplate restTemplate;

    public PanUpdateController(RestTemplateBuilder builder) {
        this.restTemplate = builder.build();
    }

//    @Autowired
//    @Qualifier("updateExecutor")
//    private ThreadPoolTaskExecutor executor;

    @PostMapping(value = "/update")
    public ResponseEntity<?> uploadCsvAndUpdatePan(@RequestParam("file") MultipartFile file) {
//        AtomicInteger successCnt = new AtomicInteger(0);
//        AtomicInteger failedCnt = new AtomicInteger(0);

//         Configure executor
//        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
//        executor.setCorePoolSize(5);
//        executor.setMaxPoolSize(50);
//        executor.setQueueCapacity(10000);
//        executor.setThreadNamePrefix("update-worker-");
//        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
//        executor.initialize();
//        List<Future<?>> futures = new ArrayList<>();
        boolean isHeader = true;
        int counter = 0;
        try (BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            String line;
            while ((line = br.readLine()) != null) {
                AtomicInteger fre = new AtomicInteger();

                AtomicInteger cnt = new AtomicInteger();

                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                String[] arr = line.split(",");
                if (arr.length < 2) continue;

                String mid = arr[0].trim();
                String date = arr[1].trim();

                // Throttle task submission if queue size is too large
//                while (executor.getThreadPoolExecutor().getQueue().size() > 9000) {
//                    try {
//                        Thread.sleep(200);
//                    } catch (InterruptedException e) {
//                        Thread.currentThread().interrupt();
//                    }
//                }
                setBizType(mid, date);
                counter++;
                System.out.println("count :: " + counter);
//
//               Future<?> future = executor.submit(() -> {
//                 try {
                callDynamicQueryApi(mid, date);
//                     cnt.set(fre.getAndIncrement());
//                     System.out.println("count :: " + cnt);
//                 } catch (Exception e) {
//                     System.out.println("failed :: ");
//                 }
//                });
//                futures.add(future);
//                lineCount++;
//                if (lineCount % 100 == 0) {
//                    System.out.println("Submitted " + lineCount + " tasks so far. Queue size: " +
//                            executor.getThreadPoolExecutor().getQueue().size());
//                }
            }

            // Wait for all submitted tasks to complete
//            for (Future<?> f : futures) {
//                try {
//                    f.get();
//                } catch (Exception ignored) {
//                }
//            }

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error processing file: " + e.getMessage());
        }
        String response = "Success count: " + counter;
        return ResponseEntity.ok(response);
    }

    private void callDynamicQueryforPanUpdate(String entityCode, String pan) {
        String url = stgUrl;

        String query = "UPDATE entity_details SET pan = '" + pan + "'";
        String whereClause = "entity_code IN ('" + entityCode + "')";

        Map<String, Object> request = new HashMap<>();
        request.put("query", query);
        request.put("checksum", "ZG9uJ3Qgc2hhcmUgdGhpcyBrZXkh");
        request.put("whereClause", whereClause);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(request, headers);

        restTemplate.postForEntity(url, entity, String.class);
    }


    private void callDynamicQueryApi(String entityCode, String created_on) {
        String url = prodUrl;

        String query = "UPDATE entity_details SET created_on = '" + created_on + "'";
        String whereClause = "entity_code IN ('" + entityCode + "')";

        Map<String, Object> request = new HashMap<>();
        request.put("query", query);
        request.put("checksum", "5fade581-31b2-4bc9-b88d-87c922938c52");
        request.put("whereClause", whereClause);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(request, headers);

        restTemplate.postForEntity(url, entity, String.class);
    }


    private void mleMidMapping(String mid, String mle_id) {
        String url = stgUrl;

        String query = "UPDATE entity_details SET mle_id = '" + mle_id + "'";
        String whereClause = "entity_code IN ('" + mid + "')";

        Map<String, Object> request = new HashMap<>();
        request.put("query", query);
        request.put("checksum", "ZG9uJ3Qgc2hhcmUgdGhpcyBrZXkh");
        request.put("whereClause", whereClause);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(request, headers);

        restTemplate.postForEntity(url, entity, String.class);
    }


    @PostMapping(value = "/update/risk/section")
    public ResponseEntity<?> uploadCsvAndAddRiskSection(@RequestParam("file") MultipartFile file) {

        int successCount = 0;
        int failedCount = 0;


        try (BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()))) {

            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {

                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                if (line.trim().isEmpty()) continue;

                String mid = line.trim();

                try {
                    callDynamicRiskUpdate(mid);
                    successCount++;
                } catch (Exception e) {
                    failedCount++;
                    System.out.println("Failed for MID: " + mid + " → " + e.getMessage());
                }
            }

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error processing file: " + e.getMessage());
        }

        return ResponseEntity.ok("Success: " + successCount + " Failed: " + failedCount);
    }


    private void callDynamicRiskUpdate(String mid) {


        //String url = "https://spg-merchant-staging.fcinternal.in/api/spg/merchant/execute/dynamic/query";
//        String url = "https://spg-merchant-prod.freecharge.in/api/spg/merchant/execute/dynamic/query";

        String query = "UPDATE entity_details SET metadata = JSON_SET(metadata, '$.riskData', JSON_OBJECT('amlPepResponses', JSON_ARRAY(JSON_OBJECT('amlPepResponse', JSON_OBJECT('amlMatchStatus', 'Not_Match', 'pepMatchStatus', 'Not_Match')))))";
        String whereClause = "entity_code IN ('" + mid + "')";

        Map<String, Object> request = new HashMap<>();
        request.put("query", query);
        request.put("checksum", "ZG9uJ3Qgc2hhcmUgdGhpcyBrZXkh");
        request.put("whereClause", whereClause);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(request, headers);
//        restTemplate.postForEntity(url, entity, String.class);
    }

    private void callTxnLimitQuery(String entityDetailsId, String limit) {
        String url = stgUrl;

        String query = "UPDATE entity_configuration SET configuration = JSON_SET(configuration, " +
                "'$.integrationData.dailyTransactionLimit', " + limit + ", " +
                "'$.integrationData.monthlyTransactionLimit', " + limit + ", " +
                "'$.integrationData.perTransactionLimit', " + limit + ")";

        String whereClause = "entity_details_id IN ('" + entityDetailsId + "')";

        Map<String, Object> request = new HashMap<>();
        request.put("query", query);
        request.put("checksum", "ZG9uJ3Qgc2hhcmUgdGhpcyBrZXkh");
        request.put("whereClause", whereClause);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(request, headers);
        restTemplate.postForEntity(url, entity, String.class);
    }

    private void callTurnOverAmount(String mleId, String turnOverAmount) {
        String url = stgUrl;
        String query = "UPDATE entity_details SET metadata = JSON_SET(metadata, "
                + "'$.additionalMetadata.turnOver', '" + turnOverAmount + "')";

        String whereClause = "entity_code IN ('" + mleId + "')";

        Map<String, Object> request = new HashMap<>();
        request.put("query", query);
        request.put("checksum", "ZG9uJ3Qgc2hhcmUgdGhpcyBrZXkh");
        request.put("whereClause", whereClause);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(request, headers);
        restTemplate.postForEntity(url, entity, String.class);
    }

    private void setBizType(String mid, String biztype) {
        String url = stgUrl;
        String query = "UPDATE entity_details SET metadata = JSON_SET(metadata, "
                + "'$.businessType', '" + biztype + "')";

        String whereClause = "entity_code IN ('" + mid + "')";

        Map<String, Object> request = new HashMap<>();
        request.put("query", query);
        request.put("checksum", "ZG9uJ3Qgc2hhcmUgdGhpcyBrZXkh");
        request.put("whereClause", whereClause);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(request, headers);
        restTemplate.postForEntity(url, entity, String.class);
    }
}
