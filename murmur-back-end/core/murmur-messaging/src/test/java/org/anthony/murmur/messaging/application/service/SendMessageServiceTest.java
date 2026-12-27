
package org.anthony.murmur.messaging.application.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.UUID;

import org.anthony.murmur.messaging.application.port.in.MessageModerationUseCase;
import org.anthony.murmur.messaging.application.port.out.ConversationOutputPort;
import org.anthony.murmur.messaging.application.port.out.MessageOutputPort;
import org.anthony.murmur.messaging.application.port.out.UserMessageOutputPort;
import org.anthony.murmur.messaging.domain.exception.MessageException;
import org.anthony.murmur.messaging.domain.model.Message;
import org.anthony.murmur.messaging.domain.model.ModerationResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
    class SendMessageServiceTest {

        @Mock
        private MessageOutputPort messageOutputPort;

        @Mock
        private UserMessageOutputPort userMessageRepository;

        @Mock
        private ConversationOutputPort conversationOutputPort;

        @Mock
        private MessageModerationUseCase moderationUseCase;

        @InjectMocks
        private SendMessageService sendMessageService;

        private UUID senderId;
        private UUID conversationId;
        private String content;

        @BeforeEach
        void setUp() {
            senderId = UUID.randomUUID();
            conversationId = UUID.randomUUID();
            content = "Hello, how are you?";
        }

        @Test
        void shouldSendMessageSuccessfully() {
            when(userMessageRepository.senderExists(senderId)).thenReturn(true);
            when(conversationOutputPort.conversationExists(conversationId)).thenReturn(true);
            when(conversationOutputPort.isUserParticipant(senderId, conversationId)).thenReturn(true);
            when(moderationUseCase.moderateMessage(content))
                .thenReturn(new ModerationResult(true, null));

            sendMessageService.sendMessage(senderId, conversationId, content);

            verify(userMessageRepository).senderExists(senderId);
            verify(conversationOutputPort).conversationExists(conversationId);
            verify(conversationOutputPort).isUserParticipant(senderId, conversationId);
            verify(moderationUseCase).moderateMessage(content);
            verify(messageOutputPort).saveMessage(any(Message.class));
        }

        @Test
        void shouldThrowExceptionWhenSenderDoesNotExist() {
            when(userMessageRepository.senderExists(senderId)).thenReturn(false);

            assertThrows(
                MessageException.class,
                () -> sendMessageService.sendMessage(senderId, conversationId, content)
            );

            verifyNoInteractions(conversationOutputPort, moderationUseCase, messageOutputPort);
        }

        @Test
        void shouldThrowExceptionWhenConversationDoesNotExist() {
            when(userMessageRepository.senderExists(senderId)).thenReturn(true);
            when(conversationOutputPort.conversationExists(conversationId)).thenReturn(false);

            assertThrows(
                MessageException.class,
                () -> sendMessageService.sendMessage(senderId, conversationId, content)
            );

            verify(conversationOutputPort).conversationExists(conversationId);
            verify(conversationOutputPort, never()).isUserParticipant(any(), any());
            verifyNoInteractions(moderationUseCase, messageOutputPort);
        }

        @Test
        void shouldThrowExceptionWhenSenderIsNotParticipant() {
            when(userMessageRepository.senderExists(senderId)).thenReturn(true);
            when(conversationOutputPort.conversationExists(conversationId)).thenReturn(true);
            when(conversationOutputPort.isUserParticipant(senderId, conversationId)).thenReturn(false);

            assertThrows(
                MessageException.class,
                () -> sendMessageService.sendMessage(senderId, conversationId, content)
            );

            verify(moderationUseCase, never()).moderateMessage(anyString());
            verifyNoInteractions(messageOutputPort);
        }

        @Test
        void shouldThrowExceptionWhenModerationRejectsMessage() {
            when(userMessageRepository.senderExists(senderId)).thenReturn(true);
            when(conversationOutputPort.conversationExists(conversationId)).thenReturn(true);
            when(conversationOutputPort.isUserParticipant(senderId, conversationId)).thenReturn(true);
            when(moderationUseCase.moderateMessage(content))
                .thenReturn(new ModerationResult(false, "Message contains prohibited content"));

            assertThrows(
                MessageException.class,
                () -> sendMessageService.sendMessage(senderId, conversationId, content)
            );

            verify(moderationUseCase).moderateMessage(content);
            verifyNoInteractions(messageOutputPort);
        }
    }
