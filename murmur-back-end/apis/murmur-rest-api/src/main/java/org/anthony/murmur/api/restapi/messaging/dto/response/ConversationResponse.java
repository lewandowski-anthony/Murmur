package org.anthony.murmur.api.restapi.messaging.dto.response;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record ConversationResponse(
    UUID id,
    UUID createdBy,
    List<UUID> participantIds,
    Instant createdAt
) {}