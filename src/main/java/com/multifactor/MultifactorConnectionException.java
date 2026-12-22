package com.multifactor;

/** The API could not be reached, or did not answer in time. */
public class MultifactorConnectionException extends RuntimeException {
    MultifactorConnectionException(String message, Throwable cause) {
        super(message, cause);
    }
}
