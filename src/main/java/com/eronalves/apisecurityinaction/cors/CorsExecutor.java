package com.eronalves.apisecurityinaction.cors;

import java.util.List;
import java.util.Map;

import com.eronalves.apisecurityinaction.http.Method;
import com.eronalves.apisecurityinaction.http.Request;
import com.eronalves.apisecurityinaction.http.Response;

public class CorsExecutor {

    public static final String ACCESS_CONTROL_ALLOW_METHODS = "Access-Control-Allow-Methods";
    public static final String ACCESS_CONTROL_ALLOW_ORIGIN = "Access-Control-Allow-Origin";
    public static final String GET_POST_PUT_DELETE_OPTIONS = "GET, POST, PUT, DELETE, OPTIONS";
    public static final String ACCESS_CONTROL_ALLOW_HEADERS = "Access-Control-Allow-Headers";

    public void addCorsAllowedOrigin(Response response, String allowedOrigin) {
        Map<String, List<String>> headers = response.getHeaders();
        headers.put(ACCESS_CONTROL_ALLOW_ORIGIN, List.of(allowedOrigin));
        headers.put(ACCESS_CONTROL_ALLOW_METHODS, List.of(GET_POST_PUT_DELETE_OPTIONS));
    }

    public void handleRequest(Request request, Response response,
            List<String> allowedOrigins) {
        String origin = request.origin();

        if (!allowedOrigins.contains(origin)) {
            return;
        }

        addCorsAllowedOrigin(response, origin);

        if (request.method() == Method.OPTIONS) {
            Map<String, List<String>> headers = response.getHeaders();
            headers.put(ACCESS_CONTROL_ALLOW_HEADERS, List.of("Content-Type, Authorization"));
        }

    }

}
