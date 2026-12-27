package org.anthony.murmur.persistence.postgres.adapter;

import java.util.Locale;
import lombok.RequiredArgsConstructor;
import org.anthony.murmur.messaging.application.port.out.BlockedWordOutputPort;
import org.anthony.murmur.persistence.postgres.entity.BlockedWordEntity;
import org.anthony.murmur.persistence.postgres.repository.BlockedWordJpaRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BlockedWordAdapter implements BlockedWordOutputPort {

    private final BlockedWordJpaRepository blockedWordJpaRepository;

    @Override
    public boolean containsBlockedWord(String content) {
        String normalizedContent = content.toLowerCase(Locale.ROOT);

        return blockedWordJpaRepository.findAll()
            .stream()
            .map(BlockedWordEntity::getWord)
            .map(word -> word.toLowerCase(Locale.ROOT))
            .anyMatch(normalizedContent::contains);
    }

    @Override
    public boolean isBlockedWord(String word) {
        return blockedWordJpaRepository.existsByWordIgnoreCase(word);
    }
}
