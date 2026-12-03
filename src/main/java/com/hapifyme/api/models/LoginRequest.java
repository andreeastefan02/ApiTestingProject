package com.hapifyme.api.models;

public class LoginRequest {

    private String log_email;
    private String log_password;

    public LoginRequest() {
    }

    public LoginRequest(String log_email, String log_password) {
        this.log_email = log_email;
        this.log_password = log_password;
    }

    public String getLog_email() {
        return log_email;
    }

    public void setLog_email(String log_email) {
        this.log_email = log_email;
    }

    public String getLog_password() {
        return log_password;
    }

    public void setLog_password(String log_password) {
        this.log_password = log_password;
    }
}

