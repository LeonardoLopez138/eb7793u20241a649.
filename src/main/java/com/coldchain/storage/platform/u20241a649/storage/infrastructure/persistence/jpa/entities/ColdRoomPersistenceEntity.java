package com.coldchain.storage.platform.u20241a649.storage.infrastructure.persistence.jpa.entities;

import com.coldchain.storage.platform.u20241a649.shared.domain.model.valueobjects.CapacityUnit;
import com.coldchain.storage.platform.u20241a649.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "cold_rooms")
public class ColdRoomPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false, unique = true, length = 9)
    private String roomCode;

    @Column(nullable = false)
    private String locationCode;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal availableCapacityAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 3)
    private CapacityUnit availableCapacityUnit;

    private Long activeBookingId;

    @Version
    private Long version;
}
