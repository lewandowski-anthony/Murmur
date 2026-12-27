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

    List<BlockedWordEntity> findAllByLanguage(String language);

    Optional<BlockedWordEntity> findByWordAndLanguage(String word);

    boolean existsByWordIgnoreCase(String word);
}
