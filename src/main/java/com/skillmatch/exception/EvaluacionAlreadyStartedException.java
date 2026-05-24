package com.skillmatch.exception;

public class EvaluacionAlreadyStartedException extends BusinessException {
    public EvaluacionAlreadyStartedException(String message) {
        super(message);
    }

    public EvaluacionAlreadyStartedException(Long evaluacionId, Long userId) {
        super(String.format("La evaluación %d ya fue iniciada por el usuario %d", evaluacionId, userId));
    }
}
