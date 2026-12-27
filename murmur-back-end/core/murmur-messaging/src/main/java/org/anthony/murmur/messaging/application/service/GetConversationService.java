package org.anthony.murmur.messaging.application.service;

import java.util.UUID;

import lombok.RequiredArgsConstructor;

import org.anthony.murmur.messaging.application.port.in.GetConversationUseCase;
import org.anthony.murmur.messaging.application.port.out.ConversationOutputPort;
import org.anthony.murmur.messaging.domain.model.Conversation;

@RequiredArgsConstructor
public class GetConversationService implements GetConversationUseCase {

    private final ConversationOutputPort conversationOutputPort;

    @Override
    public Conversation getConversation(UUID conversationId) {
        if (conversationId == null) {
            throw new IllegalArgumentException("Conversation ID cannot be null");
        }

        return conversationOutputPort.findConversationById(conversationId)
            .orElseThrow(() ->
                new IllegalArgumentException(
                    "Conversation not found: " + conversationId
                )
            );
    }
}
