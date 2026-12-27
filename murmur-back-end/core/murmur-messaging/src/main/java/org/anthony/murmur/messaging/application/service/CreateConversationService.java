package org.anthony.murmur.messaging.application.service;

import java.util.Set;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.anthony.murmur.messaging.application.port.in.CreateConversationUseCase;
import org.anthony.murmur.messaging.application.port.out.ConversationOutputPort;
import org.anthony.murmur.messaging.application.port.out.UserMessageOutputPort;
import org.anthony.murmur.messaging.domain.exception.ConversationException;
import org.anthony.murmur.messaging.domain.model.Conversation;

@RequiredArgsConstructor
public class CreateConversationService implements CreateConversationUseCase {

    private final UserMessageOutputPort userMessageOutputPort;
    private final ConversationOutputPort conversationOutputPort;

    @Override
    public Conversation createConversation(UUID creatorId, Set<UUID> participantIds) {
        
        if (!userMessageOutputPort.senderExists(creatorId)) {
            throw new ConversationException("Creator does not exist");
        }

        participantIds.forEach(participantId -> {
            if (!userMessageOutputPort.senderExists(participantId)) {
                throw new ConversationException("Participant does not exist: " + participantId);
            }
        });

        return conversationOutputPort.createConversation(creatorId, participantIds);
    }

}
