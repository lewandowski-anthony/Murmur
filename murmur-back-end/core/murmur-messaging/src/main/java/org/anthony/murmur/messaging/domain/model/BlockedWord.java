package org.anthony.murmur.messaging.domain.model;

import java.util.Locale;
import java.util.UUID;
import org.anthony.murmur.messaging.domain.exception.BlockedWordException;
import org.apache.commons.lang3.StringUtils;

public record BlockedWord(
    UUID id,
    String word,
    Locale language,
    String reason
) {

    public BlockedWord {
        if (id == null) {
            throw new BlockedWordException("BlockedWord id cannot be null");
        }
        if (StringUtils.isBlank(word)) {
            throw new BlockedWordException("BlockedWord word cannot be null or empty");
        }
        if (language == null) {
            throw new BlockedWordException("BlockedWord language cannot be null");
        }
        if (StringUtils.isBlank(reason)) {
            throw new BlockedWordException("BlockedWord reason cannot be null or empty");
        }
    }
}
