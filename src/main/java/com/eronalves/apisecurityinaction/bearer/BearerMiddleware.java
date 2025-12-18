package com.eronalves.apisecurityinaction.bearer;

import java.util.List;
import java.util.Map;

import com.eronalves.apisecurityinaction.http.Handler;
import com.eronalves.apisecurityinaction.http.Request;
import com.eronalves.apisecurityinaction.http.Response;

public class BearerMiddleware implements Handler {

    private static final TokenValidator validator = new TokenValidator();

    private Handler next;
    private Map<String, User> store;

    public BearerMiddleware(Handler next, Map<String, User> store) {
        this.next = next;
        this.store = store;
    }

    @Override
    public void handle(Request request, Response response) {
        Map<String, List<String>> headers = request.headers();
        List<String> auth = headers.get("Authorization");

        if (auth == null || auth.isEmpty()) {
            response.setCode(401);
            return;
        }

        User user = validator.validate(String.join(",", auth), store);
        if (user == null) {
            response.setCode(401);
            return;
        }

        response.setUserContext(user);

        next.handle(request, response);
    }

}
