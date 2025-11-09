package com.datta.question_service.service;

import java.util.List;

import com.datta.question_service.model.Question;
import com.datta.question_service.model.QuestionWrapper;
import com.datta.question_service.model.UserResponse;

public interface QuestionService {

	// ==========================
	// Core CRUD Operations
	// ==========================

	// Get all questions
	public List<QuestionWrapper> getAllQuestions();

	// Get questions by language
	public List<QuestionWrapper> getQuestionsByLanguage(String language);

	// Add question
	public Question addQuestion(Question question);

	// Add multiple questions
	public List<Question> addQuestions(List<Question> questions);

	// Update question
	public Question updateQuestion(Integer id, Question updates);

	// Delete question
	public boolean deleteById(Integer id);

	// ==========================
	// Quiz-related Operations
	// ==========================

	// Generate random question IDs for quiz
	public List<Integer> generateQuestionIdsForQuiz(String language, int numQ);

	// Get questions by list of IDs
	public List<QuestionWrapper> getQuestionsByIds(List<Integer> ids);

	// Calculate user score
	public int calculateScore(List<UserResponse> responses);

}
