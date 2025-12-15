package com.eronalves.apisecurityinaction.cors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;

import org.junit.jupiter.api.Test;

public class CorsExecutorTest {

    @Test
    void addCorsHeaderTest() {
        final var ce = new CorsExecutor();
        HashMap<String, String> response = new HashMap<String, String>();
        final var allowedOrigin = "http://banana.com";
        ce.addCorsAllowedOrigin(response, allowedOrigin);

        assertTrue(response.containsKey(CorsExecutor.ACCESS_CONTROL_ALLOW_ORIGIN));
        assertTrue(response.containsKey(CorsExecutor.ACCESS_CONTROL_ALLOW_METHODS));
        assertEquals(allowedOrigin, response.get(CorsExecutor.ACCESS_CONTROL_ALLOW_ORIGIN));
        assertEquals(CorsExecutor.GET_POST_PUT_DELETE_OPTIONS, response.get(CorsExecutor.ACCESS_CONTROL_ALLOW_METHODS));
    }

}
