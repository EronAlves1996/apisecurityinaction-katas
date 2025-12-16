package com.eronalves.apisecurityinaction.http;

public record Request(Method method, String origin, String uri) {
	
	public Request(Method method, String origin) {
		this(method, origin, null);
	}

}
