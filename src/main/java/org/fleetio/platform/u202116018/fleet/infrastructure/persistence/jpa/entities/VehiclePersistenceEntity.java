package org.fleetio.platform.u202116018.fleet.infrastructure.persistence.jpa.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;
import org.fleetio.platform.u202116018.fleet.infrastructure.persistence.jpa.embeddables.ServiceMetricsEmbeddable;
import org.fleetio.platform.u202116018.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;

/**
 * Stores a vehicle and its latest service details using the shared JPA naming strategy.
 * @author Mel Andree Orellana Rodriguez
 */
@Entity(name = "Vehicle")
@Getter
@Setter
public class VehiclePersistenceEntity extends AuditableAbstractPersistenceEntity {
    @Column(nullable = false, unique = true, length = 7)
    private String licensePlate;
    @Column(nullable = false)
    private String model;
    @Column(nullable = false)
    private int currentMileage;
    @Embedded
    private ServiceMetricsEmbeddable serviceMetrics;
    @Version
    private Long version;
}
