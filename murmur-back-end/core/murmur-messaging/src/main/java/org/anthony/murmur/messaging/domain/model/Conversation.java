package org.anthony.murmur.messaging.domain.model;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.anthony.murmur.messaging.domain.exception.ConversationException;
import org.anthony.murmur.messaging.domain.model.Message;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

public record Conversation(
    List<UUID> participantIds,
    List<Message> messages,
    String conversationId,
    UUID createdBy,
    Instant createdAt
) {

    public Conversation {
        if (CollectionUtils.isEmpty(participantIds)) {
            throw new ConversationException("Participant IDs cannot be null or empty");
        }
        if (CollectionUtils.isEmpty(messages)) {
            throw new ConversationException("Messages cannot be null");
        }
        if (StringUtils.isBlank(conversationId)) {
            throw new ConversationException("Conversation ID cannot be null or empty");
        }
    }
}
