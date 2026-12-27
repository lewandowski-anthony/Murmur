package org.anthony.murmur.api.restapi.messaging.controller.implementation;

import java.util.UUID;

import lombok.RequiredArgsConstructor;

import org.anthony.murmur.api.restapi.messaging.controller.ConversationController;
import org.anthony.murmur.api.restapi.messaging.dto.request.CreateConversationRequest;
import org.anthony.murmur.api.restapi.messaging.dto.response.ConversationResponse;

import org.anthony.murmur.api.restapi.messaging.mapper.ConversationRestMapper;
import org.anthony.murmur.messaging.application.port.in.CreateConversationUseCase;
import org.anthony.murmur.messaging.application.port.in.GetConversationUseCase;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ConversationControllerImpl implements ConversationController {

    private final CreateConversationUseCase createConversationUseCase;
    private final GetConversationUseCase getConversationUseCase;
    private final ConversationRestMapper conversationRestMapper;

    @Override
    public ConversationResponse createConversation(CreateConversationRequest request) {
        var conversation = createConversationUseCase.createConversation(
                request.creatorId(),
                request.participantIds()
        );

        return conversationRestMapper.toResponse(conversation);
    }

    @Override
    public ConversationResponse getConversation(UUID id) {
        return conversationRestMapper.toResponse(
                getConversationUseCase.getConversation(id)
        );
    }
}
