package com.eronalves.apisecurityinaction.bearer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;

public class BearerTokenTest {

	private TokenValidator validator = new TokenValidator();

	@Test
	void basicValidationTest() {
		var inMemoryTokenStore = Map.of("abc123", new User("user123", Instant.MAX), "credentials",
				new User("credentials", Instant.MAX));

		User validated = validator.validate("Bearer abc123", inMemoryTokenStore);

		assertNotNull(validated);
		assertEquals("user123", validated.id());

		User validated2 = validator.validate("Bearer invalid", inMemoryTokenStore);
		assertNull(validated2);

		User validated3 = validator.validate("Basic credentials", inMemoryTokenStore);
		assertNull(validated3);
	}

	Instant toInstant(LocalDateTime ldt) {
		return ldt.atZone(ZoneOffset.systemDefault()).toInstant();
	}

	@Test
	void tokenExpirationAndCleanupTest() {
		LocalDateTime now = LocalDateTime.now();
		final Map<String, User> inMemoryTokenStore = new HashMap<>();
		inMemoryTokenStore.put("expired123", new User("user123", toInstant(now.minusMinutes(5L))));
		inMemoryTokenStore.put("valid456", new User("user456", toInstant(now.plusMinutes(5L))));

		User expired = validator.validate("Bearer expired123", inMemoryTokenStore);
		assertNull(expired);
		assertFalse(inMemoryTokenStore.containsKey("expired123"));

		User validate = validator.validate("Bearer valid456", inMemoryTokenStore);
		assertNotNull(validate);
		assertEquals("user456", validate.id());
	}
	
	@Test
	void realWorldScenarioTest() {
		
	}

}
