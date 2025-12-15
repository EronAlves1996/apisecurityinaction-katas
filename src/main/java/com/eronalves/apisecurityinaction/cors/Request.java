package com.eronalves.apisecurityinaction.cors;

public class Request {

    private String method;
    private String origin;

    public Request(String method, String origin) {
        this.method = method;
        this.origin = origin;
    }

    public String getMethod() {
        return method;
    }

    public String getOrigin() {
        return origin;
    }

}
