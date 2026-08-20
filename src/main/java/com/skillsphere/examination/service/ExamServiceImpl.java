package com.skillsphere.examination.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.skillsphere.batch.entity.Batch;
import com.skillsphere.batch.repository.BatchRepository;
import com.skillsphere.course.entity.Course;
import com.skillsphere.course.repository.CourseRepository;
import com.skillsphere.examination.dto.CreateExamRequest;
import com.skillsphere.examination.dto.ExamResponse;
import com.skillsphere.examination.entity.Exam;
import com.skillsphere.examination.repository.ExamRepository;
import com.skillsphere.exception.InvalidOperationException;
import com.skillsphere.exception.ResourceNotFoundException;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
@Transactional
public class ExamServiceImpl implements ExamService {
	
	
	    private final ExamRepository examRepository;
	    private final CourseRepository courseRepository;
	    private final BatchRepository batchRepository;

	    @Override
	    public ExamResponse createExam(CreateExamRequest request) {
	    	 if (request.getStartTime().isAfter(request.getEndTime())
	    	            || request.getStartTime().isEqual(request.getEndTime())) {
	    	        throw new InvalidOperationException(
	    	                "Exam start time must be before end time"
	    	        );
	    	    }

	    	    if (request.getPassingMarks().compareTo(request.getTotalMarks()) > 0) {
	    	        throw new InvalidOperationException(
	    	                "Passing marks cannot be greater than total marks"
	    	        );
	    	    }

	    	    Course course = courseRepository.findById(request.getCourseId())
	    	            .orElseThrow(() ->
	    	                    new ResourceNotFoundException(
	    	                            "Course not found with ID: " + request.getCourseId()
	    	                    )
	    	            );

	    	    Batch batch = batchRepository.findById(request.getBatchId())
	    	            .orElseThrow(() ->
	    	                    new ResourceNotFoundException(
	    	                            "Batch not found with ID: " + request.getBatchId()
	    	                    )
	    	            );

	    	    Exam exam = new Exam();

	    	    exam.setTitle(request.getTitle());
	    	    exam.setDescription(request.getDescription());

	    	    exam.setCourse(course);
	    	    exam.setBatch(batch);

	    	    exam.setType(request.getExamType());

	    	    exam.setDurationMinutes(request.getDurationMinutes());

	    	    exam.setMaximumMarks(request.getTotalMarks());
	    	    exam.setPassingMarks(request.getPassingMarks());
	    	    exam.setNegativeMarks(request.getNegativeMark());

	    	    exam.setAttemptsAllowed(request.getAllowedAttempts());

	    	    exam.setStartDateTime(request.getStartTime());
	    	    exam.setEndDateTime(request.getEndTime());

	    	    exam.setStatus("SCHEDULED");

	    	    Exam savedExam = examRepository.save(exam);

	    	    return mapToExamResponse(savedExam); 
	    }

	    @Override
	  
	    public ExamResponse getExamById(Long examId) {
	    	  Exam exam = examRepository.findById(examId)
	    	            .orElseThrow(() ->
	    	                    new ResourceNotFoundException(
	    	                            "Exam not found with ID: " + examId
	    	                    )
	    	            );

	    	    return mapToExamResponse(exam);
	    }

	    @Override
	    public List<ExamResponse> getAllExams() {
	    	  return examRepository.findAll()
	    	            .stream()
	    	            .map(this::mapToExamResponse)
	    	            .toList();
	    }

	    @Override
	    public ExamResponse updateExam(Long examId, CreateExamRequest request) {
	    	  Exam exam = examRepository.findById(examId)
	    	            .orElseThrow(() ->
	    	                    new ResourceNotFoundException(
	    	                            "Exam not found with ID: " + examId
	    	                    )
	    	            );

	    	    if (request.getStartTime().isAfter(request.getEndTime())
	    	            || request.getStartTime().isEqual(request.getEndTime())) {
	    	        throw new InvalidOperationException(
	    	                "Exam start time must be before end time"
	    	        );
	    	    }

	    	    if (request.getPassingMarks().compareTo(request.getTotalMarks()) > 0) {
	    	        throw new InvalidOperationException(
	    	                "Passing marks cannot be greater than total marks"
	    	        );
	    	    }

	    	    Course course = courseRepository.findById(request.getCourseId())
	    	            .orElseThrow(() ->
	    	                    new ResourceNotFoundException(
	    	                            "Course not found with ID: " + request.getCourseId()
	    	                    )
	    	            );

	    	    Batch batch = batchRepository.findById(request.getBatchId())
	    	            .orElseThrow(() ->
	    	                    new ResourceNotFoundException(
	    	                            "Batch not found with ID: " + request.getBatchId()
	    	                    )
	    	            );

	    	    exam.setTitle(request.getTitle());
	    	    exam.setDescription(request.getDescription());
	    	    exam.setCourse(course);
	    	    exam.setBatch(batch);
	    	    exam.setType(request.getExamType());
	    	    exam.setDurationMinutes(request.getDurationMinutes());
	    	    exam.setMaximumMarks(request.getTotalMarks());
	    	    exam.setPassingMarks(request.getPassingMarks());
	    	    exam.setNegativeMarks(request.getNegativeMark());
	    	    exam.setAttemptsAllowed(request.getAllowedAttempts());
	    	    exam.setStartDateTime(request.getStartTime());
	    	    exam.setEndDateTime(request.getEndTime());

	    	    Exam updatedExam = examRepository.save(exam);

	    	    return mapToExamResponse(updatedExam);
	    }

	    @Override
	    public void deleteExam(Long examId) {
	    	

	        Exam exam = examRepository.findById(examId)
	                .orElseThrow(() ->
	                        new ResourceNotFoundException(
	                                "Exam not found with ID: " + examId
	                        )
	                );

	        examRepository.delete(exam);
	    }
	    private ExamResponse mapToExamResponse(Exam exam) {

	        ExamResponse response = new ExamResponse();

	        response.setId(exam.getId());
	        response.setTitle(exam.getTitle());
	        response.setDescription(exam.getDescription());

	        response.setExamType(exam.getType());

	        response.setCourseId(exam.getCourse().getId());
	        response.setBatchId(exam.getBatch().getId());

	        response.setStartTime(exam.getStartDateTime());
	        response.setEndTime(exam.getEndDateTime());

	        response.setDurationMinutes(exam.getDurationMinutes());
	        response.setAllowedAttempts(exam.getAttemptsAllowed());

	        response.setTotalMarks(exam.getMaximumMarks());
	        response.setPassingMarks(exam.getPassingMarks());

	        response.setNegativeMark(exam.getNegativeMarks());

	        return response;
	    }
	}

