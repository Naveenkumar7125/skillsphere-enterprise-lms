package com.skillsphere.examination.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.skillsphere.examination.dto.ExamResultResponse;
import com.skillsphere.examination.entity.ExamAttempt;
import com.skillsphere.examination.entity.ExamResult;
import com.skillsphere.examination.entity.Question;
import com.skillsphere.examination.repository.AnswerRepository;
import com.skillsphere.examination.repository.ExamAttemptRepository;
import com.skillsphere.examination.repository.ExamResultRepository;
import com.skillsphere.examination.repository.QuestionRepository;
import com.skillsphere.exception.InvalidOperationException;
import com.skillsphere.exception.ResourceNotFoundException;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ExamEvaluationServiceImpl implements ExamEvaluationService {
	
	private final ExamAttemptRepository examAttemptRepository;
	private final AnswerRepository answerRepository;
	private final ExamResultRepository examResultRepository;
	private final QuestionRepository questionRepository;
	
	

	    @Override
	    public ExamResultResponse evaluateAttempt(Long attemptId) {
	    	 ExamAttempt attempt = examAttemptRepository.findById(attemptId)
	    	            .orElseThrow(() ->
	    	                    new ResourceNotFoundException(
	    	                            "Exam attempt not found with ID: " + attemptId
	    	                    )
	    	            );

	    	    if (attempt.getStatus() != com.skillsphere.examination.enums.ExamAttemptStatus.SUBMITTED
	    	            && attempt.getStatus() != com.skillsphere.examination.enums.ExamAttemptStatus.AUTO_SUBMITTED) {

	    	        throw new InvalidOperationException(
	    	                "Attempt must be submitted before evaluation"
	    	        );
	    	    }

	    	    ExamResult existingResult = examResultRepository
	    	            .findByAttempt_Id(attemptId)
	    	            .orElse(null);

	    	    if (existingResult != null) {
	    	        return mapToResultResponse(existingResult);
	    	    }

	    	    List<Question> questions =
	    	            questionRepository.findByExam_Id(attempt.getExam().getId());
                
	    	    
	    	    var answers = answerRepository.findByAttempt_Id(attemptId);

	    	    java.math.BigDecimal obtainedMarks = java.math.BigDecimal.ZERO;

	    	    int correctAnswers = 0;
	    	    int wrongAnswers = 0;

	    	    for (var answer : answers) {

	    	        if (answer.getSelectedOption() == null) {
	    	            continue;
	    	        }

	    	        if (Boolean.TRUE.equals(answer.getSelectedOption().getIsCorrect())) {

	    	            obtainedMarks = obtainedMarks.add(
	    	                    answer.getQuestion().getMarks()
	    	            );

	    	            answer.setMarksAwarded(
	    	                    answer.getQuestion().getMarks()
	    	            );

	    	            correctAnswers++;

	    	        } else {

	    	            obtainedMarks = obtainedMarks.subtract(
	    	                    answer.getQuestion().getNegativeMarks()
	    	            );

	    	            answer.setMarksAwarded(
	    	                    answer.getQuestion()
	    	                            .getNegativeMarks()
	    	                            .negate()
	    	            );

	    	            wrongAnswers++;
	    	        }
	    	    }

	    	    int unansweredQuestions = questions.size() - answers.size();

	    	    if (obtainedMarks.compareTo(java.math.BigDecimal.ZERO) < 0) {
	    	        obtainedMarks = java.math.BigDecimal.ZERO;
	    	    }

	    	    java.math.BigDecimal totalMarks = attempt.getExam().getMaximumMarks();

	    	    java.math.BigDecimal passingMarks = attempt.getExam().getPassingMarks();

	    	    boolean passed = obtainedMarks.compareTo(passingMarks) >= 0;

	    	    ExamResult result = new ExamResult();

	    	    result.setAttempt(attempt);
	    	    result.setTotalMarks(totalMarks);
	    	    result.setMarksObtained(obtainedMarks);
	    	    result.setPassed(passed);
	    	    result.setGeneratedAt(java.time.LocalDateTime.now());

	    	    ExamResult savedResult = examResultRepository.save(result);

	    	    attempt.setScore(obtainedMarks);
	    	    examAttemptRepository.save(attempt);

	    	    answerRepository.saveAll(answers);

	    	    return mapToResultResponse(
	    	            savedResult,
	    	            correctAnswers,
	    	            wrongAnswers,
	    	            unansweredQuestions
	    	    );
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
	                && result.getTotalMarks().compareTo(java.math.BigDecimal.ZERO) > 0) {

	            java.math.BigDecimal percentage = result.getMarksObtained()
	                    .divide(
	                            result.getTotalMarks(),
	                            4,
	                            java.math.RoundingMode.HALF_UP
	                    )
	                    .multiply(java.math.BigDecimal.valueOf(100));

	            response.setPercentage(percentage);
	        }
	        return response;
	    }
	    private ExamResultResponse mapToResultResponse(
	            ExamResult result,
	            int correctAnswers,
	            int wrongAnswers,
	            int unansweredQuestions) {

	        ExamResultResponse response = mapToResultResponse(result);

	        response.setCorrectAnswers(correctAnswers);
	        response.setWrongAnswers(wrongAnswers);
	        response.setUnansweredQuestions(unansweredQuestions);

	        return response;
	    }

}
