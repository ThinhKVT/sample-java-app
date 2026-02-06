package com.jenkins.demo.model;

public class HelloResponse extends BaseResponse {
    private String message;
    private String version;

    public HelloResponse() {
        super();
    }

    public HelloResponse(String message, String version) {
        super();
        this.message = message;
        this.version = version;
    }

    @Override
    public String getResponseType() {
        return "HelloResponse";
    }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }
}

