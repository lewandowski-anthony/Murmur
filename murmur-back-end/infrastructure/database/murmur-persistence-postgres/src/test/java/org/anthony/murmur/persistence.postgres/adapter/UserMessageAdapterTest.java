package org.anthony.murmur.persistence.postgres.adapter;

import java.util.UUID;
import org.anthony.murmur.persistence.postgres.repository.UserJpaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
    class UserMessageAdapterTest {

        @Mock
        private UserJpaRepository userJpaRepository;

        @InjectMocks
        private UserMessageAdapter userMessageAdapter;

        @Test
        void senderExists_shouldReturnTrue_whenSenderExists() {
            UUID senderId = UUID.randomUUID();

            when(userJpaRepository.existsById(senderId))
                .thenReturn(true);

            assertTrue(userMessageAdapter.senderExists(senderId));

            verify(userJpaRepository).existsById(senderId);
        }

        @Test
        void senderExists_shouldReturnFalse_whenSenderDoesNotExist() {
            UUID senderId = UUID.randomUUID();

            when(userJpaRepository.existsById(senderId))
                .thenReturn(false);

            assertFalse(userMessageAdapter.senderExists(senderId));

            verify(userJpaRepository).existsById(senderId);
        }
    }
