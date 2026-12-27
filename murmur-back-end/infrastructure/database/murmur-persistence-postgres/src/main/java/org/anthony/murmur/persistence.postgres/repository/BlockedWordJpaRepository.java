package org.anthony.murmur.persistence.postgres.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.anthony.murmur.persistence.postgres.entity.BlockedWordEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlockedWordJpaRepository
        extends JpaRepository<BlockedWordEntity, UUID> {

    Optional<BlockedWordEntity> findByWord(String word);

    boolean existsByWordIgnoreCase(String word);
}
