package org.astrosim.universe;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.List;

import org.astrosim.entity.EntityId;
import org.astrosim.entity.PhysicalEntity;
import org.astrosim.math.Vector3;
import org.astrosim.simulation.EntitySnapshot;
import org.astrosim.simulation.SimulationRequest;
import org.astrosim.simulation.Snapshot;
import org.astrosim.simulation.SnapshotDescriptor;
import org.astrosim.space.AngularDistance;
import org.astrosim.space.AngularDistanceUnit;
import org.astrosim.space.AngularSpatialRegion;
import org.astrosim.space.SimulationSpatialResolution;
import org.astrosim.space.SpatialDirection;
import org.astrosim.space.SpatialPosition;
import org.astrosim.space.SpatialReferenceFrame;
import org.astrosim.time.SimulationTemporalResolution;
import org.astrosim.time.SimulationTimeDuration;
import org.astrosim.time.SimulationTimeUnit;
import org.junit.jupiter.api.Test;

class UniverseRankingTest {

    @Test
    void exactTargetTimeRanksFirst() {
        Universe universe = new Universe();
        PhysicalEntity entity = entity();

        Snapshot distant = snapshot(entity.entityId(), 100L);
        Snapshot exact = snapshot(entity.entityId(), 1_000L);

        universe.addSnapshot(distant);
        universe.addSnapshot(exact);

        List<Snapshot> ranked =
                universe.snapshotsRankedByTimeProximity(
                        query(entity, 1_000L));

        assertSame(exact, ranked.get(0));
        assertSame(distant, ranked.get(1));
    }

    @Test
    void ranksByAbsoluteDistanceInEitherDirection() {
        Universe universe = new Universe();
        PhysicalEntity entity = entity();

        Snapshot future = snapshot(entity.entityId(), 1_100L);
        Snapshot past = snapshot(entity.entityId(), 990L);

        universe.addSnapshot(future);
        universe.addSnapshot(past);

        List<Snapshot> ranked =
                universe.snapshotsRankedByTimeProximity(
                        query(entity, 1_000L));

        assertSame(past, ranked.get(0));
        assertSame(future, ranked.get(1));
    }

    @Test
    void equalDistancePreservesInsertionOrder() {
        Universe universe = new Universe();
        PhysicalEntity entity = entity();

        Snapshot past = snapshot(entity.entityId(), 990L);
        Snapshot future = snapshot(entity.entityId(), 1_010L);

        universe.addSnapshot(past);
        universe.addSnapshot(future);

        List<Snapshot> ranked =
                universe.snapshotsRankedByTimeProximity(
                        query(entity, 1_000L));

        assertSame(past, ranked.get(0));
        assertSame(future, ranked.get(1));
    }

    @Test
    void generalRankingDelegatesToCurrentPolicy() {
        Universe universe = new Universe();
        PhysicalEntity entity = entity();

        Snapshot distant = snapshot(entity.entityId(), 0L);
        Snapshot near = snapshot(entity.entityId(), 999L);

        universe.addSnapshot(distant);
        universe.addSnapshot(near);

        List<Snapshot> ranked =
                universe.snapshotsRanked(
                        query(entity, 1_000L));

        assertEquals(2, ranked.size());
        assertSame(near, ranked.get(0));
        assertSame(distant, ranked.get(1));
    }

    private PhysicalEntity entity() {
        return new PhysicalEntity(EntityId.create());
    }

    private SnapshotQuery query(
            PhysicalEntity entity,
            long targetSeconds) {

        return new SnapshotQuery(
                entity,
                new SimulationTimeDuration(
                        targetSeconds,
                        SimulationTimeUnit.SECOND),
                new SimulationTemporalResolution(
                        new SimulationTimeDuration(
                                1L,
                                SimulationTimeUnit.SECOND)),
                new SimulationSpatialResolution(
                        new AngularDistance(
                                1L,
                                AngularDistanceUnit.ARCSECOND)));
    }

    private Snapshot snapshot(
            EntityId entityId,
            long snapshotSeconds) {

        SpatialReferenceFrame frame =
                new SpatialReferenceFrame(
                        "ranking-test-frame");

        SimulationRequest request =
                new SimulationRequest(
                        new SimulationTimeDuration(
                                snapshotSeconds,
                                SimulationTimeUnit.SECOND),
                        new SimulationTemporalResolution(
                                new SimulationTimeDuration(
                                        1L,
                                        SimulationTimeUnit.SECOND)),
                        new AngularSpatialRegion(
                                new SpatialDirection(
                                        new Vector3(1.0, 0.0, 0.0),
                                        frame),
                                new AngularDistance(
                                        1L,
                                        AngularDistanceUnit.DEGREE)),
                        new SimulationSpatialResolution(
                                new AngularDistance(
                                        1L,
                                        AngularDistanceUnit.ARCSECOND)));

        return new Snapshot(
                new SnapshotDescriptor(request),
                List.of(
                        new EntitySnapshot(
                                entityId,
                                new SpatialPosition(
                                        new Vector3(1.0, 2.0, 3.0),
                                        frame))));
    }
}
