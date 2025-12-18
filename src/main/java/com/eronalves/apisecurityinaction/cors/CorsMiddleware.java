package com.eronalves.apisecurityinaction.cors;

import java.util.List;

import com.eronalves.apisecurityinaction.http.Handler;
import com.eronalves.apisecurityinaction.http.Method;
import com.eronalves.apisecurityinaction.http.Request;
import com.eronalves.apisecurityinaction.http.Response;

public class CorsMiddleware implements Handler {
	private static CorsExecutor ce = new CorsExecutor();

	private Handler handler;
	private List<String> allowedOrigins;

	public CorsMiddleware(Handler handler, List<String> allowedOrigins) {
		this.handler = handler;
		this.allowedOrigins = allowedOrigins;
	}

	public void handle(Request request, Response response) {
		ce.handleRequest(request, response, allowedOrigins);

		if (request.method() == Method.OPTIONS) {
			response.setCode(200);
			return;
		}

		handler.handle(request, response);
	}

}
