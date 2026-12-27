package org.anthony.murmur.messaging.domain.exception;

public class BlockedWordException extends RuntimeException {

    public BlockedWordException(String message) {
        super(message);
    }
}
