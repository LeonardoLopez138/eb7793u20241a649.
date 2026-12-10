package com.coldchain.storage.platform.u20241a649.storage.interfaces.rest.resources;

import com.coldchain.storage.platform.u20241a649.shared.domain.model.valueobjects.StorageCapacity;
public record ColdRoomResource(Long id, String roomCode, String locationCode, StorageCapacity availableCapacity,
                               Long activeBookingId, String roomStatus) {
}