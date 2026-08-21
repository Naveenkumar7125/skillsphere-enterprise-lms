package com.example.dto;

import java.math.BigDecimal;

public class CourseRequest {

    private String title;
    private String description;
    private String category;
    private Integer duration;
    private BigDecimal fee;

    public CourseRequest() {
    }

    public CourseRequest(
            String title,
            String description,
            String category,
            Integer duration,
            BigDecimal fee) {

        this.title = title;
        this.description = description;
        this.category = category;
        this.duration = duration;
        this.fee = fee;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public BigDecimal getFee() {
        return fee;
    }

    public void setFee(BigDecimal fee) {
        this.fee = fee;
    }
}