package org.anthony.murmur.messaging.application.port.out;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.anthony.murmur.messaging.domain.model.Message;

public interface MessageOutputPort {

    void saveMessage(Message message);

    Optional<Message> findMessageById(UUID messageId);

    List<Message> findMessagesByConversationId(UUID conversationId);
}
