package org.astrosim.simulation;

/**
 * Produces a plan for satisfying a simulation request.
 *
 * <p>A planner may analyse, estimate, divide, distribute or negotiate
 * work, but it must not alter the original request.</p>
 */
public interface SimulationPlanner {

    /**
     * Produces a simulation plan for the supplied request.
     *
     * @param request request to plan
     * @return proposed simulation plan
     */
    SimulationPlan plan(SimulationRequest request);
}
