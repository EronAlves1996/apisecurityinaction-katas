package com.eronalves.apisecurityinaction.cors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import org.junit.jupiter.api.Test;

import com.eronalves.apisecurityinaction.http.Method;
import com.eronalves.apisecurityinaction.http.Request;

public class CorsExecutorTest {
    CorsExecutor ce = new CorsExecutor();

    @Test
    void addCorsHeaderTest() {
        Map<String, String> response = new HashMap<String, String>();
        final var allowedOrigin = "http://banana.com";
        Map<String, String> modifiedResponse = ce.addCorsAllowedOrigin(response, allowedOrigin);

        assertTrue(modifiedResponse.containsKey(CorsExecutor.ACCESS_CONTROL_ALLOW_ORIGIN));
        assertTrue(modifiedResponse.containsKey(CorsExecutor.ACCESS_CONTROL_ALLOW_METHODS));
        assertEquals(allowedOrigin, modifiedResponse.get(CorsExecutor.ACCESS_CONTROL_ALLOW_ORIGIN));
        assertEquals(CorsExecutor.GET_POST_PUT_DELETE_OPTIONS,
                modifiedResponse.get(CorsExecutor.ACCESS_CONTROL_ALLOW_METHODS));
    }

    @Test
    void simpleRequestTest() {
        Map<String, String> response = new HashMap<String, String>();
        String origin = "http://localhost:3000";
        response = ce.handleRequest(new Request(Method.GET, origin), response, List.of("http://localhost:3000"));

        assertEquals(origin, response.get(CorsExecutor.ACCESS_CONTROL_ALLOW_ORIGIN));
        assertEquals(CorsExecutor.GET_POST_PUT_DELETE_OPTIONS,
                response.get(CorsExecutor.ACCESS_CONTROL_ALLOW_METHODS));
        }

    @Test
    void preflightRequestTest() {
        Map<String, String> response = new HashMap<String, String>();
        String origin = "https://app.com";
        response = ce.handleRequest(new Request(Method.OPTIONS, origin), response, List.of("https://app.com"));

        assertEquals(origin, response.get(CorsExecutor.ACCESS_CONTROL_ALLOW_ORIGIN));
        assertEquals("Content-Type, Authorization", response.get(CorsExecutor.ACCESS_CONTROL_ALLOW_HEADERS));
    }

    @Test
    void invalidOriginTest() {
        Map<String, String> response = new HashMap<String, String>();
        String origin = "https://hacker.com";
        response = ce.handleRequest(new Request(Method.GET, origin), response, List.of("https://app.com"));

        assertEquals(0, response.size());
    }

    @Test
    void middlewareTest() {
        BiConsumer<Request, Map<String, String>> dummyHandler = (r, b) -> {
            b.put("Response", "Data");
        };

        final var cm = new CorsMiddleware(dummyHandler, List.of("https://trusted.com"));

        String origin = "https://trusted.com";
        final Map<String, String> r1 = cm.handle(new Request(Method.OPTIONS, origin, "/api/users"));

        assertEquals(origin, r1.get(CorsExecutor.ACCESS_CONTROL_ALLOW_ORIGIN));
        assertEquals("Content-Type, Authorization", r1.get(CorsExecutor.ACCESS_CONTROL_ALLOW_HEADERS));

        Map<String, String> r2 = cm.handle(new Request(Method.GET, origin, "/api/users"));
        assertEquals(origin, r2.get(CorsExecutor.ACCESS_CONTROL_ALLOW_ORIGIN));
        assertTrue(r2.containsKey("Response"));
    }

}
