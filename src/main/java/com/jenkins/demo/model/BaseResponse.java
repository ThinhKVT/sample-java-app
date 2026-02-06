package com.jenkins.demo.model;

import java.time.LocalDateTime;

public abstract class BaseResponse {
    protected String timestamp;
    protected String status;

    public BaseResponse() {
        this.timestamp = LocalDateTime.now().toString();
        this.status = "success";
    }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public abstract String getResponseType();
}
