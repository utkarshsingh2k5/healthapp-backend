package com.example.healthapp.controller;

import com.example.healthapp.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@CrossOrigin
public class ReportController {

    @Autowired
    private ReportService reportService;

    @PostMapping("/upload-report")
    public String uploadReport(@RequestParam("file") MultipartFile file) {
        return reportService.processReport(file);
    }
}