package org.anthony.murmur.persistence.postgres.adapter;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import org.anthony.murmur.messaging.domain.model.Conversation;
import org.anthony.murmur.messaging.domain.model.Message;
import org.anthony.murmur.persistence.postgres.entity.ConversationEntity;
import org.anthony.murmur.persistence.postgres.entity.UserEntity;
import org.anthony.murmur.persistence.postgres.mapper.ConversationPersistenceMapper;
import org.anthony.murmur.persistence.postgres.repository.ConversationJpaRepository;
import org.anthony.murmur.persistence.postgres.repository.UserJpaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
    class ConversationAdapterTest {

        @Mock
        private ConversationJpaRepository conversationJpaRepository;

        @Mock
        private UserJpaRepository userJpaRepository;

        @Mock
        private ConversationPersistenceMapper conversationPersistenceMapper;

        @InjectMocks
        private ConversationAdapter conversationAdapter;

        @Test
        void conversationExists_shouldReturnTrue_whenConversationExists() {
            UUID conversationId = UUID.randomUUID();

            when(conversationJpaRepository.existsById(conversationId))
                .thenReturn(true);

            assertTrue(conversationAdapter.conversationExists(conversationId));

            verify(conversationJpaRepository).existsById(conversationId);
        }

        @Test
        void conversationExists_shouldReturnFalse_whenConversationDoesNotExist() {
            UUID conversationId = UUID.randomUUID();

            when(conversationJpaRepository.existsById(conversationId))
                .thenReturn(false);

            assertFalse(conversationAdapter.conversationExists(conversationId));
        }

        @Test
        void isUserParticipant_shouldReturnTrue_whenUserIsParticipant() {
            UUID userId = UUID.randomUUID();
            UUID conversationId = UUID.randomUUID();

            when(conversationJpaRepository.existsByIdAndParticipants_Id(
                conversationId,
                userId
            )).thenReturn(true);

            assertTrue(conversationAdapter.isUserParticipant(userId, conversationId));
        }

        @Test
        void isUserParticipant_shouldReturnFalse_whenUserIsNotParticipant() {
            UUID userId = UUID.randomUUID();
            UUID conversationId = UUID.randomUUID();

            when(conversationJpaRepository.existsByIdAndParticipants_Id(
                conversationId,
                userId
            )).thenReturn(false);

            assertFalse(conversationAdapter.isUserParticipant(userId, conversationId));
        }

        @Test
        void getConversationParticipants_shouldReturnParticipantIds_whenConversationExists() {
            UUID conversationId = UUID.randomUUID();
            UUID firstUserId = UUID.randomUUID();
            UUID secondUserId = UUID.randomUUID();

            UserEntity firstUser = new UserEntity();
            firstUser.setId(firstUserId);

            UserEntity secondUser = new UserEntity();
            secondUser.setId(secondUserId);

            ConversationEntity entity = new ConversationEntity();
            entity.setParticipants(Set.of(firstUser, secondUser));

            when(conversationJpaRepository.findById(conversationId))
                .thenReturn(Optional.of(entity));

            List<UUID> result = conversationAdapter.getConversationParticipants(conversationId);

            assertEquals(2, result.size());
            assertTrue(result.containsAll(List.of(firstUserId, secondUserId)));
        }

        @Test
        void getConversationParticipants_shouldReturnEmptyList_whenConversationDoesNotExist() {
            UUID conversationId = UUID.randomUUID();

            when(conversationJpaRepository.findById(conversationId))
                .thenReturn(Optional.empty());

            List<UUID> result = conversationAdapter.getConversationParticipants(conversationId);

            assertNotNull(result);
            assertTrue(result.isEmpty());
        }

        @Test
        void createConversation_shouldSaveAndReturnConversation() {
            UUID creatorId = UUID.randomUUID();
            UUID participantId = UUID.randomUUID();
            UUID conversationId = UUID.randomUUID();

            Set<UUID> participantIds = Set.of(creatorId, participantId);

            UserEntity creator = new UserEntity();
            creator.setId(creatorId);

            UserEntity participant = new UserEntity();
            participant.setId(participantId);

            Set<UserEntity> participants = Set.of(creator, participant);

            ConversationEntity savedEntity = new ConversationEntity();
            savedEntity.setId(conversationId);
            savedEntity.setCreatedBy(creatorId);
            savedEntity.setCreatedAt(Instant.now());
            savedEntity.setParticipants(participants);

            Conversation expected = new Conversation(
                List.of(creatorId, participantId),
                List.of(new Message(UUID.randomUUID(), conversationId, "Hello")),
                conversationId.toString(),
                creatorId,
                savedEntity.getCreatedAt()
            );

            when(userJpaRepository.findAllById(participantIds))
                .thenReturn(List.of(creator, participant));

            when(conversationJpaRepository.save(any(ConversationEntity.class)))
                .thenReturn(savedEntity);

            when(conversationPersistenceMapper.toDomain(savedEntity))
                .thenReturn(expected);

            Conversation result = conversationAdapter.createConversation(
                creatorId,
                participantIds
            );

            assertEquals(expected, result);

            verify(userJpaRepository).findAllById(participantIds);
            verify(conversationJpaRepository).save(any(ConversationEntity.class));
            verify(conversationPersistenceMapper).toDomain(savedEntity);
        }
    }
