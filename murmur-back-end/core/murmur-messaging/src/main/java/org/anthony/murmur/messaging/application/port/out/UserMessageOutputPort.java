package org.anthony.murmur.messaging.application.port.out;

import java.util.UUID;

public interface UserMessageOutputPort {

    boolean senderExists(UUID senderId);
}
