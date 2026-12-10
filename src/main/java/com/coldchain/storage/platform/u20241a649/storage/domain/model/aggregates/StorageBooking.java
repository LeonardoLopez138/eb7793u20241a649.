package com.coldchain.storage.platform.u20241a649.storage.domain.model.aggregates;

import com.coldchain.storage.platform.u20241a649.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.coldchain.storage.platform.u20241a649.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u20241a649.storage.domain.model.events.StorageBookingCreatedEvent;
import com.coldchain.storage.platform.u20241a649.storage.domain.model.valueobjects.BookingStatus;
import com.coldchain.storage.platform.u20241a649.storage.domain.model.valueobjects.RoomId;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.regex.Pattern;

@Getter
public class StorageBooking extends AbstractDomainAggregateRoot<StorageBooking> {

    private static final Pattern CUSTOMER_CODE_FORMAT = Pattern.compile("[A-Z]{3}\\d{3}");

    private static final ZoneId BUSINESS_ZONE = ZoneId.of("America/Lima");

    @Setter
    private Long id;

    private final RoomId roomId;

    private final String customerCode;

    private final StorageCapacity requestedCapacity;

    private final BookingStatus bookingStatus;

    private final LocalDateTime requestedAt;

    public StorageBooking(RoomId roomId, String customerCode, StorageCapacity requestedCapacity, LocalDateTime requestedAt) {
        this(roomId, customerCode, requestedCapacity, BookingStatus.PENDING, requestedAt);
    }

    public StorageBooking(RoomId roomId, String customerCode, StorageCapacity requestedCapacity,
                          BookingStatus bookingStatus, LocalDateTime requestedAt) {
        if (roomId == null) {
            throw new IllegalArgumentException("Room id is required");
        }
        if (customerCode == null || !CUSTOMER_CODE_FORMAT.matcher(customerCode).matches()) {
            throw new IllegalArgumentException("Customer code must have 3 uppercase letters followed by 3 digits");
        }
        if (requestedCapacity == null || requestedCapacity.amount().signum() <= 0) {
            throw new IllegalArgumentException("Requested capacity must be greater than zero");
        }
        if (bookingStatus == null) {
            throw new IllegalArgumentException("Booking status is required");
        }
        if (requestedAt == null || requestedAt.isAfter(LocalDateTime.now(BUSINESS_ZONE))) {
            throw new IllegalArgumentException("Requested date is required and cannot be in the future");
        }
        this.roomId = roomId;
        this.customerCode = customerCode;
        this.requestedCapacity = requestedCapacity;
        this.bookingStatus = bookingStatus;
        this.requestedAt = requestedAt;
    }

    public void onCreated() {
        if (id == null) {
            throw new IllegalStateException("Booking id is must be generated before publishing the event");
        }
        registerDomainEvent(new StorageBookingCreatedEvent(roomId, id, requestedCapacity, requestedAt));
    }
}