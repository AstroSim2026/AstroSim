package org.astrosim.core;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SimulationResultTest {

    @Test
    void preservesPlanSnapshotAndStatistics() {
        SimulationPlan plan =
                new SimulationPlan(
                        SimulationTestData.request());
        Snapshot snapshot = SimulationTestData.createSnapshot(SimulationTestData.createDescriptor(), List.of(
                new EntitySnapshot(
                        EntityId.create())));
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
        Snapshot snapshot = SimulationTestData.createSnapshot(SimulationTestData.createDescriptor(), List.of(
                new EntitySnapshot(
                        EntityId.create())));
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
        Snapshot snapshot = SimulationTestData.createSnapshot(SimulationTestData.createDescriptor(), List.of(
                new EntitySnapshot(
                        EntityId.create())));

        assertThrows(
                NullPointerException.class,
                () -> new SimulationResult(
                        plan,
                        snapshot,
                        null));
    }
}
