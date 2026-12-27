package org.anthony.murmur.persistence.postgres.adapter;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.anthony.murmur.messaging.application.port.out.MessageOutputPort;
import org.anthony.murmur.messaging.domain.model.Message;
import org.anthony.murmur.persistence.postgres.mapper.MessagePersistenceMapper;
import org.anthony.murmur.persistence.postgres.repository.MessageJpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class MessageAdapter implements MessageOutputPort {

    private final MessageJpaRepository messageJpaRepository;
    private final MessagePersistenceMapper messagePersistenceMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveMessage(Message message) {
        messageJpaRepository.save(
            messagePersistenceMapper.toEntity(message)
        );
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Message> findMessageById(UUID messageId) {
        return messageJpaRepository.findById(messageId)
            .map(messagePersistenceMapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Message> findMessagesByConversationId(UUID conversationId) {
        return messageJpaRepository
            .findAllByConversationIdOrderByTimestampDesc(conversationId)
            .stream()
            .map(messagePersistenceMapper::toDomain)
            .toList();
    }
}
