package org.anthony.murmur.api.restapi.messaging.controller.implementation;

import java.util.List;
import java.util.UUID;

import lombok.RequiredArgsConstructor;

import org.anthony.murmur.api.restapi.messaging.controller.MessageController;
import org.anthony.murmur.api.restapi.messaging.dto.request.SendMessageRequest;
import org.anthony.murmur.api.restapi.messaging.dto.response.MessageResponse;

import org.anthony.murmur.api.restapi.messaging.mapper.MessageRestMapper;
import org.anthony.murmur.messaging.application.port.in.GetConversationMessagesUseCase;
import org.anthony.murmur.messaging.application.port.in.SendMessageUseCase;
import org.anthony.murmur.messaging.domain.model.Message;
import org.anthony.murmur.messaging.domain.model.PageQuery;
import org.anthony.murmur.messaging.domain.model.PageResult;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class MessageControllerImpl implements MessageController {

    private final SendMessageUseCase sendMessageUseCase;
    private final GetConversationMessagesUseCase getConversationMessagesUseCase;
    private final MessageRestMapper messageRestMapper;

    @Override
    public MessageResponse sendMessage(UUID conversationId, SendMessageRequest request) {
        Message message = sendMessageUseCase.sendMessage(
                request.senderId(),
                conversationId,
                request.content()
        );

        return messageRestMapper.toResponse(message);
    }

    @Override
    public Page<MessageResponse> getMessages(
        UUID conversationId,
        int page,
        int size
    ) {
        PageQuery pageQuery = new PageQuery(page, size);

        PageResult<Message> result =
            getConversationMessagesUseCase.getConversationMessages(
                conversationId,
                pageQuery
            );

        return messageRestMapper.toPageResponse(result);
    }
}
