package org.astrosim.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SimulationResultTest {

    @Test
    void preservesPlanSnapshotAndStatistics() {
        SimulationPlan plan =
                new SimulationPlan(
                        SimulationTestData.request());
        Snapshot snapshot = new Snapshot();
        SimulationStatistics statistics =
                new SimulationStatistics(123L);

        SimulationResult result =
                new SimulationResult(
                        plan,
                        snapshot,
                        statistics);

        assertSame(plan, result.plan());
        assertSame(snapshot, result.snapshot());
        assertSame(statistics, result.statistics());
    }

    @Test
    void rejectsNullPlan() {
        Snapshot snapshot = new Snapshot();
        SimulationStatistics statistics =
                new SimulationStatistics(123L);

        assertThrows(
                NullPointerException.class,
                () -> new SimulationResult(
                        null,
                        snapshot,
                        statistics));
    }

    @Test
    void rejectsNullSnapshot() {
        SimulationPlan plan =
                new SimulationPlan(
                        SimulationTestData.request());
        SimulationStatistics statistics =
                new SimulationStatistics(123L);

        assertThrows(
                NullPointerException.class,
                () -> new SimulationResult(
                        plan,
                        null,
                        statistics));
    }

    @Test
    void rejectsNullStatistics() {
        SimulationPlan plan =
                new SimulationPlan(
                        SimulationTestData.request());
        Snapshot snapshot = new Snapshot();

        assertThrows(
                NullPointerException.class,
                () -> new SimulationResult(
                        plan,
                        snapshot,
                        null));
    }
}
