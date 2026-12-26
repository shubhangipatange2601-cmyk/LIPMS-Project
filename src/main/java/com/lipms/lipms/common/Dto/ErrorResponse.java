package com.lipms.lipms.common.Dto;
import java.time.OffsetDateTime;
import java.util.List;

public class ErrorResponse {

    private boolean success;
    private String code;
    private String message;
    private int status;
    private String path;
    private OffsetDateTime timestamp;
    private String correlationId;
    private List<FieldErrorResponse> errors;

    public ErrorResponse() {
    }

    public ErrorResponse(
            boolean success,
            String code,
            String message,
            int status,
            String path,
            OffsetDateTime timestamp,
            String correlationId,
            List<FieldErrorResponse> errors
    ) {
        this.success = success;
        this.code = code;
        this.message = message;
        this.status = status;
        this.path = path;
        this.timestamp = timestamp;
        this.correlationId = correlationId;
        this.errors = errors;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public OffsetDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(OffsetDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getCorrelationId() {
        return correlationId;
    }

    public void setCorrelationId(String correlationId) {
        this.correlationId = correlationId;
    }

    public List<FieldErrorResponse> getErrors() {
        return errors;
    }

    public void setErrors(List<FieldErrorResponse> errors) {
        this.errors = errors;
    }
}
