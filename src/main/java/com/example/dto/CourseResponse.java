package com.example.dto;

import java.math.BigDecimal;

public class CourseResponse {

    private Long id;
    private String title;
    private String description;
    private String category;
    private Integer duration;
    private BigDecimal fee;

    public CourseResponse() {
    }

    public CourseResponse(
            Long id,
            String title,
            String description,
            String category,
            Integer duration,
            BigDecimal fee) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.category = category;
        this.duration = duration;
        this.fee = fee;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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