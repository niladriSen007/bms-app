package com.bms.bookMyShow.error;

public class NonRetryable extends RuntimeException  {

    public NonRetryable(String message) {
        super(message);
    }

    public NonRetryable(Throwable cause) {
        super(cause);
    }
}