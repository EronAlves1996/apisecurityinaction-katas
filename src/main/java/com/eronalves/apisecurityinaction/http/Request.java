package com.eronalves.apisecurityinaction.http;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public record Request(Method method, String origin, String uri, Map<String, List<String>> headers) {

	public Request(Method method, String origin, String uri) {
		this(method, origin, uri, Collections.emptyMap());
	}

	public Request(Method method, String origin) {
		this(method, origin, null);
	}

}
