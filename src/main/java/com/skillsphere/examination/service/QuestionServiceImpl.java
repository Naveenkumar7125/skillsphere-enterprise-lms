package com.skillsphere.examination.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.skillsphere.examination.dto.CreateQuestionRequest;
import com.skillsphere.examination.dto.OptionRequest;
import com.skillsphere.examination.dto.OptionResponse;
import com.skillsphere.examination.dto.QuestionResponse;
import com.skillsphere.examination.entity.Exam;
import com.skillsphere.examination.entity.Option;
import com.skillsphere.examination.entity.Question;
import com.skillsphere.examination.repository.ExamRepository;
import com.skillsphere.examination.repository.OptionRepository;
import com.skillsphere.examination.repository.QuestionRepository;
import com.skillsphere.exception.InvalidOperationException;
import com.skillsphere.exception.ResourceNotFoundException;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class QuestionServiceImpl implements QuestionService {

    private final QuestionRepository questionRepository;
    private final OptionRepository optionRepository;
    private final ExamRepository examRepository;

    @Override
    public QuestionResponse createQuestion(CreateQuestionRequest request) {

        Exam exam = examRepository.findById(request.getExamId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Exam not found with ID: " + request.getExamId()
                        )
                );

        validateOptions(request.getOptions());

        Question question = new Question();

        question.setExam(exam);
        question.setQuestionText(request.getQuestionText());
        question.setQuestionType("MCQ");
        question.setMarks(request.getMarks());
        question.setNegativeMarks(request.getNegativeMarks());

        Question savedQuestion = questionRepository.save(question);

        List<Option> savedOptions = new ArrayList<>();

        for (OptionRequest optionRequest : request.getOptions()) {

            Option option = new Option();

            option.setQuestion(savedQuestion);
            option.setOptionText(optionRequest.getOptionText());
            option.setIsCorrect(optionRequest.getIsCorrect());

            savedOptions.add(optionRepository.save(option));
        }

        return mapToQuestionResponse(savedQuestion, savedOptions);
    }

    @Override
    @Transactional(readOnly = true)
    public QuestionResponse getQuestionById(Long questionId) {

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Question not found with ID: " + questionId
                        )
                );

        List<Option> options = getOptionsForQuestion(questionId);

        return mapToQuestionResponse(question, options);
    }

    @Override
    @Transactional(readOnly = true)
    public List<QuestionResponse> getQuestionsByExam(Long examId) {

        examRepository.findById(examId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Exam not found with ID: " + examId
                        )
                );

        List<Question> questions = questionRepository.findByExam_Id(examId);

        return questions.stream()
                .map(question ->
                        mapToQuestionResponse(
                                question,
                                getOptionsForQuestion(question.getId())
                        )
                )
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<QuestionResponse> getAllQuestions() {

        return questionRepository.findAll()
                .stream()
                .map(question ->
                        mapToQuestionResponse(
                                question,
                                getOptionsForQuestion(question.getId())
                        )
                )
                .toList();
    }

    @Override
    public QuestionResponse updateQuestion(
            Long questionId,
            CreateQuestionRequest request) {

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Question not found with ID: " + questionId
                        )
                );

        Exam exam = examRepository.findById(request.getExamId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Exam not found with ID: " + request.getExamId()
                        )
                );

        validateOptions(request.getOptions());

        question.setExam(exam);
        question.setQuestionText(request.getQuestionText());
        question.setQuestionType("MCQ");
        question.setMarks(request.getMarks());
        question.setNegativeMarks(request.getNegativeMarks());

        Question updatedQuestion = questionRepository.save(question);

        /*
         * Replace existing options with the new option set.
         *
         * We do this using the repositories currently available
         * in your project, without changing any entity.
         */
        List<Option> existingOptions = getOptionsForQuestion(questionId);

        optionRepository.deleteAll(existingOptions);

        List<Option> updatedOptions = new ArrayList<>();

        for (OptionRequest optionRequest : request.getOptions()) {

            Option option = new Option();

            option.setQuestion(updatedQuestion);
            option.setOptionText(optionRequest.getOptionText());
            option.setIsCorrect(optionRequest.getIsCorrect());

            updatedOptions.add(optionRepository.save(option));
        }

        return mapToQuestionResponse(updatedQuestion, updatedOptions);
    }

    @Override
    public void deleteQuestion(Long questionId) {

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Question not found with ID: " + questionId
                        )
                );

        List<Option> existingOptions = getOptionsForQuestion(questionId);

        /*
         * Options reference Question, so delete the child records first.
         */
        optionRepository.deleteAll(existingOptions);

        questionRepository.delete(question);
    }

    private void validateOptions(List<OptionRequest> options) {

        if (options == null || options.size() < 2) {
            throw new InvalidOperationException(
                    "At least two options are required"
            );
        }

        long correctOptionCount = options.stream()
                .filter(option ->
                        Boolean.TRUE.equals(option.getIsCorrect())
                )
                .count();

        if (correctOptionCount != 1) {
            throw new InvalidOperationException(
                    "Exactly one option must be marked as correct"
            );
        }
    }

    private List<Option> getOptionsForQuestion(Long questionId) {
        return optionRepository.findByQuestion_Id(questionId);
    }

    private QuestionResponse mapToQuestionResponse(
            Question question,
            List<Option> options) {

        QuestionResponse response = new QuestionResponse();

        response.setId(question.getId());
        response.setExamId(question.getExam().getId());
        response.setQuestionText(question.getQuestionText());
        response.setMarks(question.getMarks());
        response.setNegativeMarks(question.getNegativeMarks());

        List<OptionResponse> optionResponses = options.stream()
                .map(this::mapToOptionResponse)
                .toList();

        response.setOptions(optionResponses);

        return response;
    }

    private OptionResponse mapToOptionResponse(Option option) {

        OptionResponse response = new OptionResponse();

        response.setId(option.getId());
        response.setOptionText(option.getOptionText());

        /*
         * IMPORTANT:
         * isCorrect is intentionally NOT copied here.
         */
        return response;
    }
}