package org.anthony.murmur.messaging.application.port.in;

import java.util.UUID;
import org.anthony.murmur.messaging.domain.model.ModerationResult;

public interface MessageModerationUseCase {

    ModerationResult moderateMessage(String content);

    ModerationResult moderateMessage(UUID messageId);
}
