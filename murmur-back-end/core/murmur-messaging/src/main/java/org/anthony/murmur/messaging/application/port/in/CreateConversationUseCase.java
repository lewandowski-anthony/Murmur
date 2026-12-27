package org.anthony.murmur.messaging.application.port.in;

import java.util.Set;
import java.util.UUID;
import org.anthony.murmur.messaging.domain.model.Conversation;

public interface CreateConversationUseCase {

    Conversation createConversation(UUID creatorId, Set<UUID> participantIds);
}
