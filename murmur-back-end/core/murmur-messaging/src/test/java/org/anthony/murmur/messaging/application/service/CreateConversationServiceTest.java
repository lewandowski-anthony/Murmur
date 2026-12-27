
package org.anthony.murmur.messaging.application.service;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import java.util.Set;
import java.util.UUID;

import org.anthony.murmur.messaging.application.port.out.ConversationOutputPort;
import org.anthony.murmur.messaging.application.port.out.UserMessageOutputPort;
import org.anthony.murmur.messaging.domain.exception.ConversationException;
import org.anthony.murmur.messaging.domain.model.Conversation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CreateConversationServiceTest {

    @Mock
    private UserMessageOutputPort userMessageOutputPort;

    @Mock
    private ConversationOutputPort conversationOutputPort;

    @InjectMocks
    private CreateConversationService createConversationService;

    private UUID creatorId;
    private UUID participantId;

    @BeforeEach
    void setUp() {
        creatorId = UUID.randomUUID();
        participantId = UUID.randomUUID();
    }

    @Test
    void shouldCreateConversationWhenAllUsersExist() {

        // Arrange
        Set<UUID> participants = Set.of(creatorId, participantId);
        Conversation expectedConversation = mock(Conversation.class);

        when(userMessageOutputPort.senderExists(creatorId))
            .thenReturn(true);

        when(userMessageOutputPort.senderExists(participantId))
            .thenReturn(true);

        when(conversationOutputPort.createConversation(creatorId, participants))
            .thenReturn(expectedConversation);

        Conversation result = createConversationService
            .createConversation(creatorId, participants);

        assertSame(expectedConversation, result);

        verify(conversationOutputPort)
            .createConversation(creatorId, participants);
    }

    @Test
    void shouldThrowExceptionWhenCreatorDoesNotExist() {

        // Arrange
        Set<UUID> participants = Set.of(creatorId, participantId);

        when(userMessageOutputPort.senderExists(creatorId))
            .thenReturn(false);

        assertThrows(
            ConversationException.class,
            () -> createConversationService.createConversation(
                creatorId, participants
            )
        );

        verify(conversationOutputPort, never())
            .createConversation(any(), any());
    }

    @Test
    void shouldThrowExceptionWhenParticipantDoesNotExist() {

        // Arrange
        Set<UUID> participants = Set.of(creatorId, participantId);

        when(userMessageOutputPort.senderExists(creatorId))
            .thenReturn(true);

        when(userMessageOutputPort.senderExists(participantId))
            .thenReturn(false);

        assertThrows(
            ConversationException.class,
            () -> createConversationService.createConversation(
                creatorId, participants
            )
        );

        verify(conversationOutputPort, never())
            .createConversation(any(), any());
    }
}
