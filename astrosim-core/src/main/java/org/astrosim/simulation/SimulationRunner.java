package org.astrosim.simulation;

/**
 * Coordinates execution of a simulation plan and reports its result.
 */
public interface SimulationRunner {

    /**
     * Runs the supplied plan.
     *
     * @param plan plan to run
     * @return successful simulation result
     */
    SimulationResult run(SimulationPlan plan);
}
