package com.datta.quiz_service.model;

import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="QUIZ")
public class Quiz {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "quiz_seq")
	@SequenceGenerator(name = "quiz_seq", sequenceName = "quiz_sequence", allocationSize = 1)
	// in db it will auto-create
//  CREATE SEQUENCE quiz_seq
//	START WITH 1
//	INCREMENT BY 1
//	NOCACHE
//	NOCYCLE;
	private Integer id;
	@Column(nullable = false, unique=true)
	private String title;

	@ElementCollection(fetch = FetchType.EAGER)
	@CollectionTable(name = "QUESTION_IDS")
	@Column(name="question_ids")
	private List<Integer> questionIds;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public List<Integer> getQuestionIds() {
		return questionIds;
	}

	public void setQuestionIds(List<Integer> questionIds) {
		this.questionIds = questionIds;
	}

	@Override
	public String toString() {
		return "Quiz [id=" + id + ", title=" + title + ", questionIds=" + questionIds + "]";
	}

}
