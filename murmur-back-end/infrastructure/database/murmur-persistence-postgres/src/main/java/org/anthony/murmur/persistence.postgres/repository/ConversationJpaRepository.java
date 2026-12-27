package org.anthony.murmur.persistence.postgres.repository;

import java.util.UUID;
import org.anthony.murmur.persistence.postgres.entity.ConversationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConversationJpaRepository
        extends JpaRepository<ConversationEntity, UUID> {

    boolean existsByIdAndParticipants_Id(UUID conversationId, UUID userId);
}
