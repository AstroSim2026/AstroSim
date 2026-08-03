package org.astrosim.core;

import java.util.Objects;

/**
 * Calculated state of one AstroSim entity within one snapshot.
 *
 * @param entityId identity of the represented entity
 */
public record EntitySnapshot(EntityId entityId) {

    public EntitySnapshot {
        Objects.requireNonNull(entityId, "entityId");
    }
}
