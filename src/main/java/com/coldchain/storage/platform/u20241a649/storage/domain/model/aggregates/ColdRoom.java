package com.coldchain.storage.platform.u20241a649.storage.domain.model.aggregates;

import com.coldchain.storage.platform.u20241a649.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.coldchain.storage.platform.u20241a649.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u20241a649.storage.domain.model.valueobjects.RoomStatus;
import lombok.Getter;
import lombok.Setter;

import java.util.regex.Pattern;

@Getter
public class ColdRoom extends AbstractDomainAggregateRoot<ColdRoom> {

    private static final Pattern ROOM_CODE_FORMAT = Pattern.compile("CC-\\d{6}");

    @Setter
    private Long id;

    @Setter
    private Long version;

    private final String roomCode;

    private final String locationCode;

    private StorageCapacity availableCapacity;

    private Long activeBookingId;

    public ColdRoom(String roomCode, String locationCode, StorageCapacity availableCapacity) {
        this(roomCode, locationCode, availableCapacity, null);
    }

    public ColdRoom(String roomCode, String locationCode, StorageCapacity availableCapacity, Long activeBookingId) {
        if (roomCode == null || !ROOM_CODE_FORMAT.matcher(roomCode).matches()) {
            throw new IllegalArgumentException("Room code must have the format CC-XXXXXX");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("Location code is required");
        }
        if (availableCapacity == null) {
            throw new IllegalArgumentException("Capacity amount is required");
        }
        this.roomCode = roomCode;
        this.locationCode = locationCode;
        this.availableCapacity = availableCapacity;
        this.activeBookingId = activeBookingId;
    }

    public RoomStatus getRoomStatus() {
        var hasSpace = availableCapacity.amount().signum() > 0;
        return hasSpace && activeBookingId == null ? RoomStatus.AVAILABLE : RoomStatus.UNAVAILABLE;
    }

    public boolean isEligibleForBooking() {
        return getRoomStatus() == RoomStatus.AVAILABLE;
    }

    public boolean hasActiveBooking(Long bookingId) {
        return bookingId != null && bookingId.equals(activeBookingId);
    }

    public void assignBooking(Long bookingId, StorageCapacity requestedCapacity) {
        if (bookingId == null || bookingId <= 0) {
            throw new IllegalArgumentException("Booking id must be a positive number");
        }
        if (!isEligibleForBooking()) {
            throw new IllegalStateException("Cold room is not available");
        }
        var remaining = availableCapacity.subtract(requestedCapacity);
        this.availableCapacity = remaining;
        this.activeBookingId = bookingId;
    }
}
