package org.anthony.murmur.persistence.postgres.adapter;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.anthony.murmur.messaging.application.port.out.ConversationOutputPort;
import org.anthony.murmur.messaging.domain.model.Conversation;
import org.anthony.murmur.persistence.postgres.entity.ConversationEntity;
import org.anthony.murmur.persistence.postgres.entity.UserEntity;
import org.anthony.murmur.persistence.postgres.exception.ConversationNotFoundException;
import org.anthony.murmur.persistence.postgres.mapper.ConversationPersistenceMapper;
import org.anthony.murmur.persistence.postgres.repository.ConversationJpaRepository;
import org.anthony.murmur.persistence.postgres.repository.UserJpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class ConversationAdapter implements ConversationOutputPort {

    private final ConversationJpaRepository conversationJpaRepository;
    private final UserJpaRepository userJpaRepository;
    private final ConversationPersistenceMapper conversationPersistenceMapper;

    @Override
    public boolean conversationExists(UUID conversationId) {
        return conversationJpaRepository.existsById(conversationId);
    }

    @Override
    public boolean isUserParticipant(UUID userId, UUID conversationId) {
        return conversationJpaRepository.existsByIdAndParticipants_Id(
            conversationId,
            userId
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<UUID> getConversationParticipants(UUID conversationId) {
        return conversationJpaRepository.findById(conversationId)
            .map(conversation -> conversation.getParticipants()
             .stream()
             .map(UserEntity::getId)
                 .toList())
            .orElse(List.of());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Conversation createConversation(UUID creatorId, Set<UUID> participantIds) {
        Set<UserEntity> participants = userJpaRepository.findAllById(participantIds)
            .stream()
            .collect(Collectors.toSet());

        participants.add(userJpaRepository.findById(creatorId)
            .orElseThrow(() -> new ConversationNotFoundException("Creator not found")));

        ConversationEntity entity = new ConversationEntity();
        entity.setId(UUID.randomUUID());
        entity.setCreatedBy(creatorId);
        entity.setCreatedAt(Instant.now());
        entity.setParticipants(participants);

        ConversationEntity saved = conversationJpaRepository.save(entity);

        return conversationPersistenceMapper.toDomain(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Conversation> findConversationById(UUID conversationId) {
        return conversationJpaRepository.findById(conversationId)
            .map(conversationPersistenceMapper::toDomain);
    }
}
