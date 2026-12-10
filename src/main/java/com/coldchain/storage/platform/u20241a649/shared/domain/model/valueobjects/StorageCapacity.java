package com.coldchain.storage.platform.u20241a649.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record StorageCapacity(BigDecimal amount, CapacityUnit unit) {

    private static final BigDecimal MAX_AMOUNT = new BigDecimal("9999999999999.99");

    public StorageCapacity {
        if (amount == null) {
            throw new IllegalArgumentException("capacity.amount.required");
        }
        if (unit == null) {
            throw new IllegalArgumentException("capacity.unit.required");
        }
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("capacity.amount.negative");
        }
        if (amount.stripTrailingZeros().scale() > 2 || amount.compareTo(MAX_AMOUNT) > 0) {
            throw new IllegalArgumentException("capacity.amount.format");
        }
        amount = amount.setScale(2, RoundingMode.UNNECESSARY);
    }

    public StorageCapacity subtract(StorageCapacity other) {
        if (other == null) {
            throw new IllegalArgumentException("capacity.amount.required");
        }
        if (unit != other.unit) {
            throw new IllegalArgumentException("capacity.unit.mismatch");
        }
        var rest = amount.subtract(other.amount);
        if (rest.signum() < 0) {
            throw new IllegalArgumentException("capacity.insufficient");
        }
        return new StorageCapacity(rest, unit);
    }
}
