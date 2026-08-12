package org.astrosim.entity;

import java.util.Objects;

/**
 * Persistent identity anchor for a physical entity in an AstroSim universe.
 *
 * <p>Time-varying physical characteristics such as position, mass,
 * dimensions and other calculated or observed state do not belong to
 * this identity object. They are represented by snapshots.</p>
 *
 * @param entityId permanent internal identity of the entity
 */
public record PhysicalEntity(
        EntityId entityId) {

    public PhysicalEntity {
        Objects.requireNonNull(entityId, "entityId");
    }
}
