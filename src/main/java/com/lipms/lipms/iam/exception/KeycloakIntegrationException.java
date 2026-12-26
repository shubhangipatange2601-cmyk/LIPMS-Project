package com.lipms.lipms.iam.exception;
import com.lipms.lipms.common.exception.ExternalServiceException;

public class KeycloakIntegrationException extends ExternalServiceException {

    private static final long serialVersionUID = 1L;

    public KeycloakIntegrationException(String message) {
        super(message);
    }

    public KeycloakIntegrationException(String message, Throwable cause) {
        super(message, cause);
    }
}

