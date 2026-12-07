
package com.oscar.inventoryapi.dto;

public class ErrorResponseDTO {

    private int status;
    private String error;
    private String message;

    public ErrorResponseDTO(int status, String error, String message) {
        setStatus(status);
        setError(error);
        setMessage(message);
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
