package com.lloyds.payments.exception;

/**
 * Marker exception for business-level failures that MUST NOT be retried by the Kafka
 * listener (e.g. account not found, account suspended, payload validation failure).
 *
 * The retry mechanism is configured to send these straight to the DLT instead of
 * burning 4 attempts on something that will never succeed (e.g. a non-existent account).
 */
public class NonRetryablePaymentException extends RuntimeException {

    private final String reasonCode;

    public NonRetryablePaymentException(String reasonCode, String message) {
        super(message);
        this.reasonCode = reasonCode;
    }

    public String getReasonCode() {
        return reasonCode;
    }
}
