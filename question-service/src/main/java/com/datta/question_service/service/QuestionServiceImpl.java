package com.datta.question_service.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.datta.question_service.model.Question;
import com.datta.question_service.model.QuestionWrapper;
import com.datta.question_service.model.UserResponse;
import com.datta.question_service.repository.QuestionRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class QuestionServiceImpl implements QuestionService {

	private final QuestionRepository questionRepo;

	public QuestionServiceImpl(QuestionRepository questionRepo) {
		this.questionRepo = questionRepo;
	}

//  Utility — map entity list to DTO list
	private List<QuestionWrapper> mapToWrappers(List<Question> questions) {
		List<QuestionWrapper> wrappers = new ArrayList<>();
		for (Question q : questions) {
			wrappers.add(new QuestionWrapper(q.getId(), q.getTitle(), q.getOption1(), q.getOption2(), q.getOption3(),
					q.getOption4()));
		}
		return wrappers;
	}

	// ==========================
	// Core CRUD Operations
	// ==========================

	// Get all questions
	public List<QuestionWrapper> getAllQuestions() {
		List<Question> questions = questionRepo.findAll();
		return mapToWrappers(questions);
	}

	// Get questions by language
	public List<QuestionWrapper> getQuestionsByLanguage(String language) {
		List<Question> questions = questionRepo.findByLanguageIgnoreCase(language);
		return mapToWrappers(questions);
	}

	// Add question
	public Question addQuestion(Question question) {
		return questionRepo.save(question);
	}

	// Add multiple questions
	public List<Question> addQuestions(List<Question> questions) {
		return questionRepo.saveAll(questions);
	}

	// Update question
	public Question updateQuestion(Integer id, Question updates) {
		return questionRepo.findById(id).map(existing -> {
			 // Block ID change
	        if (updates.getId() != null && !updates.getId().equals(id)) {
	            throw new IllegalArgumentException("Changing ID is not allowed.");
	        }
			if (updates.getTitle() != null)
				existing.setTitle(updates.getTitle());
			if (updates.getOption1() != null)
				existing.setOption1(updates.getOption1());
			if (updates.getOption2() != null)
				existing.setOption2(updates.getOption2());
			if (updates.getOption3() != null)
				existing.setOption3(updates.getOption3());
			if (updates.getOption4() != null)
				existing.setOption4(updates.getOption4());
			if (updates.getRightOption() != null)
				existing.setRightOption(updates.getRightOption());
			if (updates.getDifficultyLevel() != null)
				existing.setDifficultyLevel(updates.getDifficultyLevel());
			if (updates.getLanguage() != null)
				existing.setLanguage(updates.getLanguage());
			return questionRepo.save(existing);
		}).orElseThrow(() -> new RuntimeException("Question not found with id : "+id));
	}

	// Delete question
	public boolean deleteById(Integer id) {
		if (questionRepo.existsById(id)) {
			questionRepo.deleteById(id);
			return true;
		}
		return false;
	}

	// ==========================
	// Quiz-related Operations
	// ==========================

	// Generate random question IDs for quiz
	public List<Integer> generateQuestionIdsForQuiz(String language, int numQ) {
		List<Integer> ids = questionRepo.getRandomQuestionIds(language, numQ);
		return ids == null ? new ArrayList<>() : ids;
	}

	// Get questions by list of IDs
	public List<QuestionWrapper> getQuestionsByIds(List<Integer> ids) {
		List<QuestionWrapper> wrappers = new ArrayList<>();
		questionRepo.findAllById(ids).forEach(q -> wrappers.add(new QuestionWrapper(q.getId(), q.getTitle(),
				q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4())));
		return wrappers;
	}

	// Calculate user score
	public int calculateScore(List<UserResponse> responses) {
		int score = 0;
		// Simpler safe version (no sync needed):
		for (UserResponse r : responses) {
			Question q = questionRepo.findById(r.getId()).orElse(null);
			if (q != null && q.getRightOption().equalsIgnoreCase(r.getResponse())) {
				score++;
			}
		}
		return score;
	}
}
