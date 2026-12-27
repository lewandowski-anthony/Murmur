package org.anthony.murmur.persistence.postgres.adapter;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.anthony.murmur.messaging.application.port.out.UserMessageOutputPort;
import org.anthony.murmur.persistence.postgres.repository.UserJpaRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserMessageAdapter implements UserMessageOutputPort {

    private final UserJpaRepository userJpaRepository;

    @Override
    public boolean senderExists(UUID senderId) {
        return userJpaRepository.existsById(senderId);
    }
}