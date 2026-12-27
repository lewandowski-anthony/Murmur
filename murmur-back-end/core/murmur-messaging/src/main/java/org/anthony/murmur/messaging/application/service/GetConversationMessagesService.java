package org.anthony.murmur.messaging.application.service;

import java.util.UUID;

import lombok.RequiredArgsConstructor;

import org.anthony.murmur.messaging.application.port.in.GetConversationMessagesUseCase;
import org.anthony.murmur.messaging.application.port.out.ConversationOutputPort;
import org.anthony.murmur.messaging.application.port.out.MessageOutputPort;
import org.anthony.murmur.messaging.domain.exception.MessageException;
import org.anthony.murmur.messaging.domain.model.Message;
import org.anthony.murmur.messaging.domain.model.PageQuery;
import org.anthony.murmur.messaging.domain.model.PageResult;

@RequiredArgsConstructor
public class GetConversationMessagesService implements GetConversationMessagesUseCase {

    private final ConversationOutputPort conversationOutputPort;
    private final MessageOutputPort messageOutputPort;

    @Override
    public PageResult<Message> getConversationMessages(
            UUID conversationId,
            PageQuery pageQuery) {

        if (conversationId == null) {
            throw new MessageException("Conversation ID cannot be null");
        }

        if (pageQuery == null) {
            throw new MessageException("Page query cannot be null");
        }

        if (!conversationOutputPort.conversationExists(conversationId)) {
            throw new MessageException("Conversation does not exist");
        }

        return messageOutputPort.findMessagesByConversationId(
                conversationId,
                pageQuery
        );
    }
}