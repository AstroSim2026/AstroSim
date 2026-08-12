package org.astrosim.space;

import java.util.Objects;

/**
 * Represents the smallest angular separation that a simulation result
 * must distinguish.
 *
 * <p>A smaller positive angular distance represents a finer spatial
 * resolution.</p>
 */
public record SimulationSpatialResolution(
        AngularDistance angularDistance) {

    public SimulationSpatialResolution {
        Objects.requireNonNull(angularDistance, "angularDistance");

        if (angularDistance.compareTo(AngularDistance.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Simulation spatial resolution must be greater than zero");
        }
    }

    public boolean satisfies(SimulationSpatialResolution requested) {
        Objects.requireNonNull(requested, "requested");
        return angularDistance.compareTo(requested.angularDistance) <= 0;
    }

    public boolean isFinerThan(SimulationSpatialResolution other) {
        Objects.requireNonNull(other, "other");
        return angularDistance.compareTo(other.angularDistance) < 0;
    }

    public boolean isCoarserThan(SimulationSpatialResolution other) {
        Objects.requireNonNull(other, "other");
        return angularDistance.compareTo(other.angularDistance) > 0;
    }
}
