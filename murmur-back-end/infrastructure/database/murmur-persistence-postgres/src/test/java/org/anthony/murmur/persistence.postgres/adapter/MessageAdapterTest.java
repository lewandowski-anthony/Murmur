package org.anthony.murmur.persistence.postgres.adapter;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.anthony.murmur.messaging.domain.model.Message;
import org.anthony.murmur.persistence.postgres.entity.MessageEntity;
import org.anthony.murmur.persistence.postgres.mapper.MessagePersistenceMapper;
import org.anthony.murmur.persistence.postgres.repository.MessageJpaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
    class MessageAdapterTest {

        @Mock
        private MessageJpaRepository messageJpaRepository;

        @Mock
        private MessagePersistenceMapper messagePersistenceMapper;

        @InjectMocks
        private MessageAdapter messageAdapter;

        @Test
        void saveMessage_shouldSaveMessage() {
            Message message = new Message(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                "Hello world",
                System.currentTimeMillis()
            );

            MessageEntity entity = new MessageEntity();

            when(messagePersistenceMapper.toEntity(message))
                .thenReturn(entity);

            messageAdapter.saveMessage(message);

            verify(messagePersistenceMapper).toEntity(message);
            verify(messageJpaRepository).save(entity);
        }

        @Test
        void findMessageById_shouldReturnMessage_whenMessageExists() {
            UUID messageId = UUID.randomUUID();

            MessageEntity entity = new MessageEntity();

            Message expected = new Message(
                messageId,
                UUID.randomUUID(),
                UUID.randomUUID(),
                "Hello world",
                System.currentTimeMillis()
            );

            when(messageJpaRepository.findById(messageId))
                .thenReturn(Optional.of(entity));

            when(messagePersistenceMapper.toDomain(entity))
                .thenReturn(expected);

            Optional<Message> result = messageAdapter.findMessageById(messageId);

            assertTrue(result.isPresent());
            assertEquals(expected, result.get());

            verify(messagePersistenceMapper).toDomain(entity);
        }

        @Test
        void findMessageById_shouldReturnEmpty_whenMessageDoesNotExist() {
            UUID messageId = UUID.randomUUID();

            when(messageJpaRepository.findById(messageId))
                .thenReturn(Optional.empty());

            Optional<Message> result = messageAdapter.findMessageById(messageId);

            assertFalse(result.isPresent());
        }

        @Test
        void findMessagesByConversationId_shouldReturnMessages() {
            UUID conversationId = UUID.randomUUID();

            MessageEntity firstEntity = new MessageEntity();
            MessageEntity secondEntity = new MessageEntity();

            Message firstMessage = new Message(
                UUID.randomUUID(),
                UUID.randomUUID(),
                conversationId,
                "First message",
                1000L
            );

            Message secondMessage = new Message(
                UUID.randomUUID(),
                UUID.randomUUID(),
                conversationId,
                "Second message",
                2000L
            );

            when(messageJpaRepository.findAllByConversationIdOrderByTimestampDesc(
                conversationId
            )).thenReturn(List.of(firstEntity, secondEntity));

            when(messagePersistenceMapper.toDomain(firstEntity))
                .thenReturn(firstMessage);

            when(messagePersistenceMapper.toDomain(secondEntity))
                .thenReturn(secondMessage);

            List<Message> result = messageAdapter.findMessagesByConversationId(conversationId);

            assertEquals(2, result.size());
            assertEquals(firstMessage, result.get(0));
            assertEquals(secondMessage, result.get(1));

            verify(messagePersistenceMapper).toDomain(firstEntity);
            verify(messagePersistenceMapper).toDomain(secondEntity);
        }

        @Test
        void findMessagesByConversationId_shouldReturnEmptyList_whenNoMessagesExist() {
            UUID conversationId = UUID.randomUUID();

            when(messageJpaRepository.findAllByConversationIdOrderByTimestampDesc(
                conversationId
            )).thenReturn(List.of());

            List<Message> result = messageAdapter.findMessagesByConversationId(conversationId);

            assertTrue(result.isEmpty());
        }
    }
