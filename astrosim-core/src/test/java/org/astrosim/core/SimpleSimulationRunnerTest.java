package org.astrosim.core;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SimpleSimulationRunnerTest {

    @Test
    void returnsResultContainingExactPlanAndSnapshot() {
        SimulationPlan plan =
                new SimulationPlan(
                        SimulationTestData.request());
        Snapshot snapshot = SimulationTestData.createSnapshot(SimulationTestData.createDescriptor(), List.of(
                new EntitySnapshot(
                        EntityId.create())));

        SimulationExecutionTarget executionTarget =
                ignoredPlan -> snapshot;
        SimulationRunner runner =
                new SimpleSimulationRunner(
                        executionTarget);

        SimulationResult result =
                runner.run(plan);

        assertSame(plan, result.plan());
        assertSame(snapshot, result.snapshot());
        assertTrue(
                result.statistics()
                        .processingNanoseconds() >= 0L);
    }

    @Test
    void delegatesExactPlanOnce() {
        SimulationPlan plan =
                new SimulationPlan(
                        SimulationTestData.request());
        Snapshot snapshot = SimulationTestData.createSnapshot(SimulationTestData.createDescriptor(), List.of(
                new EntitySnapshot(
                        EntityId.create())));
        AtomicInteger executionCount =
                new AtomicInteger();

        SimulationExecutionTarget executionTarget =
                suppliedPlan -> {
                    assertSame(plan, suppliedPlan);
                    executionCount.incrementAndGet();
                    return snapshot;
                };

        SimulationRunner runner =
                new SimpleSimulationRunner(
                        executionTarget);

        runner.run(plan);

        assertSame(1, executionCount.get());
    }

    @Test
    void rejectsNullExecutionTarget() {
        assertThrows(
                NullPointerException.class,
                () -> new SimpleSimulationRunner(null));
    }

    @Test
    void rejectsNullPlanWithoutInvokingTarget() {
        AtomicInteger executionCount =
                new AtomicInteger();

        SimulationExecutionTarget executionTarget =
                ignoredPlan -> {
                    executionCount.incrementAndGet();
                    return SimulationTestData.createSnapshot(SimulationTestData.createDescriptor(), List.of(
                            new EntitySnapshot(
                                    EntityId.create())));
                };

        SimulationRunner runner =
                new SimpleSimulationRunner(
                        executionTarget);

        assertThrows(
                NullPointerException.class,
                () -> runner.run(null));

        assertSame(0, executionCount.get());
    }

    @Test
    void rejectsNullSnapshotReturnedByTarget() {
        SimulationPlan plan =
                new SimulationPlan(
                        SimulationTestData.request());
        SimulationExecutionTarget executionTarget =
                ignoredPlan -> null;
        SimulationRunner runner =
                new SimpleSimulationRunner(
                        executionTarget);

        assertThrows(
                NullPointerException.class,
                () -> runner.run(plan));
    }

}
