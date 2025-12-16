package com.eronalves.apisecurityinaction.cors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

import org.junit.jupiter.api.Test;

import com.eronalves.apisecurityinaction.http.Handler;
import com.eronalves.apisecurityinaction.http.Method;
import com.eronalves.apisecurityinaction.http.Request;
import com.eronalves.apisecurityinaction.http.Response;

public class CorsExecutorTest {
	CorsExecutor ce = new CorsExecutor();

	@Test
	void addCorsHeaderTest() {
		Response response = new Response(new HashMap<>());

		final var allowedOrigin = "http://banana.com";
		ce.addCorsAllowedOrigin(response, allowedOrigin);

		Map<String, List<String>> headers = response.headers();
		assertTrue(headers.containsKey(CorsExecutor.ACCESS_CONTROL_ALLOW_ORIGIN));
		assertTrue(headers.containsKey(CorsExecutor.ACCESS_CONTROL_ALLOW_METHODS));
		assertEquals(allowedOrigin, headers.get(CorsExecutor.ACCESS_CONTROL_ALLOW_ORIGIN).get(0));
		assertEquals(CorsExecutor.GET_POST_PUT_DELETE_OPTIONS,
				headers.get(CorsExecutor.ACCESS_CONTROL_ALLOW_METHODS).get(0));
	}

	@Test
	void simpleRequestTest() {
		Response response = new Response(new HashMap<>());

		String origin = "http://localhost:3000";
		ce.handleRequest(new Request(Method.GET, origin), response, List.of("http://localhost:3000"));

		Map<String, List<String>> headers = response.headers();

		assertEquals(origin, headers.get(CorsExecutor.ACCESS_CONTROL_ALLOW_ORIGIN).get(0));
		assertEquals(CorsExecutor.GET_POST_PUT_DELETE_OPTIONS,
				headers.get(CorsExecutor.ACCESS_CONTROL_ALLOW_METHODS).get(0));
	}

	@Test
	void preflightRequestTest() {
		Response response = new Response(new HashMap<>());
		String origin = "https://app.com";
		ce.handleRequest(new Request(Method.OPTIONS, origin), response, List.of("https://app.com"));

		Map<String, List<String>> headers = response.headers();
		assertEquals(origin, headers.get(CorsExecutor.ACCESS_CONTROL_ALLOW_ORIGIN).get(0));
		assertEquals("Content-Type, Authorization", headers.get(CorsExecutor.ACCESS_CONTROL_ALLOW_HEADERS).get(0));
	}

	@Test
	void invalidOriginTest() {
		Response response = new Response(new HashMap<>());
		String origin = "https://hacker.com";
		ce.handleRequest(new Request(Method.GET, origin), response, List.of("https://app.com"));

		assertEquals(0, response.headers().size());
	}

	@Test
	void middlewareTest() {
		Handler dummyHandler = (r, b) -> {
			b.data().add("data");
		};

		final var cm = new CorsMiddleware(dummyHandler, List.of("https://trusted.com"));

		String origin = "https://trusted.com";
		Response r1 = new Response(new HashMap<>());
		cm.handle(new Request(Method.OPTIONS, origin, "/api/users"), r1);

		Map<String, List<String>> h1 = r1.headers();
		assertEquals(origin, h1.get(CorsExecutor.ACCESS_CONTROL_ALLOW_ORIGIN).get(0));
		assertEquals("Content-Type, Authorization", h1.get(CorsExecutor.ACCESS_CONTROL_ALLOW_HEADERS).get(0));

		Response r2 = new Response(new HashMap<>());

		cm.handle(new Request(Method.GET, origin, "/api/users"), r2);
		assertEquals(origin, r2.headers().get(CorsExecutor.ACCESS_CONTROL_ALLOW_ORIGIN).get(0));
		assertTrue(r2.data().size() == 1);
	}

}
