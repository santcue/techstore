package com.techstore.inventory.domain;

public class ValidationException extends RuntimeException {
    public ValidationException(String message) { super(message); }
}
