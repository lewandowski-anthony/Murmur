package org.anthony.murmur.messaging.application.port.in;

import java.util.UUID;
import org.anthony.murmur.messaging.domain.model.Message;

public interface SendMessageUseCase {

    Message sendMessage(UUID senderId, UUID conversationId, String content);
}
