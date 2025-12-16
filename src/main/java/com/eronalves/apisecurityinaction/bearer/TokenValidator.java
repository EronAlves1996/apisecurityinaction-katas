package com.eronalves.apisecurityinaction.bearer;

import java.util.Map;

public class TokenValidator {

	private static final String BEARER = "Bearer";

	public User validate(String token, Map<String, User> store) {
		String[] splitted = token.split(" ");
		if (!BEARER.equals(splitted[0])) {
			return null;
		}
		return store.get(splitted[1]);
	}

}
