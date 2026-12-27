package org.anthony.murmur.persistence.postgres.repository;

import java.util.List;
import java.util.UUID;
import org.anthony.murmur.persistence.postgres.entity.MessageEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MessageJpaRepository extends JpaRepository<MessageEntity, UUID> {

    List<MessageEntity> findAllByConversationIdOrderByTimestampDesc(
        UUID conversationId
    );
}
