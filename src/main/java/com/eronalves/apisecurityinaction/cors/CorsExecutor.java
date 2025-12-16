package com.eronalves.apisecurityinaction.cors;

import java.util.List;
import java.util.Map;

import com.eronalves.apisecurityinaction.http.Method;
import com.eronalves.apisecurityinaction.http.Request;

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
        String origin = request.origin();
        if (!allowedOrigins.contains(origin)) {
            return response;
        }

        addCorsAllowedOrigin(response, origin);

        if (request.method() == Method.OPTIONS) {
            response.put(ACCESS_CONTROL_ALLOW_HEADERS, "Content-Type, Authorization");
        }

        return response;
    }

}
