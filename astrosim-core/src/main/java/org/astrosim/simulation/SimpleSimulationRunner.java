package org.astrosim.simulation;

import java.util.Objects;

/**
 * Runs one simulation plan against one execution target and measures
 * its real processing time.
 */
public final class SimpleSimulationRunner
        implements SimulationRunner {

    private final SimulationExecutionTarget executionTarget;

    public SimpleSimulationRunner(
            SimulationExecutionTarget executionTarget) {

        this.executionTarget =
                Objects.requireNonNull(
                        executionTarget,
                        "executionTarget");
    }

    /**
     * Delegates the exact plan to the execution target and records the
     * time spent obtaining the resulting snapshot.
     *
     * @param plan plan to run
     * @return result containing the exact plan and returned snapshot
     */
    @Override
    public SimulationResult run(
            SimulationPlan plan) {

        Objects.requireNonNull(plan, "plan");

        long startedAt = System.nanoTime();

        Snapshot snapshot =
                executionTarget.execute(plan);

        long processingNanoseconds =
                System.nanoTime() - startedAt;

        Objects.requireNonNull(
                snapshot,
                "executionTarget returned null snapshot");

        return new SimulationResult(
                plan,
                snapshot,
                new SimulationStatistics(
                        processingNanoseconds));
    }
}
