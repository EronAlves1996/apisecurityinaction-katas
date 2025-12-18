package com.eronalves.apisecurityinaction.http;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.eronalves.apisecurityinaction.bearer.User;

public class Response {

	private Map<String, List<String>> headers = new HashMap<>();
	private List<String> data = new ArrayList<>();
	private User userContext;
	private int code;

	public Response() {
	}

	public Response(Map<String, List<String>> headers) {
		this.headers = headers;
	}

	public Map<String, List<String>> getHeaders() {
		return headers;
	}

	public void setHeaders(Map<String, List<String>> headers) {
		this.headers = headers;
	}

	public List<String> getData() {
		return data;
	}

	public void setData(List<String> data) {
		this.data = data;
	}

	public User getUserContext() {
		return userContext;
	}

	public void setUserContext(User userContext) {
		this.userContext = userContext;
	}

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

}
