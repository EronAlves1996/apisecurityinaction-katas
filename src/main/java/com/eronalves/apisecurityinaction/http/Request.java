package com.eronalves.apisecurityinaction.http;

public record Request(String method, String origin, String uri) {
	
	public Request(String method, String origin) {
		this(method, origin, null);
	}

}
