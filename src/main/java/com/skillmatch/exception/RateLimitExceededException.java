package com.skillmatch.exception;

public class RateLimitExceededException extends BusinessException {
    public RateLimitExceededException(String message) {
        super(message);
    }

    public RateLimitExceededException(String service, int retryAfterSeconds) {
        super(String.format("Límite de requests excedido para '%s'. Reintentar en %d segundos.", service, retryAfterSeconds));
    }
}
