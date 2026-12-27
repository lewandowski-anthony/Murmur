package org.anthony.murmur.messaging.application.port.out;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import org.anthony.murmur.messaging.domain.model.Conversation;

public interface ConversationOutputPort {

    boolean conversationExists(UUID conversationId);

    boolean isUserParticipant(UUID userId, UUID conversationId);

    List<UUID> getConversationParticipants(UUID conversationId);

    Optional<Conversation> findConversationById(UUID conversationId);

    Conversation createConversation(UUID creatorId, Set<UUID> participantIds);
}
