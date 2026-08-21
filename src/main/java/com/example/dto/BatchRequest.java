package com.example.dto;

import java.time.LocalDate;

public class BatchRequest {

    private String batchName;
    private Long courseId;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer capacity;
    private String status;

    public BatchRequest() {
    }

    public BatchRequest(
            String batchName,
            Long courseId,
            LocalDate startDate,
            LocalDate endDate,
            Integer capacity,
            String status) {

        this.batchName = batchName;
        this.courseId = courseId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.capacity = capacity;
        this.status = status;
    }

    public String getBatchName() {
        return batchName;
    }

    public void setBatchName(String batchName) {
        this.batchName = batchName;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}