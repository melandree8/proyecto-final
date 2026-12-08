package org.fleetio.platform.u202116018.maintenance.infrastructure.persistence.jpa.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;
import org.fleetio.platform.u202116018.maintenance.domain.model.valueobjects.MaintenanceType;
import org.fleetio.platform.u202116018.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;

import java.time.LocalDateTime;

/**
 * Maps stored maintenance requests with auditing and a vehicle identifier.
 * @author Mel Andree Orellana Rodriguez
 */
@Entity(name = "MaintenanceRequest")
@Getter
@Setter
public class MaintenanceRequestPersistenceEntity extends AuditableAbstractPersistenceEntity {
    @Column(nullable = false)
    private Long vehicleId;
    @Column(nullable = false)
    private int serviceMileage;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private MaintenanceType maintenanceType;
    @Column(nullable = false)
    private LocalDateTime requestedAt;
}
