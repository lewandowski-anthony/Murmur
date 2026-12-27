
package org.anthony.murmur.messaging.domain.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Locale;
import java.util.UUID;

import org.anthony.murmur.messaging.domain.exception.BlockedWordException;
import org.junit.jupiter.api.Test;

class BlockedWordTest {

    @Test
    void shouldCreateBlockedWordWhenAllFieldsAreValid() {
        UUID id = UUID.randomUUID();
        String word = "example";
        Locale language = Locale.ENGLISH;
        String reason = "Prohibited content";

        BlockedWord blockedWord = new BlockedWord(id, word, language, reason);

        assertEquals(id, blockedWord.id());
        assertEquals(word, blockedWord.word());
        assertEquals(language, blockedWord.language());
        assertEquals(reason, blockedWord.reason());
    }

    @Test
    void shouldThrowExceptionWhenIdIsNull() {
        assertThrows(
            BlockedWordException.class,
            () -> new BlockedWord(null, "example", Locale.ENGLISH, "Prohibited content")
        );
    }

    @Test
    void shouldThrowExceptionWhenWordIsNull() {
        assertThrows(
            BlockedWordException.class,
            () -> new BlockedWord(UUID.randomUUID(), null, Locale.ENGLISH, "Prohibited content")
        );
    }

    @Test
    void shouldThrowExceptionWhenWordIsBlank() {
        assertThrows(
            BlockedWordException.class,
            () -> new BlockedWord(UUID.randomUUID(), "   ", Locale.ENGLISH, "Prohibited content")
        );
    }

    @Test
    void shouldThrowExceptionWhenLanguageIsNull() {
        assertThrows(
            BlockedWordException.class,
            () -> new BlockedWord(UUID.randomUUID(), "example", null, "Prohibited content")
        );
    }

    @Test
    void shouldThrowExceptionWhenReasonIsNull() {
        assertThrows(
            BlockedWordException.class,
            () -> new BlockedWord(UUID.randomUUID(), "example", Locale.ENGLISH, null)
        );
    }

    @Test
    void shouldThrowExceptionWhenReasonIsBlank() {
        assertThrows(
            BlockedWordException.class,
            () -> new BlockedWord(UUID.randomUUID(), "example", Locale.ENGLISH, "   ")
        );
    }
}
