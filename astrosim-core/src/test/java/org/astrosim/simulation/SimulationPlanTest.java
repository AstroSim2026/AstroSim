package org.astrosim.simulation;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class SimulationPlanTest {

    @Test
    void preservesOriginalRequest() {
        SimulationRequest request =
                SimulationTestData.request();

        SimulationPlan plan =
                new SimulationPlan(request);

        assertSame(request, plan.request());
    }

    @Test
    void rejectsNullRequest() {
        assertThrows(
                NullPointerException.class,
                () -> new SimulationPlan(null));
    }
}
