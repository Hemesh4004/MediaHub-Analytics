package com.mediahub.analytics.dto;
public class AnalyticsResponse {
    private int totalSubscriptions;
    private int activeSubscriptions;
    private int failedPayouts;
    private int totalRevenue;
    public AnalyticsResponse(int t,int a,int f,int r){
        this.totalSubscriptions=t;
        this.activeSubscriptions=a;
        this.failedPayouts=f;
        this.totalRevenue=r;
    }
    public int getTotalSubscriptions(){return totalSubscriptions;}
    public int getActiveSubscriptions(){return activeSubscriptions;}
    public int getFailedPayouts(){return failedPayouts;}
    public int getTotalRevenue(){return totalRevenue;}
}