
package org.anthony.murmur.messaging.domain.model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.anthony.murmur.messaging.domain.exception.ConversationException;
import org.junit.jupiter.api.Test;

class ConversationTest {

    @Test
    void shouldCreateConversationWhenRequiredFieldsAreValid() {
        List<UUID> participantIds = List.of(UUID.randomUUID(), UUID.randomUUID());
        List<Message> messages = List.of(new Message(UUID.randomUUID(), UUID.randomUUID(), "Hello"));
        String conversationId = UUID.randomUUID().toString();
        UUID createdBy = UUID.randomUUID();
        Instant createdAt = Instant.now();

        Conversation conversation = new Conversation(
            participantIds,
            conversationId,
            createdBy,
            createdAt
        );

        assertEquals(participantIds, conversation.participantIds());
        assertEquals(conversationId, conversation.conversationId());
        assertEquals(createdBy, conversation.createdBy());
        assertEquals(createdAt, conversation.createdAt());
    }

    @Test
    void shouldThrowExceptionWhenParticipantIdsAreNull() {
        assertThrows(
            ConversationException.class,
            () -> new Conversation(
                null, UUID.randomUUID().toString(),
                UUID.randomUUID(), Instant.now()
            )
        );
    }

    @Test
    void shouldThrowExceptionWhenParticipantIdsAreEmpty() {
        assertThrows(
            ConversationException.class,
            () -> new Conversation(
                List.of(), UUID.randomUUID().toString(),
                UUID.randomUUID(), Instant.now()
            )
        );
    }

    @Test
    void shouldThrowExceptionWhenConversationIdIsNull() {
        assertThrows(
            ConversationException.class,
            () -> new Conversation(
                List.of(UUID.randomUUID()),null,
                UUID.randomUUID(), Instant.now()
            )
        );
    }

    @Test
    void shouldThrowExceptionWhenConversationIdIsBlank() {
        assertThrows(
            ConversationException.class,
            () -> new Conversation(
                List.of(UUID.randomUUID()), "   ",
                UUID.randomUUID(), Instant.now()
            )
        );
    }
}
