package com.eronalves.apisecurityinaction.cors;

public class Request {

    private String method;
    private String origin;
    private String uri;

    public Request(String method, String origin) {
        this(method, origin, null);
    }

    public Request(String method, String origin, String uri) {
        this.method = method;
        this.origin = origin;
        this.uri = uri;
    }

    public String getMethod() {
        return method;
    }

    public String getOrigin() {
        return origin;
    }

    public String getUri() {
        return uri;
    }

}
