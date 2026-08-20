package com.skillsphere.examination.dto;

import java.math.BigDecimal;
import java.util.List;

import lombok.Data;


@Data
public class QuestionResponse {

    private Long id;

    private Long examId;

    private String questionText;

    private BigDecimal marks;

    private BigDecimal negativeMarks;

    private List<OptionResponse> options;

    public QuestionResponse() {
    }
}
