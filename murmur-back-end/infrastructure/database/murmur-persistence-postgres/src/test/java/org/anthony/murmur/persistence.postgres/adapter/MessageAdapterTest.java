
package org.anthony.murmur.persistence.postgres.adapter;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.anthony.murmur.messaging.domain.model.Message;
import org.anthony.murmur.messaging.domain.model.PageQuery;
import org.anthony.murmur.messaging.domain.model.PageResult;
import org.anthony.murmur.persistence.postgres.entity.MessageEntity;
import org.anthony.murmur.persistence.postgres.mapper.MessagePersistenceMapper;
import org.anthony.murmur.persistence.postgres.repository.MessageJpaRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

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

            Optional<Message> result =
                messageAdapter.findMessageById(messageId);

            assertTrue(result.isPresent());
            assertEquals(expected, result.get());

            verify(messagePersistenceMapper).toDomain(entity);
        }

        @Test
        void findMessageById_shouldReturnEmpty_whenMessageDoesNotExist() {
            UUID messageId = UUID.randomUUID();

            when(messageJpaRepository.findById(messageId))
                .thenReturn(Optional.empty());

            Optional<Message> result =
                messageAdapter.findMessageById(messageId);

            assertFalse(result.isPresent());
        }

        @Test
        void findMessagesByConversationId_shouldReturnPaginatedMessages() {
            UUID conversationId = UUID.randomUUID();

            PageQuery pageQuery = new PageQuery(0, 2);
            Pageable pageable = PageRequest.of(0, 2);

            MessageEntity firstEntity = new MessageEntity();
            MessageEntity secondEntity = new MessageEntity();

            Message firstMessage = new Message(
                UUID.randomUUID(),
                UUID.randomUUID(),
                conversationId,
                "First message",
                2000L
            );

            Message secondMessage = new Message(
                UUID.randomUUID(),
                UUID.randomUUID(),
                conversationId,
                "Second message",
                1000L
            );

            Page<MessageEntity> entityPage = new PageImpl<>(
                List.of(firstEntity, secondEntity),
                pageable,
                5
            );

            when(messageJpaRepository
                 .findAllByConversationIdOrderByTimestampDesc(
                     conversationId,
                     pageable
                 ))
                .thenReturn(entityPage);

            when(messagePersistenceMapper.toDomain(firstEntity))
                .thenReturn(firstMessage);

            when(messagePersistenceMapper.toDomain(secondEntity))
                .thenReturn(secondMessage);

            PageResult<Message> result =
                messageAdapter.findMessagesByConversationId(
                    conversationId,
                    pageQuery
                );

            assertEquals(2, result.content().size());
            assertEquals(firstMessage, result.content().get(0));
            assertEquals(secondMessage, result.content().get(1));

            assertEquals(0, result.page());
            assertEquals(2, result.size());
            assertEquals(5, result.totalElements());
            assertEquals(3, result.totalPages());

            verify(messageJpaRepository)
                .findAllByConversationIdOrderByTimestampDesc(
                    conversationId,
                    pageable
                );

            verify(messagePersistenceMapper).toDomain(firstEntity);
            verify(messagePersistenceMapper).toDomain(secondEntity);
        }

        @Test
        void findMessagesByConversationId_shouldReturnEmptyPage_whenNoMessagesExist() {
            UUID conversationId = UUID.randomUUID();

            PageQuery pageQuery = new PageQuery(0, 50);
            Pageable pageable = PageRequest.of(0, 50);

            Page<MessageEntity> emptyPage = new PageImpl<>(
                List.of(),
                pageable,
                0
            );

            when(messageJpaRepository
                 .findAllByConversationIdOrderByTimestampDesc(
                     conversationId,
                     pageable
                 ))
                .thenReturn(emptyPage);

            PageResult<Message> result =
                messageAdapter.findMessagesByConversationId(
                    conversationId,
                    pageQuery
                );

            assertTrue(result.content().isEmpty());
            assertEquals(0, result.totalElements());
            assertEquals(0, result.totalPages());
        }
    }
