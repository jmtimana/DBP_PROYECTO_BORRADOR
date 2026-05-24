package com.skillmatch.exception;

public class ValidationException extends BusinessException {
    public ValidationException(String message) {
        super(message);
    }

    public ValidationException(String field, String message) {
        super(String.format("Validación fallida en '%s': %s", field, message));
    }
}
