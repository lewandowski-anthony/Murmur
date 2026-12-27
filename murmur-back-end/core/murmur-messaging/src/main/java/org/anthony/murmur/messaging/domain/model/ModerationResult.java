package org.anthony.murmur.messaging.domain.model;

public record ModerationResult(
    boolean approved,
    String reason
) {}