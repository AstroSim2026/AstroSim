package org.astrosim.simulation;

import org.astrosim.entity.EntityId;
import org.astrosim.math.Vector3;
import org.astrosim.space.SpatialPosition;
import org.astrosim.space.SpatialReferenceFrame;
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
        Snapshot snapshot = new Snapshot(SimulationTestData.createDescriptor(), List.of(
                new EntitySnapshot(
                        EntityId.create(), new SpatialPosition(new Vector3(1.0, 2.0, 3.0),
                        new SpatialReferenceFrame("requester_frame")))));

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
        Snapshot snapshot = new Snapshot(SimulationTestData.createDescriptor(), List.of(
                new EntitySnapshot(
                        EntityId.create(), new SpatialPosition(new Vector3(1.0, 2.0, 3.0),
                        new SpatialReferenceFrame("requester_frame")))));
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
                    return new Snapshot(SimulationTestData.createDescriptor(), List.of(
                            new EntitySnapshot(EntityId.create(),
                                    new SpatialPosition(new Vector3(1.0, 2.0, 3.0),
                                            new SpatialReferenceFrame("requester_frame")))));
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
