package org.anthony.murmur.api.restapi.messaging.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.UUID;

public record SendMessageRequest(

    @NotNull
    UUID senderId,

    @NotNull
    UUID conversationId,

    @NotBlank
    @Size(max = 10000)
    String content

) {}