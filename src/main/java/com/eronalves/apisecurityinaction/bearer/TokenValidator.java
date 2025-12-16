package com.eronalves.apisecurityinaction.bearer;

import java.time.Instant;
import java.util.Map;

public class TokenValidator {

	private static final String BEARER = "Bearer";

	public User validate(String token, Map<String, User> store) {
		String[] splitted = token.split(" ");
		if (!BEARER.equals(splitted[0])) {
			return null;
		}
		
		User user = store.get(splitted[1]);
		if (user == null) {
			return null;
		}
		
		if (Instant.now().isAfter(user.expiredAt())) {
			store.remove(splitted[1]);
			return null;
		}
		
		return user;
	}

}
