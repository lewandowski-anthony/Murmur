package org.anthony.murmur.persistence.postgres.adapter;

import java.util.List;
import org.anthony.murmur.persistence.postgres.entity.BlockedWordEntity;
import org.anthony.murmur.persistence.postgres.repository.BlockedWordJpaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
    class BlockedWordAdapterTest {

        @Mock
        private BlockedWordJpaRepository blockedWordJpaRepository;

        @InjectMocks
        private BlockedWordAdapter blockedWordAdapter;

        @Test
        void containsBlockedWord_shouldReturnTrue_whenContentContainsBlockedWord() {
            BlockedWordEntity blockedWord = new BlockedWordEntity();
            blockedWord.setWord("forbidden");

            when(blockedWordJpaRepository.findAll())
                .thenReturn(List.of(blockedWord));

            assertTrue(blockedWordAdapter.containsBlockedWord(
                "This message contains forbidden content"
            ));
        }

        @Test
        void containsBlockedWord_shouldReturnFalse_whenContentDoesNotContainBlockedWord() {
            BlockedWordEntity blockedWord = new BlockedWordEntity();
            blockedWord.setWord("forbidden");

            when(blockedWordJpaRepository.findAll())
                .thenReturn(List.of(blockedWord));

            assertFalse(blockedWordAdapter.containsBlockedWord(
                "This is a valid message"
            ));
        }

        @Test
        void containsBlockedWord_shouldIgnoreCase() {
            BlockedWordEntity blockedWord = new BlockedWordEntity();
            blockedWord.setWord("FORBIDDEN");

            when(blockedWordJpaRepository.findAll())
                .thenReturn(List.of(blockedWord));

            assertTrue(blockedWordAdapter.containsBlockedWord(
                "This message contains Forbidden content"
            ));
        }

        @Test
        void containsBlockedWord_shouldReturnFalse_whenNoBlockedWordsExist() {
            when(blockedWordJpaRepository.findAll()).thenReturn(List.of());

            assertFalse(blockedWordAdapter.containsBlockedWord("Hello world"));
        }

        @Test
        void isBlockedWord_shouldReturnTrue_whenWordExists() {
            when(blockedWordJpaRepository.existsByWordIgnoreCase("forbidden"))
                .thenReturn(true);

            assertTrue(blockedWordAdapter.isBlockedWord("forbidden"));
        }

        @Test
        void isBlockedWord_shouldReturnFalse_whenWordDoesNotExist() {
            when(blockedWordJpaRepository.existsByWordIgnoreCase("hello"))
                .thenReturn(false);

            assertFalse(blockedWordAdapter.isBlockedWord("hello"));
        }

        @Test
        void isBlockedWord_shouldUseCaseInsensitiveRepositoryMethod() {
            when(blockedWordJpaRepository.existsByWordIgnoreCase("FORBIDDEN"))
                .thenReturn(true);

            assertTrue(blockedWordAdapter.isBlockedWord("FORBIDDEN"));

            verify(blockedWordJpaRepository)
                .existsByWordIgnoreCase("FORBIDDEN");
        }
    }
