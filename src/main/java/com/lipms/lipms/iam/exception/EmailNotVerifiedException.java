package com.lipms.lipms.iam.exception;
import com.lipms.lipms.common.exception.BusinessException;

public class EmailNotVerifiedException extends BusinessException {

    private static final long serialVersionUID = 1L;

    public EmailNotVerifiedException(String message) {
        super(message);
    }
}

