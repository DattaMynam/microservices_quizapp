package com.datta.quiz_service;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.datta.quiz_service.model.QuestionWrapper;
import com.datta.quiz_service.model.UserResponse;

@FeignClient("QUESTION-SERVICE")
public interface QuizInterface {
	
	
	// createquiz
		@GetMapping("question/generate")
		public ResponseEntity<List<Integer>> generateQuestionIdsForQuiz(@RequestParam String language, @RequestParam Integer numQ);
		
		// getQuestions{ids}
		@PostMapping("question/fetch")
		public ResponseEntity<List<QuestionWrapper>> getQuestionsByIds(@RequestBody List<Integer> ids);

		// getscore
		@PostMapping("question/score")
		public ResponseEntity<Integer> calculateScore(@RequestBody List<UserResponse> responses);

}
