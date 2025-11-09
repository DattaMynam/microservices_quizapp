package com.datta.quiz_service.model;

public class UserResponse {

	private Integer id;
	private String response;

	public UserResponse() {
	}// Required for deserialization

	public UserResponse(Integer id, String response) {
		this.id = id;
		this.response = response;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getResponse() {
		return response;
	}

	public void setResponse(String response) {
		this.response = response;
	}

}
