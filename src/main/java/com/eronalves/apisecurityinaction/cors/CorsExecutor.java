package com.eronalves.apisecurityinaction.cors;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CorsExecutor {

    public static final String ACCESS_CONTROL_ALLOW_METHODS = "Access-Control-Allow-Methods";
    public static final String ACCESS_CONTROL_ALLOW_ORIGIN = "Access-Control-Allow-Origin";
    public static final String GET_POST_PUT_DELETE_OPTIONS = "GET, POST, PUT, DELETE, OPTIONS";
    public static final String ACCESS_CONTROL_ALLOW_HEADERS = "Access-Control-Allow-Headers";

    public Map<String, String> addCorsAllowedOrigin(Map<String, String> response, String allowedOrigin) {
        response.put(ACCESS_CONTROL_ALLOW_ORIGIN, allowedOrigin);
        response.put(ACCESS_CONTROL_ALLOW_METHODS, GET_POST_PUT_DELETE_OPTIONS);
        return response;
    }

    public Map<String, String> handleRequest(Request request, Map<String, String> response,
            List<String> allowedOrigins) {
        String origin = request.getOrigin();
        if (!allowedOrigins.contains(origin)) {
            return response;
        }

        response.put(ACCESS_CONTROL_ALLOW_ORIGIN, request.getOrigin());
        response.put(ACCESS_CONTROL_ALLOW_METHODS, GET_POST_PUT_DELETE_OPTIONS);

        if ("OPTIONS".equals(request.getMethod())) {
            response.put(ACCESS_CONTROL_ALLOW_HEADERS, "Content-Type, Authorization");
        }

        return response;
    }

}
