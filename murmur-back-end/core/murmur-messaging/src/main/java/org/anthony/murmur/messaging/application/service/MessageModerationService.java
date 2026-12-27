package org.anthony.murmur.messaging.application.service;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.anthony.murmur.messaging.application.port.in.MessageModerationUseCase;
import org.anthony.murmur.messaging.application.port.out.BlockedWordOutputPort;
import org.anthony.murmur.messaging.application.port.out.MessageOutputPort;
import org.anthony.murmur.messaging.domain.model.Message;
import org.anthony.murmur.messaging.domain.model.ModerationResult;

import java.util.List;
import org.apache.commons.lang3.StringUtils;

@RequiredArgsConstructor
public class MessageModerationService implements MessageModerationUseCase {

    private final MessageOutputPort messageOutput;
    private final BlockedWordOutputPort blockedWordOutputPort;

    @Override
    public ModerationResult moderateMessage(String content) {

        if (StringUtils.isBlank(content)) {
            return new ModerationResult(false, "Message cannot be empty");
        }

        String normalizedContent = content.toLowerCase();

        if (blockedWordOutputPort.containsBlockedWord(normalizedContent)) {
            return new ModerationResult(
                false,
                "Message contains prohibited content"
            );
        }

        return new ModerationResult(true, null);
    }

    @Override
    public ModerationResult moderateMessage(UUID messageId) {
        return messageOutput.findMessageById(messageId)
            .map(message -> moderateMessage(message.content()))
            .orElseGet(() -> new ModerationResult(false, "Message not found"));
    }
}
