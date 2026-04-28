package com.example.healthapp.service;
import com.example.healthapp.repository.ReportRepository;
import com.example.healthapp.entity.Report;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import org.springframework.beans.factory.annotation.Autowired;
import java.time.LocalDateTime;
import org.springframework.http.HttpHeaders;
import org.springframework.core.io.InputStreamResource;


@Service
public class ReportService {
    @Autowired
    private ReportRepository reportRepository;

    public String processReport(MultipartFile file) {

        try {
            String url = "https://health-api-production-9e67.up.railway.app/analyze";

            RestTemplate restTemplate = new RestTemplate();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);

            // ✅ IMPORTANT FIX
            MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
           body.add("file", new MultipartInputStreamFileResource(
                file.getInputStream(),
                file.getOriginalFilename()
            ));

            HttpEntity<MultiValueMap<String, Object>> requestEntity =
                    new HttpEntity<>(body, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(
                    url,
                    requestEntity,
                    String.class
            );

            
            Report report = new Report();
            report.setFileName(file.getOriginalFilename());
            report.setResult(response.getBody());
            report.setCreatedAt(LocalDateTime.now());
            
            reportRepository.save(report);
            return response.getBody();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }
}