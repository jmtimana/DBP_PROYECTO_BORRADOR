package com.skillmatch.exception;

public class EmailSendingException extends BusinessException {
    public EmailSendingException(String message) {
        super(message);
    }

    public EmailSendingException(String recipient, String message) {
        super(String.format("Error enviando email a '%s': %s", recipient, message));
    }

    public EmailSendingException(String message, Throwable cause) {
        super(message, cause);
    }
}
