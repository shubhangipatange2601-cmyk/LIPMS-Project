package com.lipms.lipms.iam.exception;
import com.lipms.lipms.common.exception.BusinessException;

public class InvalidRoleException extends BusinessException {

    private static final long serialVersionUID = 1L;

    public InvalidRoleException(String message) {
        super(message);
    }
}

