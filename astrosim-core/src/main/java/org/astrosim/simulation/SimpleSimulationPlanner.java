package org.astrosim.simulation;

import java.util.Objects;

/**
 * Produces the simplest valid simulation plan by preserving the supplied
 * request unchanged.
 */
public final class SimpleSimulationPlanner
        implements SimulationPlanner {

    /**
     * Wraps the supplied request in a minimal simulation plan.
     *
     * @param request request to plan
     * @return plan containing the exact supplied request instance
     */
    @Override
    public SimulationPlan plan(
            SimulationRequest request) {

        Objects.requireNonNull(request, "request");

        return new SimulationPlan(request);
    }
}
