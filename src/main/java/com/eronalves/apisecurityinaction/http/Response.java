package com.eronalves.apisecurityinaction.http;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public record Response(Map<String, List<String>> headers, List<String> data) {
	
	public Response(Map<String, List<String>> headers) {
		this(headers, new ArrayList<>());
	}

}
