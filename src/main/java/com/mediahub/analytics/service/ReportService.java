package com.mediahub.analytics.service;

import com.mediahub.analytics.dto.ReportResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Service
public class ReportService {

    private final Map<Long, ReportResponse> reportStore =
            new HashMap<>();

    private Long reportCounter = 1L;

    public ReportResponse generateReport(
            Map<String, Object> analyticsData) {

        Map<String, Object> contentAnalytics =
                (Map<String, Object>) analyticsData.get(
                        "contentCatalogAnalytics"
                );

        int totalContents = 0;

        if (contentAnalytics != null
                && contentAnalytics.get("totalContents") != null) {

            totalContents =
                    (Integer) contentAnalytics.get(
                            "totalContents"
                    );
        }

        ReportResponse report =
                new ReportResponse(
                        reportCounter++,
                        "Content Analytics Report",
                        LocalDate.now().toString(),
                        totalContents
                );

        reportStore.put(
                report.getReportId(),
                report
        );

        return report;
    }

    public ReportResponse getReportById(Long id) {
        return reportStore.get(id);
    }

    public String deleteReport(Long id) {

        if (reportStore.remove(id) != null) {
            return "Report deleted successfully";
        }

        return "Report not found";
    }

    public byte[] downloadReport(Long id)
            throws Exception {

        ReportResponse report =
                reportStore.get(id);

        if (report == null) {
            throw new RuntimeException(
                    "Report not found"
            );
        }

        XSSFWorkbook workbook =
                new XSSFWorkbook();

        Sheet sheet =
                workbook.createSheet(
                        "Analytics Report"
                );

        Row row0 = sheet.createRow(0);
        row0.createCell(0)
                .setCellValue("Report ID");
        row0.createCell(1)
                .setCellValue(report.getReportId());

        Row row1 = sheet.createRow(1);
        row1.createCell(0)
                .setCellValue("Report Name");
        row1.createCell(1)
                .setCellValue(report.getReportName());

        Row row2 = sheet.createRow(2);
        row2.createCell(0)
                .setCellValue("Generated Date");
        row2.createCell(1)
                .setCellValue(report.getGeneratedDate());

        Row row3 = sheet.createRow(3);
        row3.createCell(0)
                .setCellValue("Total Contents");
        row3.createCell(1)
                .setCellValue(report.getTotalContents());

        ByteArrayOutputStream out =
                new ByteArrayOutputStream();

        workbook.write(out);
        workbook.close();

        return out.toByteArray();
    }
}