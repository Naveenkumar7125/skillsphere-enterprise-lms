package com.skillsphere.examination.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.skillsphere.exception.ResourceNotFoundException;
import com.skillsphere.examination.dto.ExamResultResponse;
import com.skillsphere.examination.entity.ExamResult;
import com.skillsphere.examination.repository.ExamResultRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ExamResultServiceImpl implements ExamResultService {

    private final ExamResultRepository examResultRepository;

    @Override
    @Transactional(readOnly = true)
    public ExamResultResponse getResultByAttemptId(Long attemptId) {

        ExamResult result = examResultRepository
                .findByAttempt_Id(attemptId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Exam result not found for attempt ID: " + attemptId
                        )
                );

        return mapToResultResponse(result);
    }

    private ExamResultResponse mapToResultResponse(ExamResult result) {

        ExamResultResponse response = new ExamResultResponse();

        response.setId(result.getId());
        response.setAttemptId(result.getAttempt().getId());
        response.setExamId(result.getAttempt().getExam().getId());
        response.setStudentId(result.getAttempt().getStudent().getId());

        response.setTotalMarks(result.getTotalMarks());
        response.setObtainedMarks(result.getMarksObtained());
        response.setPassingMarks(
                result.getAttempt().getExam().getPassingMarks()
        );

        response.setPassed(result.getPassed());
        response.setEvaluatedAt(result.getGeneratedAt());

        if (result.getTotalMarks() != null
                && result.getTotalMarks()
                        .compareTo(java.math.BigDecimal.ZERO) > 0) {

            java.math.BigDecimal percentage =
                    result.getMarksObtained()
                            .divide(
                                    result.getTotalMarks(),
                                    4,
                                    java.math.RoundingMode.HALF_UP
                            )
                            .multiply(
                                    java.math.BigDecimal.valueOf(100)
                            );

            response.setPercentage(percentage);
        }

        return response;
    }
}