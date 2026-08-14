package org.astrosim.universe;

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

class UniverseResolutionRankingTest {

    @Test
    void ranksFinestTemporalResolutionFirst() {
        Universe universe = new Universe();
        PhysicalEntity entity =
                new PhysicalEntity(
                        EntityId.create());

        Snapshot coarse =
                snapshot(
                        entity.entityId(),
                        1L,
                        SimulationTimeUnit.DAY,
                        1L,
                        AngularDistanceUnit.ARCSECOND);

        Snapshot fine =
                snapshot(
                        entity.entityId(),
                        1L,
                        SimulationTimeUnit.HOUR,
                        1L,
                        AngularDistanceUnit.ARCSECOND);

        universe.addSnapshot(coarse);
        universe.addSnapshot(fine);

        List<Snapshot> ranked =
                universe.snapshotsRankedByTemporalResolution(
                        query(entity));

        assertSame(fine, ranked.get(0));
        assertSame(coarse, ranked.get(1));
    }

    @Test
    void ranksFinestSpatialResolutionFirst() {
        Universe universe = new Universe();
        PhysicalEntity entity =
                new PhysicalEntity(
                        EntityId.create());

        Snapshot coarse =
                snapshot(
                        entity.entityId(),
                        1L,
                        SimulationTimeUnit.HOUR,
                        1L,
                        AngularDistanceUnit.ARCSECOND);

        Snapshot fine =
                snapshot(
                        entity.entityId(),
                        1L,
                        SimulationTimeUnit.HOUR,
                        1L,
                        AngularDistanceUnit.MILLIARCSECOND);

        universe.addSnapshot(coarse);
        universe.addSnapshot(fine);

        List<Snapshot> ranked =
                universe.snapshotsRankedBySpatialResolution(
                        query(entity));

        assertSame(fine, ranked.get(0));
        assertSame(coarse, ranked.get(1));
    }

    private SnapshotQuery query(
            PhysicalEntity entity) {

        return new SnapshotQuery(
                entity,
                new SimulationTimeDuration(
                        1_000L,
                        SimulationTimeUnit.DAY),
                new SimulationTemporalResolution(
                        new SimulationTimeDuration(
                                1L,
                                SimulationTimeUnit.DAY)),
                new SimulationSpatialResolution(
                        new AngularDistance(
                                1L,
                                AngularDistanceUnit.ARCSECOND)));
    }

    private Snapshot snapshot(
            EntityId entityId,
            long temporalValue,
            SimulationTimeUnit temporalUnit,
            long spatialValue,
            AngularDistanceUnit spatialUnit) {

        SpatialReferenceFrame frame =
                new SpatialReferenceFrame(
                        "resolution-ranking-test-frame");

        SimulationRequest request =
                new SimulationRequest(
                        new SimulationTimeDuration(
                                0L,
                                SimulationTimeUnit.DAY),
                        new SimulationTemporalResolution(
                                new SimulationTimeDuration(
                                        temporalValue,
                                        temporalUnit)),
                        new AngularSpatialRegion(
                                new SpatialDirection(
                                        new Vector3(
                                                1.0,
                                                0.0,
                                                0.0),
                                        frame),
                                new AngularDistance(
                                        1L,
                                        AngularDistanceUnit.DEGREE)),
                        new SimulationSpatialResolution(
                                new AngularDistance(
                                        spatialValue,
                                        spatialUnit)));

        return new Snapshot(
                new SnapshotDescriptor(request),
                List.of(
                        new EntitySnapshot(
                                entityId,
                                new SpatialPosition(
                                        new Vector3(
                                                1.0,
                                                2.0,
                                                3.0),
                                        frame))));
    }
}
