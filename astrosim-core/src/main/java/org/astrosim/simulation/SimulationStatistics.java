package org.astrosim.simulation;

/**
 * Measurable processing characteristics of a simulation.
 *
 * <p>The same value type can later describe predicted statistics in a
 * simulation plan and actual statistics in a simulation result.</p>
 *
 * @param processingNanoseconds real processing time in nanoseconds
 */
public record SimulationStatistics(
        long processingNanoseconds) {

    public SimulationStatistics {
        if (processingNanoseconds < 0L) {
            throw new IllegalArgumentException(
                    "Processing time must not be negative");
        }
    }
}
