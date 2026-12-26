package com.lipms.lipms.common.exception;

import com.lipms.lipms.common.Dto.ErrorResponse;
import com.lipms.lipms.common.Dto.FieldErrorResponse;
import com.lipms.lipms.common.enums.ErrorCode;

import com.lipms.lipms.iam.exception.UserNotFoundException;
import com.lipms.lipms.iam.exception.UserAlreadyExistsException;
import com.lipms.lipms.iam.exception.UserInactiveException;
import com.lipms.lipms.iam.exception.InvalidRoleException;
import com.lipms.lipms.iam.exception.EmailNotVerifiedException;
import com.lipms.lipms.iam.exception.DelegationException;
import com.lipms.lipms.iam.exception.KeycloakIntegrationException;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private ErrorResponse buildErrorResponse(
            ErrorCode code,
            String message,
            HttpStatus status,
            HttpServletRequest request,
            List<FieldErrorResponse> errors
    ) {
        return new ErrorResponse(
                false,
                code.name(),
                message,
                status.value(),
                request.getRequestURI(),
                OffsetDateTime.now(),
                UUID.randomUUID().toString(),
                errors
        );
    }

    // User not found
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleUserNotFound(
            UserNotFoundException ex,
            HttpServletRequest request
    ) {
        ErrorResponse response = buildErrorResponse(
                ErrorCode.USER_NOT_FOUND,
                ex.getMessage(),
                HttpStatus.NOT_FOUND,
                request,
                null
        );

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    // Duplicate user
    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleUserAlreadyExists(
            UserAlreadyExistsException ex,
            HttpServletRequest request
    ) {
        ErrorResponse response = buildErrorResponse(
                ErrorCode.USER_ALREADY_EXISTS,
                ex.getMessage(),
                HttpStatus.CONFLICT,
                request,
                null
        );

        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }

    // Inactive user
    @ExceptionHandler(UserInactiveException.class)
    public ResponseEntity<ErrorResponse> handleUserInactive(
            UserInactiveException ex,
            HttpServletRequest request
    ) {
        ErrorResponse response = buildErrorResponse(
                ErrorCode.USER_INACTIVE,
                ex.getMessage(),
                HttpStatus.FORBIDDEN,
                request,
                null
        );

        return new ResponseEntity<>(response, HttpStatus.FORBIDDEN);
    }

    // Invalid role
    @ExceptionHandler(InvalidRoleException.class)
    public ResponseEntity<ErrorResponse> handleInvalidRole(
            InvalidRoleException ex,
            HttpServletRequest request
    ) {
        ErrorResponse response = buildErrorResponse(
                ErrorCode.INVALID_ROLE,
                ex.getMessage(),
                HttpStatus.BAD_REQUEST,
                request,
                null
        );

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    // Email not verified
    @ExceptionHandler(EmailNotVerifiedException.class)
    public ResponseEntity<ErrorResponse> handleEmailNotVerified(
            EmailNotVerifiedException ex,
            HttpServletRequest request
    ) {
        ErrorResponse response = buildErrorResponse(
                ErrorCode.EMAIL_NOT_VERIFIED,
                ex.getMessage(),
                HttpStatus.FORBIDDEN,
                request,
                null
        );

        return new ResponseEntity<>(response, HttpStatus.FORBIDDEN);
    }

    // Delegation error
    @ExceptionHandler(DelegationException.class)
    public ResponseEntity<ErrorResponse> handleDelegationException(
            DelegationException ex,
            HttpServletRequest request
    ) {
        ErrorResponse response = buildErrorResponse(
                ErrorCode.DELEGATION_ERROR,
                ex.getMessage(),
                HttpStatus.BAD_REQUEST,
                request,
                null
        );

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    // Keycloak integration error
    @ExceptionHandler(KeycloakIntegrationException.class)
    public ResponseEntity<ErrorResponse> handleKeycloakException(
            KeycloakIntegrationException ex,
            HttpServletRequest request
    ) {
        ErrorResponse response = buildErrorResponse(
                ErrorCode.KEYCLOAK_UNAVAILABLE,
                "Keycloak service is currently unavailable",
                HttpStatus.SERVICE_UNAVAILABLE,
                request,
                null
        );

        return new ResponseEntity<>(
                response,
                HttpStatus.SERVICE_UNAVAILABLE
        );
    }

    // Resource not found
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(
            ResourceNotFoundException ex,
            HttpServletRequest request
    ) {
        ErrorResponse response = buildErrorResponse(
                ErrorCode.RESOURCE_NOT_FOUND,
                ex.getMessage(),
                HttpStatus.NOT_FOUND,
                request,
                null
        );

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    // Duplicate resource
    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateResource(
            DuplicateResourceException ex,
            HttpServletRequest request
    ) {
        ErrorResponse response = buildErrorResponse(
                ErrorCode.DUPLICATE_RESOURCE,
                ex.getMessage(),
                HttpStatus.CONFLICT,
                request,
                null
        );

        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }

    // DTO validation errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationErrors(
            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ) {
        List<FieldErrorResponse> errors =
                ex.getBindingResult()
                        .getFieldErrors()
                        .stream()
                        .map(error -> new FieldErrorResponse(
                                error.getField(),
                                error.getDefaultMessage()
                        ))
                        .toList();

        ErrorResponse response = buildErrorResponse(
                ErrorCode.VALIDATION_ERROR,
                "Request validation failed",
                HttpStatus.BAD_REQUEST,
                request,
                errors
        );

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    // General business exception
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusinessException(
            BusinessException ex,
            HttpServletRequest request
    ) {
        ErrorResponse response = buildErrorResponse(
                ErrorCode.BUSINESS_ERROR,
                ex.getMessage(),
                HttpStatus.BAD_REQUEST,
                request,
                null
        );

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    // External service exception
    @ExceptionHandler(ExternalServiceException.class)
    public ResponseEntity<ErrorResponse> handleExternalServiceException(
            ExternalServiceException ex,
            HttpServletRequest request
    ) {
        ErrorResponse response = buildErrorResponse(
                ErrorCode.EXTERNAL_SERVICE_ERROR,
                "An external service error occurred",
                HttpStatus.SERVICE_UNAVAILABLE,
                request,
                null
        );

        return new ResponseEntity<>(
                response,
                HttpStatus.SERVICE_UNAVAILABLE
        );
    }

    // Unexpected exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleUnexpectedException(
            Exception ex,
            HttpServletRequest request
    ) {
        ErrorResponse response = buildErrorResponse(
                ErrorCode.INTERNAL_SERVER_ERROR,
                "An unexpected error occurred",
                HttpStatus.INTERNAL_SERVER_ERROR,
                request,
                null
        );

        return new ResponseEntity<>(
                response,
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}
