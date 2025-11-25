package ru.zelmex.tasks.exceptions;

public class LimitException extends RuntimeException {
    private final int attempts;

    public LimitException(String message, int attempts) {
        super(message);
        this.attempts = attempts;
    }

    public int getAttempts() {
        return attempts;
    }
}
