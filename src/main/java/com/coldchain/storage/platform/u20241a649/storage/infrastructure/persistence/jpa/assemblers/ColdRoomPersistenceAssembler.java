package com.coldchain.storage.platform.u20241a649.storage.infrastructure.persistence.jpa.assemblers;

import com.coldchain.storage.platform.u20241a649.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u20241a649.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u20241a649.storage.infrastructure.persistence.jpa.entities.ColdRoomPersistenceEntity;

public final class ColdRoomPersistenceAssembler {

    private ColdRoomPersistenceAssembler() {
    }

    public static ColdRoom toDomainFromPersistence(ColdRoomPersistenceEntity entity) {
        var capacity = new StorageCapacity(entity.getAvailableCapacityAmount(), entity.getAvailableCapacityUnit());
        var coldRoom = new ColdRoom(entity.getRoomCode(), entity.getLocationCode(), capacity, entity.getActiveBookingId());
        coldRoom.setId(entity.getId());
        coldRoom.setVersion(entity.getVersion());
        return coldRoom;
    }

    public static ColdRoomPersistenceEntity toPersistenceFromDomain(ColdRoom coldRoom) {
        var entity = new ColdRoomPersistenceEntity();
        entity.setId(coldRoom.getId());
        entity.setVersion(coldRoom.getVersion());
        entity.setRoomCode(coldRoom.getRoomCode());
        entity.setLocationCode(coldRoom.getLocationCode());
        entity.setAvailableCapacityAmount(coldRoom.getAvailableCapacity().amount());
        entity.setAvailableCapacityUnit(coldRoom.getAvailableCapacity().unit());
        entity.setActiveBookingId(coldRoom.getActiveBookingId());
        return entity;
    }
}
