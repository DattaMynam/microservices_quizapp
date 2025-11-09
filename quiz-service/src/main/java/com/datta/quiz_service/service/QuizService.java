package com.datta.quiz_service.service;

import java.util.List;

import com.datta.quiz_service.model.QuestionWrapper;
import com.datta.quiz_service.model.UserResponse;

public interface QuizService {
	
	public String createQuiz(String language, Integer numQ, String title);

	public List<QuestionWrapper> getQuiz(Integer id);

	public Integer calculateScore(Integer id, List<UserResponse> responses);

}
