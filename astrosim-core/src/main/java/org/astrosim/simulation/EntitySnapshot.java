package org.astrosim.simulation;

import org.astrosim.entity.EntityId;
import org.astrosim.space.SpatialPosition;

import java.util.Objects;

/**
 * Calculated state of one AstroSim entity within one snapshot.
 *
 * <p>The snapshot descriptor supplies the shared simulation time and
 * request context. The entity snapshot supplies state specific to this
 * entity.</p>
 *
 * @param entityId identity of the represented entity
 * @param position position of the entity in a defined reference frame
 */
public record EntitySnapshot(
        EntityId entityId,
        SpatialPosition position) {

    public EntitySnapshot {
        Objects.requireNonNull(entityId, "entityId");
        Objects.requireNonNull(position, "position");
    }
}
