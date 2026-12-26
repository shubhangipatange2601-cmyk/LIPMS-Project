package com.lipms.lipms.iam.exception;
import com.lipms.lipms.common.exception.BusinessException;

public class UserAlreadyExistsException extends BusinessException {

    private static final long serialVersionUID = 1L;

    public UserAlreadyExistsException(String message) {
        super(message);
    }
}

