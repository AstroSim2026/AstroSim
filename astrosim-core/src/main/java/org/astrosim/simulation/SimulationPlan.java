package org.astrosim.simulation;

import java.util.Objects;

/**
 * Describes a proposed means of satisfying a simulation request.
 *
 * <p>The initial plan preserves the original request unchanged. Further
 * planning information can be added as planner behaviour evolves.</p>
 *
 * @param request original simulation request
 */
public record SimulationPlan(
        SimulationRequest request) {

    public SimulationPlan {
        Objects.requireNonNull(request, "request");
    }
}
