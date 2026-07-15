package com.mediahub.analytics.controller;

import com.mediahub.analytics.dto.ReportResponse;
import com.mediahub.analytics.service.AnalyticsService;
import com.mediahub.analytics.service.ReportService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mediaHub/reports")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @Autowired
    private AnalyticsService analyticsService;

    @PostMapping("/generate")
    public ReportResponse generateReport() {

        return reportService.generateReport(
                analyticsService.getAnalytics()
        );
    }

    @GetMapping("/{id}")
    public ReportResponse getReportById(
            @PathVariable Long id) {

        return reportService.getReportById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteReport(
            @PathVariable Long id) {

        return reportService.deleteReport(id);
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<byte[]> downloadReport(
            @PathVariable Long id)
            throws Exception {

        byte[] reportData =
                reportService.downloadReport(id);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=AnalyticsReport.xlsx"
                )
                .contentType(
                        MediaType.APPLICATION_OCTET_STREAM
                )
                .body(reportData);
    }
}
