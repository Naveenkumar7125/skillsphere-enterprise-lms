package com.skillsphere.examination.service;

import org.springframework.stereotype.Service;

import com.skillsphere.examination.dto.SubmitAnswerRequest;
import com.skillsphere.examination.entity.Answer;
import com.skillsphere.examination.entity.ExamAttempt;
import com.skillsphere.examination.entity.Option;
import com.skillsphere.examination.entity.Question;
import com.skillsphere.examination.repository.AnswerRepository;
import com.skillsphere.examination.repository.ExamAttemptRepository;
import com.skillsphere.examination.repository.OptionRepository;
import com.skillsphere.examination.repository.QuestionRepository;
import com.skillsphere.exception.InvalidOperationException;
import com.skillsphere.exception.ResourceNotFoundException;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AnswerServiceImpl implements AnswerService{
	
	  private final AnswerRepository answerRepository;
	    private final ExamAttemptRepository examAttemptRepository;
	    private final QuestionRepository questionRepository;
	    private final OptionRepository optionRepository;

	    @Override
	    public void submitAnswer(Long attemptId, SubmitAnswerRequest request) {
	    	 ExamAttempt attempt = examAttemptRepository.findById(attemptId)
	    	            .orElseThrow(() ->
	    	                    new ResourceNotFoundException(
	    	                            "Exam attempt not found with ID: " + attemptId
	    	                    )
	    	            );

	    	    if (attempt.getStatus() != com.skillsphere.examination.enums.ExamAttemptStatus.IN_PROGRESS) {
	    	        throw new InvalidOperationException(
	    	                "Answers can only be submitted for an in-progress attempt"
	    	        );
	    	    }

	    	    Question question = questionRepository.findById(request.getQuestionId())
	    	            .orElseThrow(() ->
	    	                    new ResourceNotFoundException(
	    	                            "Question not found with ID: " + request.getQuestionId()
	    	                    )
	    	            );

	    	    if (!question.getExam().getId().equals(attempt.getExam().getId())) {
	    	        throw new InvalidOperationException(
	    	                "Question does not belong to this exam"
	    	        );
	    	    }

	    	    Option option = optionRepository.findById(request.getOptionId())
	    	            .orElseThrow(() ->
	    	                    new ResourceNotFoundException(
	    	                            "Option not found with ID: " + request.getOptionId()
	    	                    )
	    	            );

	    	    if (!option.getQuestion().getId().equals(question.getId())) {
	    	        throw new InvalidOperationException(
	    	                "Selected option does not belong to the question"
	    	        );
	    	    }
	    	    answerRepository.findByAttempt_IdAndQuestion_Id(
	    	            attemptId,
	    	            request.getQuestionId()
	    	    ).ifPresent(existingAnswer -> {
	    	        throw new InvalidOperationException(
	    	                "An answer has already been submitted for this question"
	    	        );
	    	    });
	    	    Answer answer = new Answer();

	    	    answer.setAttempt(attempt);
	    	    answer.setQuestion(question);
	    	    answer.setSelectedOption(option);

	    	    answerRepository.save(answer);
	    }

}
