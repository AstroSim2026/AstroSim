package org.astrosim.simulation;

import org.astrosim.entity.EntityId;
import org.astrosim.math.Vector3;
import org.astrosim.space.SpatialPosition;
import org.astrosim.space.SpatialReferenceFrame;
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
        Snapshot snapshot = new Snapshot(SimulationTestData.createDescriptor(), List.of(
                new EntitySnapshot(
                        EntityId.create(), new SpatialPosition(new Vector3(1.0, 2.0, 3.0),
                        new SpatialReferenceFrame("requester_frame")))));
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
        Snapshot snapshot = new Snapshot(SimulationTestData.createDescriptor(), List.of(
                new EntitySnapshot(
                        EntityId.create(), new SpatialPosition(new Vector3(2.0, 3.0, 4.0),
                        new SpatialReferenceFrame("requester_frame")))));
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
        Snapshot snapshot = new Snapshot(SimulationTestData.createDescriptor(), List.of(
                new EntitySnapshot(
                        EntityId.create(), new SpatialPosition(new Vector3(3.0, 4.0, 5.0),
                        new SpatialReferenceFrame("requester_frame")))));

        assertThrows(
                NullPointerException.class,
                () -> new SimulationResult(
                        plan,
                        snapshot,
                        null));
    }
}
