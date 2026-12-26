package com.lipms.lipms.iam.exception;
import com.lipms.lipms.common.exception.BusinessException;

    public class UserNotFoundException extends BusinessException {

        private static final long serialVersionUID = 1L;

        public UserNotFoundException(String message) {
            super(message);
        }
    }


