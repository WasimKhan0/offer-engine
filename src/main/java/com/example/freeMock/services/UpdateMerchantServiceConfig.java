package com.example.freeMock.services;

import com.example.freeMock.dto.MobDocumentRequest;
import com.example.freeMock.enums.DocumentCategoryMapper;
import com.example.freeMock.enums.DocumentType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@Slf4j
public class UpdateMerchantServiceConfig {

    public Map<String, List<String>> missingDocument(String mid, List<MobDocumentRequest> documentRequestList) {

        Map<String, List<String>> additionalDocs = new HashMap<>();
        Map<String, List<String>> missingDocsMap = new HashMap<>();

        String bizType = null;

        for (MobDocumentRequest doc : documentRequestList) {
            String category = doc.getCategory();
            String type = doc.getType();
            bizType = doc.getBizType();
            // ask enum for mapping
            String businessKey = DocumentCategoryMapper.mapCategory(category, type);

            if (businessKey != null) {
                additionalDocs
                        .computeIfAbsent(businessKey, k -> new ArrayList<>())
                        .add(doc.getS3Link() + "/" + doc.getName());
            }
        }
        log.info("docs: {}", additionalDocs);
        if (additionalDocs.containsKey("PROOF_OF_ADDRESS_1")
                && additionalDocs.containsKey("PROOF_OF_ADDRESS_2")) {

            List<String> merged = Stream.concat(
                    additionalDocs.get("PROOF_OF_ADDRESS_1").stream(),
                    additionalDocs.get("PROOF_OF_ADDRESS_2").stream()
            ).collect(Collectors.toList());

            additionalDocs.put(DocumentType.BO_ADDRESS.name(), merged);

            // cleanup the old keys
            additionalDocs.remove("PROOF_OF_ADDRESS_1");
            additionalDocs.remove("PROOF_OF_ADDRESS_2");
        }

        log.info("document created: {}",additionalDocs);
        String missingMid = null;

        // Case 1: Individual
        if ("Individual".equalsIgnoreCase(bizType)) {
            List<String> required = List.of(
                    DocumentType.BO_ADDRESS.name(),
                    DocumentType.AUTHORISED_SIGNATORY_SELFIE.name(),
                    DocumentType.SHOP_PICS.name()
            );

            List<String> missingDocs = new ArrayList<>();
            for (String req : required) {
                if (!additionalDocs.containsKey(req)) {
                    missingDocs.add(req);
                }
            }

            if (!missingDocs.isEmpty()) {
                log.info("Missing required docs for Individual mid {}: {}", mid, missingDocs);
                missingDocsMap.put(mid, missingDocs);
            }
        }
        log.info("Individual missing document: {}",missingDocsMap);

        // Case 2: Sole Trader
        if ("Sole Trader".equalsIgnoreCase(bizType)) {
            List<String> baseRequired = List.of(
                    DocumentType.BO_ADDRESS.name(),
                    DocumentType.AUTHORISED_SIGNATORY_SELFIE.name(),
                    DocumentType.SHOP_PICS.name()
            );

            List<String> missingDocs = new ArrayList<>();

            // check base required
            for (String req : baseRequired) {
                if (!additionalDocs.containsKey(req)) {
                    missingDocs.add(req);
                }
            }
            // check GST or Proof pair
            boolean gstPresent = additionalDocs.containsKey(DocumentType.GST.name());
            boolean proofPairPresent = additionalDocs.containsKey(DocumentType.PROOF_BUSINESS_1.name()) &&
                    additionalDocs.containsKey(DocumentType.PROOF_BUSINESS_2.name());

            if (!(gstPresent || proofPairPresent)) {
                if (!gstPresent) {
                    missingDocs.add(DocumentType.GST.name());
                }
                if (!proofPairPresent) {
                    if (!additionalDocs.containsKey(DocumentType.PROOF_BUSINESS_1.name())) {
                        missingDocs.add(DocumentType.PROOF_BUSINESS_1.name());
                    }
                    if (!additionalDocs.containsKey(DocumentType.PROOF_BUSINESS_2.name())) {
                        missingDocs.add(DocumentType.PROOF_BUSINESS_2.name());
                    }
                }
            }

            if (!missingDocs.isEmpty()) {
                log.info("Missing required docs for Sole Trader mid {}: {}", mid, missingDocs);
                missingDocsMap.put(mid, missingDocs);
            }
        }
        return missingDocsMap;
    }

    public static void writeMissingDocsToCsv(Map<String, List<String>> missingDocsMap, String directoryPath, String fileName) {
        try {
            // Ensure directory exists
            Path dirPath = Path.of(directoryPath);
            if (!Files.exists(dirPath)) {
                Files.createDirectories(dirPath);
            }

            String filePath = directoryPath + "/" + fileName;

            try (FileWriter writer = new FileWriter(filePath)) {
                // Write header
                writer.append("MID,Missing_Documents\n");

                // Write each MID and its missing docs
                for (Map.Entry<String, List<String>> entry : missingDocsMap.entrySet()) {
                    String mid = entry.getKey();

                    String docs = String.join(" | ", entry.getValue()); // separate missing docs with |
                    writer.append(mid).append(",").append(docs).append("\n");
                }
            }

            System.out.println("✅ CSV file written successfully at: " + filePath);


        } catch (IOException e) {
            throw new RuntimeException("Error writing CSV file", e);
        }

        }
}
