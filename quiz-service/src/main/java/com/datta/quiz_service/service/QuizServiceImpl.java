package com.datta.quiz_service.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.datta.quiz_service.QuizInterface;
import com.datta.quiz_service.model.QuestionWrapper;
import com.datta.quiz_service.model.Quiz;
import com.datta.quiz_service.model.UserResponse;
import com.datta.quiz_service.repository.QuizRepository;

import jakarta.transaction.Transactional;

@Service
public class QuizServiceImpl implements QuizService {

	private final QuizRepository quizRepo;

	private final QuizInterface quizInterface;

	public QuizServiceImpl(QuizInterface quizInterface, QuizRepository quizRepo) {
		this.quizInterface = quizInterface;
		this.quizRepo = quizRepo;
	}
	
	 @Transactional
	    public String createQuiz(String language, Integer numQ, String title) {
		ResponseEntity<List<Integer>> questionIds = quizInterface.generateQuestionIdsForQuiz(language, numQ);
		if (questionIds.getStatusCode() != HttpStatus.OK || questionIds.getBody() == null
				|| questionIds.getBody().isEmpty()) {
			throw new IllegalStateException("Failed to fetch question IDs from Question Service");
		}
		if (questionIds == null || questionIds.getBody().size() < numQ) {
	        throw new IllegalStateException("Not enough questions available for language: " + language);
	    }
		Quiz quiz = new Quiz();
		quiz.setTitle(title);
		quiz.setQuestionIds(questionIds.getBody());
		quizRepo.save(quiz);

		return "Quiz created successfully with ID: " + quiz.getId();
	}

	public List<QuestionWrapper> getQuiz(Integer id) {
		Quiz quiz = quizRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException(" Quiz not found with this id : {}" + id));

		ResponseEntity<List<QuestionWrapper>> questions = quizInterface.getQuestionsByIds(quiz.getQuestionIds());
		if (questions.getBody() == null)
			throw new IllegalStateException("Failed to fetch questions from Question Service");

		return questions.getBody();
	}

	public Integer calculateScore(Integer id, List<UserResponse> responses) {
		if (!quizRepo.existsById(id))
			throw new IllegalArgumentException("Quiz ID " + id + " not found");

		ResponseEntity<Integer> response = quizInterface.calculateScore(responses);
		if (response.getBody() == null)
			throw new IllegalStateException("Failed to calculate score from Question Service");

		return response.getBody();
	}
	
}
