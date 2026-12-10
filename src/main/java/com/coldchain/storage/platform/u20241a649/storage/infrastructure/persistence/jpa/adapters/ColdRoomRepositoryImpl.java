package com.coldchain.storage.platform.u20241a649.storage.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.platform.u20241a649.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u20241a649.storage.domain.repositories.ColdRoomRepository;
import com.coldchain.storage.platform.u20241a649.storage.infrastructure.persistence.jpa.assemblers.ColdRoomPersistenceAssembler;
import com.coldchain.storage.platform.u20241a649.storage.infrastructure.persistence.jpa.repositories.ColdRoomPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ColdRoomRepositoryImpl implements ColdRoomRepository {

    private final ColdRoomPersistenceRepository coldRoomPersistenceRepository;

    public ColdRoomRepositoryImpl(ColdRoomPersistenceRepository coldRoomPersistenceRepository) {
        this.coldRoomPersistenceRepository = coldRoomPersistenceRepository;
    }
    @Override
    public List<ColdRoom> findAll() {
        return coldRoomPersistenceRepository.findAll().stream()
                .map(ColdRoomPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }
    @Override
    public Optional<ColdRoom> findById(Long id) {
        return coldRoomPersistenceRepository.findById(id)
                .map(ColdRoomPersistenceAssembler::toDomainFromPersistence);
    }
    @Override
    public ColdRoom save(ColdRoom coldRoom) {
        var entity = ColdRoomPersistenceAssembler.toPersistenceFromDomain(coldRoom);
        var saved = coldRoomPersistenceRepository.save(entity);
        return ColdRoomPersistenceAssembler.toDomainFromPersistence(saved);
    }
    @Override
    public long count() {
        return coldRoomPersistenceRepository.count();
    }
}