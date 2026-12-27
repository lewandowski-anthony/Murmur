package org.anthony.murmur.messaging.application.port.in;

import java.util.UUID;

import org.anthony.murmur.messaging.domain.model.Conversation;

public interface GetConversationUseCase {

    Conversation getConversation(UUID conversationId);
}