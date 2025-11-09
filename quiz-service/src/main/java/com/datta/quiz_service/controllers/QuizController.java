package com.datta.quiz_service.controllers;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.datta.quiz_service.model.QuestionWrapper;
import com.datta.quiz_service.model.QuizDto;
import com.datta.quiz_service.model.UserResponse;
import com.datta.quiz_service.service.QuizService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("quiz")
public class QuizController {

	private final QuizService quizService;

	private static final Logger logger = LoggerFactory.getLogger(QuizController.class);

	public QuizController(QuizService quizService) {
		this.quizService = quizService;
	}

	@PostMapping
	public ResponseEntity<String> createQuiz(@Valid @RequestBody QuizDto quizDto) {
		String created = quizService.createQuiz(quizDto.getLanguage(), quizDto.getNumQ(), quizDto.getTitle());
		return new ResponseEntity<>(created, HttpStatus.CREATED);
	}

	@GetMapping("/get/{id}")
	public ResponseEntity<List<QuestionWrapper>> getQuiz(@PathVariable Integer id) {
		logger.info("--> Quiz is preparing for you with id {}", id);
		return new ResponseEntity<>(quizService.getQuiz(id), HttpStatus.OK);
	}

	@PostMapping("submit/{id}")
	public ResponseEntity<Integer> calculateScore(@PathVariable Integer id, @RequestBody List<UserResponse> responses ) {
		return new ResponseEntity<>(quizService.calculateScore(id, responses), HttpStatus.OK);
	}

}
