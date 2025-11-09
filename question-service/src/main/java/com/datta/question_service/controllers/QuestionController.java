package com.datta.question_service.controllers;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.datta.question_service.exception.GlobalExceptionHandler;
import com.datta.question_service.model.Question;
import com.datta.question_service.model.QuestionWrapper;
import com.datta.question_service.model.UserResponse;
import com.datta.question_service.service.QuestionService;
import com.datta.question_service.service.QuestionServiceImpl;

@RestController
@RequestMapping("question")
public class QuestionController {

    private final GlobalExceptionHandler globalExceptionHandler;

	private static final Logger logger = LoggerFactory.getLogger(QuestionController.class);

	private final Environment environment;

	private final QuestionService questionService;

	// Constructor injection (best practice)
	public QuestionController(QuestionServiceImpl questionService, Environment environment, GlobalExceptionHandler globalExceptionHandler) {
		this.questionService = questionService;
		this.environment = environment;
		this.globalExceptionHandler = globalExceptionHandler;
	}

	// Get all questions 
	@GetMapping
	public ResponseEntity<List<QuestionWrapper>> getAllQuestions() {
		logger.info("--> Fetching all questions...");
		List<QuestionWrapper> questions = questionService.getAllQuestions();
		return questions.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(questions);
	}

	// Get questions by language
	@GetMapping("/language/{language}")
	public ResponseEntity<List<QuestionWrapper>> getQuestionsByLanguage(@PathVariable String language) {
		logger.info("--> Fetching questions for language: {}", language);
		List<QuestionWrapper> questions = questionService.getQuestionsByLanguage(language);
		if (questions.isEmpty()) {
			logger.warn("--> No questions found for language: {}", language);
			throw new IllegalArgumentException("No questions found for language: " + language);
		}
		return ResponseEntity.ok(questions);
	}

	// Add new question 
	@PostMapping
	public ResponseEntity<Question> addQuestion(@RequestBody Question question) {
		logger.info("--> Adding new question: {}", question.getTitle());
		Question created = questionService.addQuestion(question);
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}
	
	//add multiple questions
	@PostMapping("multiple")
	public ResponseEntity<List<Question>> addQuestion(@RequestBody List<Question> questions) {
		logger.info("--> Adding {} no of questions",questions.size());
		List<Question> created = questionService.addQuestions(questions);
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}

	// Update question 
	@PutMapping("/{id}")
	public ResponseEntity<Question> updateQuestion(@PathVariable Integer id, @RequestBody Question updates) {
		logger.info("--> Updating question with ID: {}", id);
		Question updated = questionService.updateQuestion(id, updates);
		return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
	}

	// Delete question
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteQuestion(@PathVariable Integer id) {
		logger.info("--> Deleting question with ID: {}", id);
		boolean deleted = questionService.deleteById(id);
		if (deleted)
			logger.info("--> Question deleted successfully with ID: {}", id);
		else
			logger.warn("--> Question with ID {} not found for deletion.", id);
		return deleted ? ResponseEntity.ok("Deleted") : ResponseEntity.notFound().build();
	}

	// Generate random question IDs for quiz
	@GetMapping("/generate")
	public ResponseEntity<List<Integer>> generateQuiz(@RequestParam String language, @RequestParam Integer numQ) {
		logger.info("--> Generating {} random questions for language: {}", numQ, language);
		List<Integer> ids = questionService.generateQuestionIdsForQuiz(language, numQ);
		if (ids.isEmpty() || ids.size()<numQ) {
			logger.warn("--> Not enough questions available to generate quiz for {}", language);
			return ResponseEntity.badRequest().build();
		}
		return ResponseEntity.ok(ids);
	}

	// Get specific questions by ID list (for quiz-service)
	@PostMapping("/fetch")
	public ResponseEntity<List<QuestionWrapper>> getQuestionsByIds(@RequestBody List<Integer> ids) {
		System.out.println("--> Running on port: " + environment.getProperty("local.server.port"));
		logger.info("--> Fetching questions by IDs: {}", ids);
		String port = environment.getProperty("local.server.port");
		logger.info("--> Serving request from port: {}", port);
		List<QuestionWrapper> wrappers = questionService.getQuestionsByIds(ids);
		return wrappers.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(wrappers);
	}

	// Calculate user score
	@PostMapping("/score")
	public ResponseEntity<Integer> calculateScore(@RequestBody List<UserResponse> responses) {
		logger.info("--> Calculating score for {} responses", responses.size());
		int score = questionService.calculateScore(responses);
		logger.info("--> Calculated score: {}", score);
		return ResponseEntity.ok(score);
	}

}
