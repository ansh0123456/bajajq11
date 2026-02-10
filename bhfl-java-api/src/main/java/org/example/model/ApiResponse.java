package org.example.model;

public class ApiResponse {

    public boolean is_success;
    public String official_email;
    public Object data;

    public ApiResponse(boolean success, String email, Object data) {
        this.is_success = success;
        this.official_email = email;
        this.data = data;
    }
}
