package com.eronalves.apisecurityinaction.cors;

import java.util.HashMap;

public class CorsExecutor {

    public static final String ACCESS_CONTROL_ALLOW_METHODS = "Access-Control-Allow-Methods";
    public static final String ACCESS_CONTROL_ALLOW_ORIGIN = "Access-Control-Allow-Origin";
    public static final String GET_POST_PUT_DELETE_OPTIONS = "GET, POST, PUT, DELETE, OPTIONS";

    public void addCorsAllowedOrigin(HashMap<String, String> response, String allowedOrigin) {
        response.put(ACCESS_CONTROL_ALLOW_ORIGIN, allowedOrigin);
        response.put(ACCESS_CONTROL_ALLOW_METHODS, GET_POST_PUT_DELETE_OPTIONS);
    }

}
