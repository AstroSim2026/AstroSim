package org.astrosim.simulation;

/**
 * Capability able to satisfy an agreed simulation plan.
 *
 * <p>The target hides Universe-specific negotiation, local or
 * distributed processing, caching and any other execution mechanism
 * from the simulation runner.</p>
 */
@FunctionalInterface
public interface SimulationExecutionTarget {

    /**
     * Executes the supplied plan and returns its resulting snapshot.
     *
     * @param plan agreed simulation plan
     * @return snapshot satisfying the plan
     */
    Snapshot execute(SimulationPlan plan);
}
