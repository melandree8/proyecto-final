package org.fleetio.platform.u202116018.fleet.infrastructure.persistence.jpa.adapters;

import lombok.RequiredArgsConstructor;
import org.fleetio.platform.u202116018.fleet.domain.model.aggregates.Vehicle;
import org.fleetio.platform.u202116018.fleet.domain.model.valueobjects.LicensePlate;
import org.fleetio.platform.u202116018.fleet.domain.repositories.VehicleRepository;
import org.fleetio.platform.u202116018.fleet.infrastructure.persistence.jpa.assemblers.VehiclePersistenceAssembler;
import org.fleetio.platform.u202116018.fleet.infrastructure.persistence.jpa.entities.VehiclePersistenceEntity;
import org.fleetio.platform.u202116018.fleet.infrastructure.persistence.jpa.repositories.VehiclePersistenceRepository;
import org.springframework.data.domain.Sort;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Implements the vehicle domain repository using Spring Data JPA.
 * @author Mel Andree Orellana Rodriguez
 */
@Repository
@RequiredArgsConstructor
public class VehicleRepositoryImpl implements VehicleRepository {
    private final VehiclePersistenceRepository repository;

    @Override
    public Optional<Vehicle> findById(long id) {
        return repository.findById(id).map(VehiclePersistenceAssembler::toDomain);
    }

    @Override
    public List<Vehicle> findAll() {
        return repository.findAll(Sort.by("id")).stream().map(VehiclePersistenceAssembler::toDomain).toList();
    }

    @Override
    public boolean existsByLicensePlate(LicensePlate licensePlate) {
        return repository.existsByLicensePlate(licensePlate.value());
    }

    @Override
    @Transactional
    public Vehicle save(Vehicle vehicle) {
        var entity = new VehiclePersistenceEntity();
        if (vehicle.getId() != null) {
            entity = repository.findById(vehicle.getId()).orElseThrow(() ->
                    new ObjectOptimisticLockingFailureException(VehiclePersistenceEntity.class, vehicle.getId()));
            if (!Objects.equals(vehicle.getVersion(), entity.getVersion())) {
                throw new ObjectOptimisticLockingFailureException(VehiclePersistenceEntity.class, vehicle.getId());
            }
        }
        VehiclePersistenceAssembler.copyState(vehicle, entity);
        return VehiclePersistenceAssembler.toDomain(repository.saveAndFlush(entity));
    }
}
