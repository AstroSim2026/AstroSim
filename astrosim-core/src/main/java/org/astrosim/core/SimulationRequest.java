package org.astrosim.core;

import java.util.Objects;

/**
 * Describes the result requested from a simulation.
 *
 * <p>The request records what the caller requires. Planning may describe
 * or divide the work needed to satisfy it, but must not alter this request.</p>
 */
public record SimulationRequest(
        SimulationTimeDuration time,
        SimulationTemporalResolution temporalResolution,
        AngularSpatialRegion spatialRegion,
        SimulationSpatialResolution spatialResolution) {

    public SimulationRequest {
        Objects.requireNonNull(time, "time");
        Objects.requireNonNull(temporalResolution, "temporalResolution");
        Objects.requireNonNull(spatialRegion, "spatialRegion");
        Objects.requireNonNull(spatialResolution, "spatialResolution");
    }
}
