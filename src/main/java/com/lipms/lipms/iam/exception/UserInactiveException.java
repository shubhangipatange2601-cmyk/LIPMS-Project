package com.lipms.lipms.iam.exception;
import com.lipms.lipms.common.exception.BusinessException;

public class UserInactiveException extends BusinessException {

    private static final long serialVersionUID = 1L;

    public UserInactiveException(String message) {
        super(message);
    }
}
