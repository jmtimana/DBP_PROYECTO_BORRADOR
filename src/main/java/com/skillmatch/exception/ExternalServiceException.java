package com.skillmatch.exception;

public class ExternalServiceException extends BusinessException {
    public ExternalServiceException(String message) {
        super(message);
    }

    public ExternalServiceException(String service, String message) {
        super(String.format("Error en servicio externo '%s': %s", service, message));
    }

    public ExternalServiceException(String service, String message, Throwable cause) {
        super(String.format("Error en servicio externo '%s': %s", service, message), cause);
    }
}
