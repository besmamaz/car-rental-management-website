package com.example.archi.dto;

import java.util.List;

public class StatisticsDTO {

    private long totalTests;
    private long totalConfirmed;
    private long totalCompleted;
    private long totalPending;
    private double avgTestsPerMonth;
    private List<Long> testsPerMonth; // List to hold the test count for each month

    // Constructor
    public StatisticsDTO(long totalTests, long totalConfirmed, long totalCompleted, long totalPending, 
                        double avgTestsPerMonth, List<Long> testsPerMonth) {
        this.totalTests = totalTests;
        this.totalConfirmed = totalConfirmed;
        this.totalCompleted = totalCompleted;
        this.totalPending = totalPending;
        this.avgTestsPerMonth = avgTestsPerMonth;
        this.testsPerMonth = testsPerMonth;
    }

    // Getters and Setters
    public long getTotalTests() {
        return totalTests;
    }

    public void setTotalTests(long totalTests) {
        this.totalTests = totalTests;
    }

    public long getTotalConfirmed() {
        return totalConfirmed;
    }

    public void setTotalConfirmed(long totalConfirmed) {
        this.totalConfirmed = totalConfirmed;
    }

    public long getTotalCompleted() {
        return totalCompleted;
    }

    public void setTotalCompleted(long totalCompleted) {
        this.totalCompleted = totalCompleted;
    }

    public long getTotalPending() {
        return totalPending;
    }

    public void setTotalPending(long totalPending) {
        this.totalPending = totalPending;
    }

    public double getAvgTestsPerMonth() {
        return avgTestsPerMonth;
    }

    public void setAvgTestsPerMonth(double avgTestsPerMonth) {
        this.avgTestsPerMonth = avgTestsPerMonth;
    }

    public List<Long> getTestsPerMonth() {
        return testsPerMonth;
    }

    public void setTestsPerMonth(List<Long> testsPerMonth) {
        this.testsPerMonth = testsPerMonth;
    }
}
