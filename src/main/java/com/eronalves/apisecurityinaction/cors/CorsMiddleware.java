package com.eronalves.apisecurityinaction.cors;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;

import com.eronalves.apisecurityinaction.http.Request;

public class CorsMiddleware {
    private static CorsExecutor ce = new CorsExecutor();

    private BiConsumer<Request, Map<String, String>> handler;
    private List<String> allowedOrigins;

    public CorsMiddleware(BiConsumer<Request, Map<String, String>> handler, List<String> allowedOrigins) {
        this.handler = handler;
        this.allowedOrigins = allowedOrigins;
    }

    public Map<String, String> handle(Request request) {
        Map<String, String> response = new HashMap<String, String>();
        ce.handleRequest(request, response, allowedOrigins);
        if ("OPTIONS".equals(request.method())) {
            return response;
        }

        handler.accept(request, response);

        return response;
    }

}
