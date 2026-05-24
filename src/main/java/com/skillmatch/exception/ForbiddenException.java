package com.skillmatch.exception;

public class ForbiddenException extends BusinessException {
    public ForbiddenException(String message) {
        super(message);
    }

    public ForbiddenException() {
        super("No tienes permisos para realizar esta operación");
    }
}
