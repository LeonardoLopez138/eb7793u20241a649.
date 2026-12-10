package com.coldchain.storage.platform.u20241a649.storage.domain.repositories;

import com.coldchain.storage.platform.u20241a649.storage.domain.model.aggregates.StorageBooking;

public interface StorageBookingRepository {

    StorageBooking save(StorageBooking storageBooking);
}
