package com.coldchain.storage.platform.u20241a649.storage.application.commands;

import com.coldchain.storage.platform.u20241a649.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u20241a649.storage.domain.model.valueobjects.RoomId;

import java.nio.channels.FileLockInterruptionException;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record CreateStorageBookingCommand(RoomId roomId, String customerCode, StorageCapacity requestedCapacity,
                                          LocalDateTime requestedAt) {

    public CreateStorageBookingCommand {
        if (roomId == null) {
            throw new IllegalArgumentException("Room id is required");
        }
        if (customerCode == null || customerCode.isBlank()) {
            throw new IllegalArgumentException("Room id is required");
        }
        if (requestedCapacity == null) {
            throw new IllegalArgumentException("Requested capacity is required");
        }
        if (requestedAt == null) {
            throw new IllegalArgumentException("Requested date is required");
        }
    }
}
