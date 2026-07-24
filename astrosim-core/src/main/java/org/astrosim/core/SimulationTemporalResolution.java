package org.astrosim.core;

import java.util.Objects;

/**
 * Represents the smallest time displacement distinguishable by a simulation
 * result.
 *
 * <p>A smaller positive duration represents a finer temporal resolution.</p>
 */
public record SimulationTemporalResolution(
        SimulationTimeDuration duration) {

    public SimulationTemporalResolution {
        Objects.requireNonNull(duration, "duration");

        if (duration.compareTo(SimulationTimeDuration.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Simulation temporal resolution must be greater than zero");
        }
    }

    public boolean satisfies(SimulationTemporalResolution requested) {
        Objects.requireNonNull(requested, "requested");

        return duration.compareTo(requested.duration) <= 0;
    }

    public boolean isFinerThan(SimulationTemporalResolution other) {
        Objects.requireNonNull(other, "other");

        return duration.compareTo(other.duration) < 0;
    }

    public boolean isCoarserThan(SimulationTemporalResolution other) {
        Objects.requireNonNull(other, "other");

        return duration.compareTo(other.duration) > 0;
    }
}
