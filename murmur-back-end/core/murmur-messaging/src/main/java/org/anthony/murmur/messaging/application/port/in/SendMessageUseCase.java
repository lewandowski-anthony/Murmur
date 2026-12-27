package org.anthony.murmur.messaging.application.port.in;

import java.util.UUID;

public interface SendMessageUseCase {

    void sendMessage(UUID senderId, UUID conversationId, String content);
}
