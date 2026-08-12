package org.astrosim.entity;

import java.util.Objects;
import java.util.UUID;

/**
 * Permanent internal identity of an AstroSim entity.
 *
 * @param value UUID value
 */
public record EntityId(UUID value) {

    public EntityId {
        Objects.requireNonNull(value, "value");
    }

    public static EntityId create() {
        return new EntityId(UUID.randomUUID());
    }
}
