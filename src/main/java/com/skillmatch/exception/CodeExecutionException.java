package com.skillmatch.exception;

public class CodeExecutionException extends BusinessException {
    public CodeExecutionException(String message) {
        super(message);
    }

    public CodeExecutionException(String message, Throwable cause) {
        super(message, cause);
    }
}
