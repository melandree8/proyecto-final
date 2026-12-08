package org.fleetio.platform.u202116018.maintenance.domain.model.valueobjects;

import java.time.LocalDateTime;

public record RequestedAt(LocalDateTime value) {

    public RequestedAt {
        if (value == null) {
            throw new IllegalArgumentException("validation.requestedAt.required");
        }
        if (value.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("validation.requestedAt.future");
        }
    }

    public LocalDateTime getValue() {
        return value;
    }


}
