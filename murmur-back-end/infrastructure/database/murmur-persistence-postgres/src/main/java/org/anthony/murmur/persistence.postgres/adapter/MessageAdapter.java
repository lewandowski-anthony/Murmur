package org.anthony.murmur.persistence.postgres.adapter;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import lombok.RequiredArgsConstructor;

import org.anthony.murmur.messaging.application.port.out.MessageOutputPort;
import org.anthony.murmur.messaging.domain.model.Message;
import org.anthony.murmur.messaging.domain.model.PageQuery;
import org.anthony.murmur.messaging.domain.model.PageResult;
import org.anthony.murmur.persistence.postgres.entity.MessageEntity;
import org.anthony.murmur.persistence.postgres.mapper.MessagePersistenceMapper;
import org.anthony.murmur.persistence.postgres.repository.MessageJpaRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class MessageAdapter implements MessageOutputPort {

    private final MessageJpaRepository messageJpaRepository;
    private final MessagePersistenceMapper messagePersistenceMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Message saveMessage(Message message) {
        return messagePersistenceMapper.toDomain(messageJpaRepository.save(messagePersistenceMapper.toEntity(message)));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResult<Message> findMessagesByConversationId(
        UUID conversationId,
        PageQuery pageQuery
    ) {
        Pageable pageable = PageRequest.of(
            pageQuery.page(),
            pageQuery.size()
        );

        Page<MessageEntity> result =
            messageJpaRepository.findAllByConversationIdOrderByTimestampDesc(
                conversationId,
                pageable
            );

        return new PageResult<>(
            result.getContent()
            .stream()
            .map(messagePersistenceMapper::toDomain)
            .toList(),
            result.getNumber(),
            result.getSize(),
            result.getTotalElements(),
            result.getTotalPages()
        );
    }

    @Override
    public Optional<Message> findMessageById(UUID messageId) {
        return messageJpaRepository.findById(messageId)
            .map(messagePersistenceMapper::toDomain);
    }

}
