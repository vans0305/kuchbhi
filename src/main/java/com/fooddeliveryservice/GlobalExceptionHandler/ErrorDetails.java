
package com.fooddeliveryservice.GlobalExceptionHandler;

public class ErrorDetails {
    private String error;
    private String message;

    public ErrorDetails(String error, String message) {
        this.error = error;
        this.message = message;
    }

    public String getError() {
        return error;
    }

    public String getMessage() {
        return message;
    }
}
