package com.mediahub.analytics.controller;

import java.util.Map;

import com.mediahub.analytics.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mediaHub/analytics")
public class AnalyticsController {

    @Autowired
    private AnalyticsService service;

    // Analytics Dashboard
    @GetMapping("/dashboard")
    public Map<String, Object> getDashboard() {
        return service.getAnalytics();
    }

    // Reporting API
    @GetMapping("/reports/summary")
    public Map<String, Object> getSummaryReport() {
        return service.getAnalytics();
    }
}
