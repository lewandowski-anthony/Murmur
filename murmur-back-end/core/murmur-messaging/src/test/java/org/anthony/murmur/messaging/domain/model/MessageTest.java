
package org.anthony.murmur.messaging.domain.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.UUID;

import org.anthony.murmur.messaging.domain.exception.MessageException;
import org.junit.jupiter.api.Test;

class MessageTest {

    @Test
    void shouldCreateMessageWhenAllFieldsAreValid() {
        UUID id = UUID.randomUUID();
        UUID senderId = UUID.randomUUID();
        UUID conversationId = UUID.randomUUID();
        String content = "Hello Murmur!";
        long timestamp = System.currentTimeMillis();

        Message message = new Message(
            id,
            senderId,
            conversationId,
            content,
            timestamp
        );

        assertEquals(id, message.id());
        assertEquals(senderId, message.senderId());
        assertEquals(conversationId, message.conversationId());
        assertEquals(content, message.content());
        assertEquals(timestamp, message.timestamp());
    }

    @Test
    void shouldCreateMessageWithGeneratedIdAndTimestamp() {
        UUID senderId = UUID.randomUUID();
        UUID conversationId = UUID.randomUUID();

        long beforeCreation = System.currentTimeMillis();

        Message message = new Message(senderId, conversationId, "Hello!");

        long afterCreation = System.currentTimeMillis();

        assertNotNull(message.id());
        assertEquals(senderId, message.senderId());
        assertEquals(conversationId, message.conversationId());
        assertEquals("Hello!", message.content());

        assertTrue(message.timestamp() >= beforeCreation);
        assertTrue(message.timestamp() <= afterCreation);
    }

    @Test
    void shouldThrowExceptionWhenIdIsNull() {
        assertThrows(
            MessageException.class,
            () -> new Message(
                null, UUID.randomUUID(), UUID.randomUUID(),
                "Hello!", System.currentTimeMillis()
            )
        );
    }

    @Test
    void shouldThrowExceptionWhenSenderIdIsNull() {
        assertThrows(
            MessageException.class,
            () -> new Message(
                UUID.randomUUID(), null, UUID.randomUUID(),
                "Hello!", System.currentTimeMillis()
            )
        );
    }

    @Test
    void shouldThrowExceptionWhenConversationIdIsNull() {
        assertThrows(
            MessageException.class,
            () -> new Message(
                UUID.randomUUID(), UUID.randomUUID(), null,
                "Hello!", System.currentTimeMillis()
            )
        );
    }

    @Test
    void shouldThrowExceptionWhenContentIsNull() {
        assertThrows(
            MessageException.class,
            () -> new Message(
                UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(),
                null, System.currentTimeMillis()
            )
        );
    }

    @Test
    void shouldThrowExceptionWhenContentIsEmpty() {
        assertThrows(
            MessageException.class,
            () -> new Message(
                UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(),
                "", System.currentTimeMillis()
            )
        );
    }

    @Test
    void shouldThrowExceptionWhenTimestampIsNegative() {
        assertThrows(
            MessageException.class,
            () -> new Message(
                UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(),
                "Hello!", -1L
            )
        );
    }
}
