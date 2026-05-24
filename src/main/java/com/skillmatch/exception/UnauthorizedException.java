package com.skillmatch.exception;

public class UnauthorizedException extends BusinessException {
    public UnauthorizedException(String message) {
        super(message);
    }

    public UnauthorizedException() {
        super("Credenciales inválidas o sesión expirada");
    }
}
