package org.astrosim.simulation;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class SimpleSimulationPlannerTest {

    private final SimulationPlanner planner =
            new SimpleSimulationPlanner();

    @Test
    void returnsPlanContainingOriginalRequest() {
        SimulationRequest request =
                SimulationTestData.request();

        SimulationPlan plan =
                planner.plan(request);

        assertNotNull(plan);
        assertSame(request, plan.request());
    }

    @Test
    void rejectsNullRequest() {
        assertThrows(
                NullPointerException.class,
                () -> planner.plan(null));
    }
}
