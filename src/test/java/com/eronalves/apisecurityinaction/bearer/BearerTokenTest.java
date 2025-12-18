package com.eronalves.apisecurityinaction.bearer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import com.eronalves.apisecurityinaction.cors.CorsExecutor;
import com.eronalves.apisecurityinaction.cors.CorsMiddleware;
import com.eronalves.apisecurityinaction.http.Handler;
import com.eronalves.apisecurityinaction.http.Method;
import com.eronalves.apisecurityinaction.http.Request;
import com.eronalves.apisecurityinaction.http.Response;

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

	@Test
	void invalidBearerTokenTest() {
		var inMemoryTokenStore = Map.of("abc123", new User("user123", Instant.MAX), "credentials",
				new User("credentials", Instant.MAX));

		User validated = validator.validate("", inMemoryTokenStore);
		assertNull(validated);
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
		Handler dummyHandler = (r, b) -> {
			b.getData().add("data");
			b.setCode(200);
		};
		Map<String, User> tokenStore = new HashMap<>();
		tokenStore.put("valid123", new User("user123", Instant.now().plusSeconds(1000)));

		String origin = "http://valid.com";
		Handler server = new CorsMiddleware(new BearerMiddleware(dummyHandler, tokenStore),
				List.of(origin));

		var corsResponse = new Response();
		server.handle(new Request(Method.OPTIONS, origin, "/api/data"), corsResponse);

		assertEquals(200, corsResponse.getCode());

		Map<String, List<String>> corsResponseHeaders = corsResponse.getHeaders();
		assertEquals(3, corsResponseHeaders.size());
		assertCorsHeadersValue(corsResponseHeaders, origin);
		assertEquals("Content-Type, Authorization",
				corsResponseHeaders.get(CorsExecutor.ACCESS_CONTROL_ALLOW_HEADERS).get(0));

		Response getResponse = new Response();
		server.handle(new Request(Method.GET, origin, "/api/data", Map.of("Authorization", List.of("Bearer valid123"))),
				getResponse);

		assertEquals(200, getResponse.getCode());
		assertEquals("data", getResponse.getData().get(0));
		assertCorsHeadersValue(getResponse.getHeaders(), origin);
		assertNotNull(getResponse.getUserContext());

		Response postResponse = new Response();
		server.handle(
				new Request(Method.POST, origin, "/api/data"),
				postResponse);

		assertEquals(401, postResponse.getCode());
		assertCorsHeadersValue(postResponse.getHeaders(), origin);
		assertNull(postResponse.getUserContext());
	}

	private void assertCorsHeadersValue(Map<String, List<String>> corsResponseHeaders, String origin) {

		assertEquals(CorsExecutor.GET_POST_PUT_DELETE_OPTIONS,
				corsResponseHeaders.get(CorsExecutor.ACCESS_CONTROL_ALLOW_METHODS).get(0));
		assertEquals(origin,
				corsResponseHeaders.get(CorsExecutor.ACCESS_CONTROL_ALLOW_ORIGIN).get(0));
	}

}
