package com.skillmatch.exception;

public class DuplicateResourceException extends BusinessException {
    public DuplicateResourceException(String message) {
        super(message);
    }

    public DuplicateResourceException(String resource, String field, String value) {
        super(String.format("Ya existe un %s con %s: %s", resource, field, value));
    }
}
