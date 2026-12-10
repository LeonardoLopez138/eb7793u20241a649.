package com.coldchain.storage.platform.u20241a649.storage.interfaces.rest.transform;

import com.coldchain.storage.platform.u20241a649.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u20241a649.storage.interfaces.rest.resources.ColdRoomResource;

public final class ColdRoomResourceFromEntityAssembler {
    private ColdRoomResourceFromEntityAssembler() {
    }
    public static ColdRoomResource toResourceFromEntity(ColdRoom entity) {
        return new ColdRoomResource(entity.getId(), entity.getRoomCode(), entity.getLocationCode(),
                entity.getAvailableCapacity(), entity.getActiveBookingId(), entity.getRoomStatus().name());
    }
}
