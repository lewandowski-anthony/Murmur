package org.anthony.murmur.persistence.postgres.repository;


import java.util.UUID;
import org.anthony.murmur.persistence.postgres.entity.MessageEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MessageJpaRepository extends JpaRepository<MessageEntity, UUID> {

    Page<MessageEntity> findAllByConversationIdOrderByTimestampDesc(
        UUID conversationId,
        Pageable pageable
    );
}
