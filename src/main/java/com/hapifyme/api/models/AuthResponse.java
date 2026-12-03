package com.hapifyme.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AuthResponse {

    private String token;

    @JsonProperty("token_type")
    private String tokenType;

    @JsonProperty("expires_in")
    private int expiresIn;

    private JsonNode user;

    private AuthResponse data;

    public AuthResponse() {
    }

    public String getToken() {
        return data != null ? data.getToken() : token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getTokenType() {
        return data != null ? data.getTokenType() : tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public int getExpiresIn() {
        return data != null ? data.getExpiresIn() : expiresIn;
    }

    public void setExpiresIn(int expiresIn) {
        this.expiresIn = expiresIn;
    }

    public JsonNode getUser() {
        return data != null ? data.getUser() : user;
    }

    public void setUser(JsonNode user) {
        this.user = user;
    }

    public AuthResponse getData() {
        return data;
    }

    public void setData(AuthResponse data) {
        this.data = data;
    }
}
