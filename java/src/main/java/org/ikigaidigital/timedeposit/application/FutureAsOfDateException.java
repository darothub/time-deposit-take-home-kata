package org.ikigaidigital.timedeposit.application;

/** Raised when the as-of date for a balance update is later than today. */
public class FutureAsOfDateException extends IllegalArgumentException {
    public FutureAsOfDateException(String message) {
        super(message);
    }
}
