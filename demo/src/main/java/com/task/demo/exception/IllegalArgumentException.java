package com.task.demo.exception;

public class IllegalArgumentException extends RuntimeException {
    public IllegalArgumentException(String message, Object... args) {
        super(String.format(message, args));
    }
}
