package org.anthony.murmur.messaging.domain.model;

import java.util.UUID;
import java.time.Instant;
import org.anthony.murmur.messaging.domain.exception.MessageException;
import org.apache.commons.lang3.StringUtils;

public record Message(
    UUID id,
    UUID senderId,
    UUID conversationId,
    String content,
    long timestamp
) {

    public Message(UUID senderId, UUID conversationId, String content) {
        this(
            UUID.randomUUID(),
            senderId,
            conversationId,
            content,
            Instant.now().toEpochMilli()
        );
    }


    public Message {
        if (id == null) {
            throw new MessageException("Message ID cannot be null");
        }
        if (senderId == null) {
            throw new MessageException("Sender ID cannot be null");
        }
        if (conversationId == null) {
            throw new MessageException("Coversation ID cannot be null");
        }
        if (StringUtils.isEmpty(content)) {
            throw new MessageException("Content cannot be null");
        }
        if (timestamp < 0) {
            throw new MessageException("Timestamp cannot be negative");
        }
    }
}
