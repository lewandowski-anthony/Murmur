
package org.anthony.murmur.messaging.application.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;
import java.util.UUID;

import org.anthony.murmur.messaging.application.port.out.BlockedWordOutputPort;
import org.anthony.murmur.messaging.application.port.out.MessageOutputPort;
import org.anthony.murmur.messaging.domain.model.Message;
import org.anthony.murmur.messaging.domain.model.ModerationResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
    class MessageModerationServiceTest {

        @Mock
        private MessageOutputPort messageOutput;

        @Mock
        private BlockedWordOutputPort blockedWordOutputPort;

        @InjectMocks
        private MessageModerationService moderationService;

        @Test
        void shouldRejectBlankMessage() {
            ModerationResult result = moderationService.moderateMessage("   ");

            assertFalse(result.approved());
            assertEquals("Message cannot be empty", result.reason());

            verifyNoInteractions(blockedWordOutputPort);
        }

        @Test
        void shouldRejectMessageContainingBlockedWord() {
            when(blockedWordOutputPort.containsBlockedWord("bad message"))
                .thenReturn(true);

            ModerationResult result =
                moderationService.moderateMessage("Bad message");

            assertFalse(result.approved());
            assertEquals("Message contains prohibited content", result.reason());

            verify(blockedWordOutputPort).containsBlockedWord("bad message");
        }

        @Test
        void shouldApproveMessageWithoutBlockedWords() {
            when(blockedWordOutputPort.containsBlockedWord("hello world"))
                .thenReturn(false);

            ModerationResult result =
                moderationService.moderateMessage("Hello world");

            assertTrue(result.approved());
            assertNull(result.reason());

            verify(blockedWordOutputPort).containsBlockedWord("hello world");
        }

        @Test
        void shouldModerateExistingMessageById() {
            UUID messageId = UUID.randomUUID();

            Message message = mock(Message.class);
            when(message.content()).thenReturn("Hello world");

            when(messageOutput.findMessageById(messageId))
                .thenReturn(Optional.of(message));

            when(blockedWordOutputPort.containsBlockedWord("hello world"))
                .thenReturn(false);

            ModerationResult result =
                moderationService.moderateMessage(messageId);

            assertTrue(result.approved());
            assertNull(result.reason());

            verify(messageOutput).findMessageById(messageId);
            verify(blockedWordOutputPort).containsBlockedWord("hello world");
        }

        @Test
        void shouldRejectExistingMessageContainingBlockedWord() {
            UUID messageId = UUID.randomUUID();

            Message message = mock(Message.class);
            when(message.content()).thenReturn("Bad message");

            when(messageOutput.findMessageById(messageId))
                .thenReturn(Optional.of(message));

            when(blockedWordOutputPort.containsBlockedWord("bad message"))
                .thenReturn(true);

            ModerationResult result =
                moderationService.moderateMessage(messageId);

            assertFalse(result.approved());
            assertEquals("Message contains prohibited content", result.reason());
        }

        @Test
        void shouldRejectUnknownMessageId() {
            UUID messageId = UUID.randomUUID();

            when(messageOutput.findMessageById(messageId))
                .thenReturn(Optional.empty());

            ModerationResult result =
                moderationService.moderateMessage(messageId);

            assertFalse(result.approved());
            assertEquals("Message not found", result.reason());

            verifyNoInteractions(blockedWordOutputPort);
        }
    }
