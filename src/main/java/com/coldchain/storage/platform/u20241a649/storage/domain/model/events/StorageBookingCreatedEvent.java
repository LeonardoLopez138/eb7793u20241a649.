package com.coldchain.storage.platform.u20241a649.storage.domain.model.events;

import com.coldchain.storage.platform.u20241a649.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u20241a649.storage.domain.model.valueobjects.RoomId;

import java.time.LocalDateTime;

public record StorageBookingCreatedEvent(RoomId roomId, Long bookingId, StorageCapacity requestedCapacity,
                                         LocalDateTime requestedAt) {
}
