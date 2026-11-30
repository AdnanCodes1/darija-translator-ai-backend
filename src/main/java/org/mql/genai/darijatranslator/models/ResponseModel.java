package org.mql.genai.darijatranslator.models;

import java.time.LocalDateTime;

public class ResponseModel<T> {

    private boolean success;
    private String message;
    private T data;
    private LocalDateTime timestamp;

    public ResponseModel() {
        this.timestamp = LocalDateTime.now();
    }

    public ResponseModel(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.timestamp = LocalDateTime.now();
    }

    public static <T> ResponseModel<T> success(T data) {
        return new ResponseModel<>(true, "Operation successful", data);
    }

    public static <T> ResponseModel<T> success(String message, T data) {
        return new ResponseModel<>(true, message, data);
    }

    public static <T> ResponseModel<T> error(String message) {
        return new ResponseModel<>(false, message, null);
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
