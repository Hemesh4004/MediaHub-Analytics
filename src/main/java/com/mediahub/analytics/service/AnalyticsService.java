package com.mediahub.analytics.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class AnalyticsService {

    private static final Logger logger =
            LoggerFactory.getLogger(AnalyticsService.class);

    @Autowired
    private WebClient webClient;

    @Value("${contentcatalog.base-url}")
    private String contentCatalogBaseUrl;

    public Map<String, Object> getAnalytics() {

        Map<String, Object> dashboard =
                new HashMap<>();

        dashboard.put(
                "contentCatalogAnalytics",
                getContentCatalogAnalytics()
        );

        dashboard.put(
                "subscriptionAnalytics",
                getSubscriptionAnalytics()
        );

        dashboard.put(
                "editorialAnalytics",
                getEditorialAnalytics()
        );

        dashboard.put(
                "licensingAnalytics",
                getLicensingAnalytics()
        );

        dashboard.put(
                "revenueAnalytics",
                getRevenueAnalytics()
        );

        dashboard.put(
                "notificationAnalytics",
                getNotificationAnalytics()
        );

        return dashboard;
    }

    private Map<String, Object>
    getContentCatalogAnalytics() {

        logger.info(
                "Fetching analytics data from Content Catalog Service"
        );

        try {

            List<Map<String, Object>> contents =
                    webClient.get()
                            .uri(
                                    contentCatalogBaseUrl
                                    + "/mediahub/contentCatalog/contentAsset/fetchContents"
                            )
                            .retrieve()
                            .bodyToMono(List.class)
                            .block();

            int totalContents =
                    contents != null
                    ? contents.size()
                    : 0;

            Map<String, Integer> statusMap =
                    new HashMap<>();

            Map<String, Integer> typeMap =
                    new HashMap<>();

            if (contents != null) {

                for (Map<String, Object> c : contents) {

                    String status =
                            String.valueOf(
                                    c.get("status")
                            );

                    statusMap.put(
                            status,
                            statusMap.getOrDefault(
                                    status,
                                    0
                            ) + 1
                    );

                    String type =
                            String.valueOf(
                                    c.get("type")
                            );

                    typeMap.put(
                            type,
                            typeMap.getOrDefault(
                                    type,
                                    0
                            ) + 1
                    );
                }
            }

            List<Map<String, Object>> statusList =
                    new ArrayList<>();

            for (String key : statusMap.keySet()) {

                Map<String, Object> obj =
                        new HashMap<>();

                obj.put("label", key);
                obj.put("count", statusMap.get(key));

                statusList.add(obj);
            }

            List<Map<String, Object>> typeList =
                    new ArrayList<>();

            for (String key : typeMap.keySet()) {

                Map<String, Object> obj =
                        new HashMap<>();

                obj.put("label", key);
                obj.put("count", typeMap.get(key));

                typeList.add(obj);
            }

            Map<String, Object> response =
                    new HashMap<>();

            response.put(
                    "totalContents",
                    totalContents
            );

            response.put(
                    "contentStatusBreakdown",
                    statusList
            );

            response.put(
                    "contentTypeBreakdown",
                    typeList
            );

            return response;

        } catch (Exception e) {

            logger.error(
                    "Error while collecting content analytics",
                    e
            );

            Map<String, Object> response =
                    new HashMap<>();

            response.put(
                    "error",
                    "Unable to fetch Content Catalog analytics"
            );

            return response;
        }
    }

    private Map<String, Object>
    getSubscriptionAnalytics() {

        Map<String, Object> response =
                new HashMap<>();

        response.put(
                "status",
                "Subscription & Plan Management not integrated"
        );

        return response;
    }

    private Map<String, Object>
    getEditorialAnalytics() {

        Map<String, Object> response =
                new HashMap<>();

        response.put(
                "status",
                "Editorial & Content Scheduling not integrated"
        );

        return response;
    }

    private Map<String, Object>
    getLicensingAnalytics() {

        Map<String, Object> response =
                new HashMap<>();

        response.put(
                "status",
                "Content Licensing & Rights Management not integrated"
        );

        return response;
    }

    private Map<String, Object>
    getRevenueAnalytics() {

        Map<String, Object> response =
                new HashMap<>();

        response.put(
                "status",
                "Royalty & Revenue Management not integrated"
        );

        return response;
    }

    private Map<String, Object>
    getNotificationAnalytics() {

        Map<String, Object> response =
                new HashMap<>();

        response.put(
                "status",
                "Notifications & Alerts not integrated"
        );

        return response;
    }
}