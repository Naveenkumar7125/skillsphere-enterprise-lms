package com.skillsphere.examination.service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

import org.springframework.stereotype.Service;

import com.skillsphere.auth.entity.Student;
import com.skillsphere.auth.repository.StudentRepository;
import com.skillsphere.examination.dto.ExamAttemptRequest;
import com.skillsphere.examination.dto.ExamAttemptResponse;
import com.skillsphere.examination.entity.Exam;
import com.skillsphere.examination.entity.ExamAttempt;
import com.skillsphere.examination.enums.ExamAttemptStatus;
import com.skillsphere.examination.repository.ExamAttemptRepository;
import com.skillsphere.examination.repository.ExamRepository;
import com.skillsphere.exception.InvalidOperationException;
import com.skillsphere.exception.ResourceNotFoundException;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ExamAttemptServiceImpl implements ExamAttemptService{
	
	private final ExamEvaluationService examEvaluationService;
	
	  private final ExamAttemptRepository examAttemptRepository;
	    private final ExamRepository examRepository;
	    private final StudentRepository studentRepository;

	    @Override
	    public ExamAttemptResponse startAttempt(ExamAttemptRequest request) {
	    	Exam exam = examRepository.findById(request.getExamId())
	                .orElseThrow(() ->
	                        new ResourceNotFoundException(
	                                "Exam not found with ID: " + request.getExamId()
	                        )
	                );

	        Student student = studentRepository.findById(request.getStudentId())
	                .orElseThrow(() ->
	                        new ResourceNotFoundException(
	                                "Student not found with ID: " + request.getStudentId()
	                        )
	                );

	        LocalDateTime now = LocalDateTime.now();

	        if (now.isBefore(exam.getStartDateTime())) {
	            throw new InvalidOperationException(
	                    "Exam has not started yet"
	            );
	        }

	        if (now.isAfter(exam.getEndDateTime())) {
	            throw new InvalidOperationException(
	                    "Exam has already ended"
	            );
	        }

	        long existingAttempts = examAttemptRepository
	                .countByExam_IdAndStudent_Id(
	                        exam.getId(),
	                        student.getId()
	                );

	        if (existingAttempts >= exam.getAttemptsAllowed()) {
	            throw new InvalidOperationException(
	                    "Maximum exam attempts reached"
	            );
	        }

	        ExamAttempt attempt = new ExamAttempt();

	        attempt.setExam(exam);
	        attempt.setStudent(student);
	        attempt.setAttemptNumber((int) existingAttempts + 1);
	        attempt.setStartedAt(now);
	        attempt.setStatus(ExamAttemptStatus.IN_PROGRESS);

	        ExamAttempt savedAttempt = examAttemptRepository.save(attempt);

	        return mapToAttemptResponse(savedAttempt);
	    
	    }

	    @Override
	    public ExamAttemptResponse getAttemptById(Long attemptId) {
	    	ExamAttempt attempt = examAttemptRepository.findById(attemptId)
	                .orElseThrow(() ->
	                        new ResourceNotFoundException(
	                                "Exam attempt not found with ID: " + attemptId
	                        )
	                );

	        if (attempt.getStatus() == ExamAttemptStatus.IN_PROGRESS) {

	            LocalDateTime expiresAt = attempt.getStartedAt()
	                    .plusMinutes(attempt.getExam().getDurationMinutes());

	            LocalDateTime now = LocalDateTime.now();

	            if (!now.isBefore(expiresAt)) {

	                attempt.setStatus(ExamAttemptStatus.AUTO_SUBMITTED);
	                attempt.setSubmittedAt(now);

	                ExamAttempt savedAttempt = examAttemptRepository.save(attempt);

	                examEvaluationService.evaluateAttempt(savedAttempt.getId());
	            }
	        }

	        return mapToAttemptResponse(attempt);
	    }

	    
	    
	    @Override
	    public ExamAttemptResponse submitAttempt(Long attemptId) {
	    	ExamAttempt attempt = examAttemptRepository.findById(attemptId)
	                .orElseThrow(() ->
	                        new ResourceNotFoundException(
	                                "Exam attempt not found with ID: " + attemptId
	                        )
	                );

	        if (attempt.getStatus() != ExamAttemptStatus.IN_PROGRESS) {
	            throw new InvalidOperationException(
	                    "Exam attempt is not in progress"
	            );
	        }

	        LocalDateTime now = LocalDateTime.now();

	        LocalDateTime expiresAt = attempt.getStartedAt()
	                .plusMinutes(attempt.getExam().getDurationMinutes());

	        if (!now.isBefore(expiresAt)) {
	            attempt.setStatus(ExamAttemptStatus.AUTO_SUBMITTED);
	        } else {
	            attempt.setStatus(ExamAttemptStatus.SUBMITTED);
	        }
	        attempt.setSubmittedAt(now);

	        ExamAttempt savedAttempt = examAttemptRepository.save(attempt);

           examEvaluationService.evaluateAttempt(savedAttempt.getId());

	        return mapToAttemptResponse(savedAttempt);	
	    }
	    private ExamAttemptResponse mapToAttemptResponse(ExamAttempt attempt) {

	        ExamAttemptResponse response = new ExamAttemptResponse();

	        response.setId(attempt.getId());
	        response.setExamId(attempt.getExam().getId());
	        response.setStudentId(attempt.getStudent().getId());
	        response.setAttemptNumber(attempt.getAttemptNumber());
	        response.setStatus(attempt.getStatus());
	        response.setStartedAt(attempt.getStartedAt());
	        response.setSubmittedAt(attempt.getSubmittedAt());

	        LocalDateTime expiresAt = attempt.getStartedAt()
	                .plusMinutes(attempt.getExam().getDurationMinutes());

	        response.setExpiresAt(expiresAt);

	        long remainingSeconds = Math.max(
	                0,
	                ChronoUnit.SECONDS.between(
	                        LocalDateTime.now(),
	                        expiresAt
	                )
	        );

	        response.setRemainingSeconds((int) remainingSeconds);

	        return response;
	    }

}
