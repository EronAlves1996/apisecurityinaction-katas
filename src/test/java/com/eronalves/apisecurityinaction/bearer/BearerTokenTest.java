package com.eronalves.apisecurityinaction.bearer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.Map;

import org.junit.jupiter.api.Test;

public class BearerTokenTest {
	
	private TokenValidator validator = new TokenValidator();
	
	@Test
	void basicValidationTest() {
		var inMemoryTokenStore = Map.of("abc123", new User("user123"),
				"credentials", new User("credentials"));
		
		User validated = validator.validate("Bearer abc123", inMemoryTokenStore);
		
		assertNotNull(validated);
		assertEquals("user123", validated.id());
		
		User validated2 = validator.validate("Bearer invalid", inMemoryTokenStore);
		assertNull(validated2);
		
		User validated3 = validator.validate("Basic credentials", inMemoryTokenStore);
		assertNull(validated3);
	}

}
