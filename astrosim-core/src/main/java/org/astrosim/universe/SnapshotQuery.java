package org.astrosim.universe;

import java.util.Objects;

import org.astrosim.entity.PhysicalEntity;
import org.astrosim.space.SimulationSpatialResolution;
import org.astrosim.time.SimulationTemporalResolution;
import org.astrosim.time.SimulationTimeDuration;

/**
 * Describes the snapshot knowledge required for a physical entity.
 *
 * <p>Entity identity and required resolutions are hard eligibility criteria.
 * Target time is currently query context only; it will later contribute to
 * ranking candidate snapshots rather than excluding snapshots merely because
 * they represent a different time.</p>
 *
 * @param entity physical entity used as the knowledge anchor
 * @param targetTime simulation time for which knowledge is ultimately required
 * @param requiredTemporalResolution coarsest acceptable temporal resolution
 * @param requiredSpatialResolution coarsest acceptable spatial resolution
 */
public record SnapshotQuery(
        PhysicalEntity entity,
        SimulationTimeDuration targetTime,
        SimulationTemporalResolution requiredTemporalResolution,
        SimulationSpatialResolution requiredSpatialResolution) {

    public SnapshotQuery {
        Objects.requireNonNull(entity, "entity");
        Objects.requireNonNull(targetTime, "targetTime");
        Objects.requireNonNull(
                requiredTemporalResolution,
                "requiredTemporalResolution");
        Objects.requireNonNull(
                requiredSpatialResolution,
                "requiredSpatialResolution");
    }
}
