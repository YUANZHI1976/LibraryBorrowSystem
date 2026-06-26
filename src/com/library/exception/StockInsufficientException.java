package com.library.exception;

public class StockInsufficientException extends Exception {
    public StockInsufficientException(String msg) {
        super(msg);
    }
}
