package org.anthony.murmur.messaging.domain.model;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.anthony.murmur.messaging.domain.exception.ConversationException;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

public record Conversation(
    List<UUID> participantIds,
    String conversationId,
    UUID createdBy,
    Instant createdAt
) {

    public Conversation {
        if (CollectionUtils.isEmpty(participantIds)) {
            throw new ConversationException("Participant IDs cannot be null or empty");
        }
        if (StringUtils.isBlank(conversationId)) {
            throw new ConversationException("Conversation ID cannot be null or empty");
        }
        if (!participantIds.contains(createdBy)) {
            throw new ConversationException("Creator must be included in the participant IDs");
        }
        if (participantIds.size() <= 1) {
            throw new ConversationException("There must be at least two participants in a conversation");
        }
    }
}
