package org.fleetio.platform.u202116018.fleet.infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Maps the service measurements stored with each vehicle.
 * @author Mel Andree Orellana Rodriguez
 */
@Embeddable
@Getter
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ServiceMetricsEmbeddable {
    @Column(nullable = false)
    private LocalDate lastMaintenanceDate;
    @Column(nullable = false)
    private long lastServiceMileage;
    @Column(nullable = false)
    private int serviceInterval;
    @Column(nullable = false)
    private int conditionScore;
}
