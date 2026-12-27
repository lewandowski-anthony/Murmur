package org.anthony.murmur.persistence.postgres.mapper;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.anthony.murmur.messaging.domain.model.Conversation;
import org.anthony.murmur.persistence.postgres.entity.ConversationEntity;
import org.anthony.murmur.persistence.postgres.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
    public interface ConversationPersistenceMapper {

        @Mapping(target = "messages", ignore = true)
        @Mapping(target = "participantIds", source = "participants")
        @Mapping(target = "conversationId", source = "id")
        Conversation toDomain(ConversationEntity entity);

        default List<UUID> mapParticipants(Set<UserEntity> participants) {
            if (participants == null) {
                return List.of();
            }

            return participants.stream()
                .map(UserEntity::getId)
                .toList();
        }
    }
