package org.fleetio.platform.u202116018.fleet.domain.model.valueobjects;

import java.util.regex.Pattern;

/**
 * Identifies a vehicle by its registered license plate.
 * @param value three uppercase letters followed by a hyphen and three digits
 * @author Mel Andree Orellana Rodriguez
 */
public record LicensePlate(String value) {
    private static final Pattern LICENSE_PLATE_PATTERN = Pattern.compile("[A-Z]{3}-[0-9]{3}");

    public LicensePlate {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("validation.vehicle.license-plate.blank");
        }
        if (!LICENSE_PLATE_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("validation.vehicle.license-plate.format");
        }
    }

    /** @return input in its canonical registration format */
    public String getValue() {
        return value;
    }
}
