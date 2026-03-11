package org.example.ss11;

public class ApiResponseError {

    private String code;
    private String message;

    public ApiResponseError(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
