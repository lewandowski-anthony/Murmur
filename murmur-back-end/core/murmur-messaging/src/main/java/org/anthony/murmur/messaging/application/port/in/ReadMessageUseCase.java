package org.anthony.murmur.messaging.application.port.in;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.anthony.murmur.messaging.domain.model.Conversation;
import org.anthony.murmur.messaging.domain.model.Message;

public interface ReadMessageUseCase {

    Optional<Message> getMessage(UUID messageId);

    Optional<Message> getConversationMessages(Conversation conversation);
}
