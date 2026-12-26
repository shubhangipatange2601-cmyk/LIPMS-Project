package com.lipms.lipms.iam.exception;
import com.lipms.lipms.common.exception.BusinessException;

public class DelegationException extends BusinessException {

    private static final long serialVersionUID = 1L;

    public DelegationException(String message) {
        super(message);
    }
}
