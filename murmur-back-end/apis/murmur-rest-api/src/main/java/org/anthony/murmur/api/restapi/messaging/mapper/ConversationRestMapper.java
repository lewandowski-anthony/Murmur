package org.anthony.murmur.api.restapi.messaging.mapper;

import org.anthony.murmur.api.restapi.messaging.dto.response.ConversationResponse;
import org.anthony.murmur.messaging.domain.model.Conversation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ConversationRestMapper {

    @Mapping(target = "id", source = "conversationId")
    ConversationResponse toResponse(Conversation conversation);
}