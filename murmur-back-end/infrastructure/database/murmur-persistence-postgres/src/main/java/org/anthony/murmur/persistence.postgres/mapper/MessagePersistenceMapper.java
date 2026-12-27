package org.anthony.murmur.persistence.postgres.mapper;

import org.anthony.murmur.messaging.domain.model.Message;
import org.anthony.murmur.persistence.postgres.entity.MessageEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MessagePersistenceMapper {

    Message toDomain(MessageEntity entity);

    MessageEntity toEntity(Message message);
}