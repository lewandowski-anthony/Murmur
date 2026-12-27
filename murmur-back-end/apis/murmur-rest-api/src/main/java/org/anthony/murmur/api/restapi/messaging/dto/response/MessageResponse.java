package org.anthony.murmur.api.restapi.messaging.dto.response;

import java.util.UUID;

public record MessageResponse(
    UUID id,
    UUID senderId,
    UUID conversationId,
    String content,
    long timestamp
) {}