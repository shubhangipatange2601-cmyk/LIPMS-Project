package com.lipms.lipms.common.Dto;
import java.time.OffsetDateTime;

    public class ApiResponse<T> {

        private boolean success;
        private String code;
        private String message;
        private T data;
        private OffsetDateTime timestamp;
        private String correlationId;

        public ApiResponse() {
        }

        public ApiResponse(
                boolean success,
                String code,
                String message,
                T data,
                OffsetDateTime timestamp,
                String correlationId
        ) {
            this.success = success;
            this.code = code;
            this.message = message;
            this.data = data;
            this.timestamp = timestamp;
            this.correlationId = correlationId;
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

        public T getData() {
            return data;
        }

        public void setData(T data) {
            this.data = data;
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
    }


