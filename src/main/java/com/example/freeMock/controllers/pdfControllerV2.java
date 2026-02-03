package com.example.freeMock.controllers;

import com.example.freeMock.dto.CafGenerationFieldDtoV2;
import com.example.freeMock.dto.CustomMultipartFile;
import com.example.freeMock.dto.PdfDocumentGenerationDto;
 import lombok.extern.slf4j.Slf4j;
 import org.apache.pdfbox.multipdf.PDFMergerUtility;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import java.io.IOException;

import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.image.LosslessFactory;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

@Slf4j
@RestController
@RequestMapping("/api/merchant/V2")
public class pdfControllerV2 {

    public static final String CAF_FILE_NAME = "Merchant_CAF.pdf";
    public static final String CONTEXT_TYPE = "application/pdf";
    public static final String CAF_POSITION = "TOP";

     @PostMapping("/generate")
    public ResponseEntity<Resource> generatePdfV2(@RequestBody CafGenerationFieldDtoV2 request) {
        PdfDocumentGenerationDto documentDto = convertMultipleFileInSinglePdf(request);

//        demo(documentDto); // Optional logging

        ByteArrayResource resource = (ByteArrayResource) documentDto.getFile();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDisposition(
                ContentDisposition.builder("attachment")
                        .filename("caf_merged_pdf.pdf")
                        .build()
        );

        return ResponseEntity.ok()
                .headers(headers)
                .contentLength(resource.contentLength())
                .body(resource);
    }



    PdfDocumentGenerationDto convertMultipleFileInSinglePdf(CafGenerationFieldDtoV2 request) {
        try (PDDocument document = new PDDocument()) {

            for (String url : request.getMediaUrls()) {
                if (isPdfV2(url)) {
                    File pdfFile = downloadFileV2(url);
                    if (pdfFile.exists() && pdfFile.length() > 0) {
                        try (PDDocument srcPdf = PDDocument.load(pdfFile)) {
                            PDFMergerUtility merger = new PDFMergerUtility();
                            merger.appendDocument(document, srcPdf);
                        } finally {
                            boolean deleted = pdfFile.delete();
                            if (!deleted) {
                                log.warn("Temporary file {} could not be deleted.", pdfFile.getAbsolutePath());
                            }
                        }
                    } else {
//                        throw new IOException("Failed to download or load PDF from URL: " + url);
                    }
                } else {
                    addImagePageFromUrlV2(document, url);
                }
            }

            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            document.save(byteArrayOutputStream);
            return getDocumentDtoPdfGenV2(byteArrayOutputStream);

        } catch (Exception e) {
            throw new RuntimeException("Failed to generate PDF document", e);
        }
    }

    private void addImagePageFromUrlV2(PDDocument document, String imageUrl) throws IOException, java.io.IOException {
        BufferedImage bufferedImage = ImageIO.read(new URL(imageUrl));
        if (bufferedImage == null) {
            throw new IOException("Failed to read image from URL: " + imageUrl);
        }

        PDPage page = new PDPage(PDRectangle.A4);
        document.addPage(page);

        PDImageXObject pdImage = LosslessFactory.createFromImage(document, bufferedImage);

        float pageWidth = page.getMediaBox().getWidth();
        float pageHeight = page.getMediaBox().getHeight();

        float imageWidth = pdImage.getWidth();
        float imageHeight = pdImage.getHeight();

        float scale = Math.min(pageWidth / imageWidth, pageHeight / imageHeight) * 0.95f;
        float scaledWidth = imageWidth * scale;
        float scaledHeight = imageHeight * scale;

        float x = (pageWidth - scaledWidth) / 2;
        float y = (pageHeight - scaledHeight) / 2;

        try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
            contentStream.drawImage(pdImage, x, y, scaledWidth, scaledHeight);
        }
    }


    public static boolean isPdfV2(String fileUrl) {

        if (fileUrl == null) {
            return false;
        }
        try {
            URL url = new URL(fileUrl);
            String path = url.getPath();
            return path.toLowerCase().endsWith(".pdf");
        } catch (MalformedURLException e) {
            log.error("Invalid URL format: {}", fileUrl, e);
            return false;
        }
    }

    private File downloadFileV2(String fileUrl) throws IOException, java.io.IOException {
        URL url = new URL(fileUrl);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setConnectTimeout(10000);
        connection.setReadTimeout(15000);
        connection.setInstanceFollowRedirects(true);

        int responseCode = connection.getResponseCode();
        if (responseCode != HttpURLConnection.HTTP_OK) {
            throw new IOException("Failed to download file from " + fileUrl + ", HTTP response code: " + responseCode);
        }

        String contentType = connection.getContentType();
        if (!"application/pdf".equalsIgnoreCase(contentType)) {
            throw new IOException("Expected a PDF, but got Content-Type: " + contentType);
        }

        File tempFile = File.createTempFile("downloaded", ".pdf");

        try (InputStream in = connection.getInputStream(); FileOutputStream out = new FileOutputStream(tempFile)) {
            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
        } finally {
            connection.disconnect();
        }

        if (tempFile.length() == 0) {
            throw new IOException("Downloaded file is empty. URL might be incorrect or require authentication.");
        }

        return tempFile;
    }


    private static PdfDocumentGenerationDto getDocumentDtoPdfGenV2(ByteArrayOutputStream byteArrayOutputStream) {
        byte[] pdfBytes = byteArrayOutputStream.toByteArray();

        MultipartFile multipartFile = new CustomMultipartFile(CAF_FILE_NAME, CONTEXT_TYPE, pdfBytes);

        ByteArrayResource resource = new ByteArrayResource(pdfBytes);

        PdfDocumentGenerationDto documentDtoPdfGenV2 = new PdfDocumentGenerationDto();

        documentDtoPdfGenV2.setUploadedFile(multipartFile);
        documentDtoPdfGenV2.setFile(resource);
        return documentDtoPdfGenV2;
    }
}
