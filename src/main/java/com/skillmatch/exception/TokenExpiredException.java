package com.skillmatch.exception;

public class TokenExpiredException extends BusinessException {
    public TokenExpiredException(String message) {
        super(message);
    }

    public TokenExpiredException() {
        super("El token ha expirado. Por favor, inicia sesión nuevamente.");
    }
}
