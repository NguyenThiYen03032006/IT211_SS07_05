package com.it211_ss07_05.exception;

public class HighRiskException extends RuntimeException {
    public HighRiskException(String message) {
        super(message);
    }
}