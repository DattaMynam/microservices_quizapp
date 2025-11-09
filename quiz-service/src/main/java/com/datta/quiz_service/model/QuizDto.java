package com.datta.quiz_service.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class QuizDto {
	
	@NotBlank(message = "Language is required")
	private String language;

	@NotNull
	@Min(value = 1, message = "Number of questions must be at least 1")
	private Integer numQ;

	@NotBlank(message = "Title is required")
	private String title;

	public QuizDto() {
	}

	public QuizDto(String language,Integer numQ,String title) {
		this.language = language;
		this.numQ = numQ;
		this.title = title;
	}

	@Override
	public String toString() {
		return "QuizDto [language=" + language + ", numQ=" + numQ + ", title=" + title + "]";
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public Integer getNumQ() {
		return numQ;
	}

	public void setNumQ(Integer numQ) {
		this.numQ = numQ;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

}
