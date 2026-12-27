package org.anthony.murmur.messaging.application.port.in;

import java.util.UUID;

import org.anthony.murmur.messaging.domain.model.Message;
import org.anthony.murmur.messaging.domain.model.PageQuery;
import org.anthony.murmur.messaging.domain.model.PageResult;

public interface GetConversationMessagesUseCase {

    PageResult<Message> getConversationMessages(
            UUID conversationId,
            PageQuery pageQuery
    );
}