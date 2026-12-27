package org.anthony.murmur.api.restapi.messaging.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.Set;
import java.util.UUID;

public record CreateConversationRequest(

    @NotNull
    UUID creatorId,

    @NotEmpty
    Set<UUID> participantIds

) {}