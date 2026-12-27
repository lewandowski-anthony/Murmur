
package org.anthony.murmur.messaging.domain.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ModerationResultTest {

    @Test
    void shouldCreateApprovedResultWithoutReason() {
        ModerationResult result = new ModerationResult(true, null);

        assertTrue(result.approved());
        assertNull(result.reason());
    }

    @Test
    void shouldCreateRejectedResultWithReason() {
        String reason = "Message contains prohibited content";

        ModerationResult result = new ModerationResult(false, reason);

        assertFalse(result.approved());
        assertEquals(reason, result.reason());
    }

    @Test
    void shouldThrowExceptionWhenRejectedReasonIsNull() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new ModerationResult(false, null)
        );
    }

    @Test
    void shouldThrowExceptionWhenRejectedReasonIsEmpty() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new ModerationResult(false, "")
        );
    }

    @Test
    void shouldThrowExceptionWhenRejectedReasonIsBlank() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new ModerationResult(false, "   ")
        );
    }

    @Test
    void shouldThrowExceptionWhenApprovedResultHasReason() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new ModerationResult(true, "Some reason")
        );
    }

    @Test
    void shouldThrowExceptionWhenApprovedResultHasBlankReason() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new ModerationResult(true, "   ")
        );
    }
}
