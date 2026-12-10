package com.coldchain.storage.platform.u20241a649.storage.infrastructure.persistence.jpa.repositories;

import com.coldchain.storage.platform.u20241a649.storage.infrastructure.persistence.jpa.entities.ColdRoomPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ColdRoomPersistenceRepository extends JpaRepository<ColdRoomPersistenceEntity, Long> {

}
