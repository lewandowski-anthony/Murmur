package org.anthony.murmur.persistence.postgres.mapper;

import org.anthony.murmur.messaging.domain.model.BlockedWord;
import org.anthony.murmur.persistence.postgres.entity.BlockedWordEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BlockedWordPersistenceMapper {

    BlockedWord toDomain(BlockedWordEntity entity);

    BlockedWordEntity toEntity(BlockedWord blockedWord);
}