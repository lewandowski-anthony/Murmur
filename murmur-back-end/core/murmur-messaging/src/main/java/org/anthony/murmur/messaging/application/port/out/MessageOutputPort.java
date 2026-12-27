package org.anthony.murmur.messaging.application.port.out;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.anthony.murmur.messaging.domain.model.Message;
import org.anthony.murmur.messaging.domain.model.PageQuery;
import org.anthony.murmur.messaging.domain.model.PageResult;

public interface MessageOutputPort {

    Message saveMessage(Message message);

    Optional<Message> findMessageById(UUID messageId);

    PageResult<Message> findMessagesByConversationId(
        UUID conversationId,
        PageQuery pageQuery
    );
}
