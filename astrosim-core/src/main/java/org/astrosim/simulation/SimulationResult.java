package org.astrosim.simulation;

import java.util.Objects;

/**
 * Successful outcome of running a simulation plan.
 *
 * @param plan exact plan that was run
 * @param snapshot exact snapshot produced by the execution target
 * @param statistics measured execution statistics
 */
public record SimulationResult(
        SimulationPlan plan,
        Snapshot snapshot,
        SimulationStatistics statistics) {

    public SimulationResult {
        Objects.requireNonNull(plan, "plan");
        Objects.requireNonNull(snapshot, "snapshot");
        Objects.requireNonNull(statistics, "statistics");
    }
}
