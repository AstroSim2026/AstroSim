package org.astrosim.universe;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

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

class UniverseTest {

    @Test
    void returnsExactResolutionMatch() {
        Universe universe =
                new Universe();
        PhysicalEntity entity =
                entity();
        Snapshot snapshot =
                snapshot(
                        entity.entityId(),
                        10L,
                        SimulationTimeUnit.SECOND,
                        1L,
                        AngularDistanceUnit.ARCSECOND,
                        0L);

        universe.addSnapshot(snapshot);

        List<Snapshot> matches =
                universe.snapshotsMatching(
                        query(
                                entity,
                                10L,
                                SimulationTimeUnit.SECOND,
                                1L,
                                AngularDistanceUnit.ARCSECOND,
                                1_000L));

        assertEquals(1, matches.size());
        assertSame(snapshot, matches.get(0));
    }

    @Test
    void acceptsFinerTemporalResolution() {
        Universe universe =
                new Universe();
        PhysicalEntity entity =
                entity();
        Snapshot snapshot =
                snapshot(
                        entity.entityId(),
                        1L,
                        SimulationTimeUnit.SECOND,
                        1L,
                        AngularDistanceUnit.ARCSECOND,
                        0L);

        universe.addSnapshot(snapshot);

        assertEquals(
                1,
                universe.snapshotsMatching(
                                query(
                                        entity,
                                        1L,
                                        SimulationTimeUnit.MINUTE,
                                        1L,
                                        AngularDistanceUnit.ARCSECOND,
                                        1_000L))
                        .size());
    }

    @Test
    void rejectsCoarserTemporalResolution() {
        Universe universe =
                new Universe();
        PhysicalEntity entity =
                entity();

        universe.addSnapshot(
                snapshot(
                        entity.entityId(),
                        1L,
                        SimulationTimeUnit.MINUTE,
                        1L,
                        AngularDistanceUnit.ARCSECOND,
                        0L));

        assertTrue(
                universe.snapshotsMatching(
                                query(
                                        entity,
                                        1L,
                                        SimulationTimeUnit.SECOND,
                                        1L,
                                        AngularDistanceUnit.ARCSECOND,
                                        1_000L))
                        .isEmpty());
    }

    @Test
    void acceptsFinerSpatialResolution() {
        Universe universe =
                new Universe();
        PhysicalEntity entity =
                entity();

        universe.addSnapshot(
                snapshot(
                        entity.entityId(),
                        1L,
                        SimulationTimeUnit.SECOND,
                        1L,
                        AngularDistanceUnit.MILLIARCSECOND,
                        0L));

        assertEquals(
                1,
                universe.snapshotsMatching(
                                query(
                                        entity,
                                        1L,
                                        SimulationTimeUnit.SECOND,
                                        1L,
                                        AngularDistanceUnit.ARCSECOND,
                                        1_000L))
                        .size());
    }

    @Test
    void rejectsCoarserSpatialResolution() {
        Universe universe =
                new Universe();
        PhysicalEntity entity =
                entity();

        universe.addSnapshot(
                snapshot(
                        entity.entityId(),
                        1L,
                        SimulationTimeUnit.SECOND,
                        1L,
                        AngularDistanceUnit.ARCMINUTE,
                        0L));

        assertTrue(
                universe.snapshotsMatching(
                                query(
                                        entity,
                                        1L,
                                        SimulationTimeUnit.SECOND,
                                        1L,
                                        AngularDistanceUnit.ARCSECOND,
                                        1_000L))
                        .isEmpty());
    }

    @Test
    void targetTimeDoesNotRejectOtherwiseEligibleSnapshot() {
        Universe universe =
                new Universe();
        PhysicalEntity entity =
                entity();
        Snapshot oldSnapshot =
                snapshot(
                        entity.entityId(),
                        1L,
                        SimulationTimeUnit.SECOND,
                        1L,
                        AngularDistanceUnit.ARCSECOND,
                        0L);

        universe.addSnapshot(oldSnapshot);

        List<Snapshot> matches =
                universe.snapshotsMatching(
                        query(
                                entity,
                                1L,
                                SimulationTimeUnit.SECOND,
                                1L,
                                AngularDistanceUnit.ARCSECOND,
                                1_000_000L));

        assertEquals(1, matches.size());
        assertSame(oldSnapshot, matches.get(0));
    }

    @Test
    void rejectsSnapshotForDifferentEntity() {
        Universe universe =
                new Universe();
        PhysicalEntity requestedEntity =
                entity();

        universe.addSnapshot(
                snapshot(
                        EntityId.create(),
                        1L,
                        SimulationTimeUnit.SECOND,
                        1L,
                        AngularDistanceUnit.ARCSECOND,
                        0L));

        assertTrue(
                universe.snapshotsMatching(
                                query(
                                        requestedEntity,
                                        1L,
                                        SimulationTimeUnit.SECOND,
                                        1L,
                                        AngularDistanceUnit.ARCSECOND,
                                        1_000L))
                        .isEmpty());
    }

    @Test
    void preservesInsertionOrderWithoutRanking() {
        Universe universe =
                new Universe();
        PhysicalEntity entity =
                entity();
        Snapshot first =
                snapshot(
                        entity.entityId(),
                        1L,
                        SimulationTimeUnit.SECOND,
                        1L,
                        AngularDistanceUnit.MILLIARCSECOND,
                        900L);
        Snapshot second =
                snapshot(
                        entity.entityId(),
                        1L,
                        SimulationTimeUnit.SECOND,
                        1L,
                        AngularDistanceUnit.ARCSECOND,
                        999L);

        universe.addSnapshot(first);
        universe.addSnapshot(second);

        List<Snapshot> matches =
                universe.snapshotsMatching(
                        query(
                                entity,
                                1L,
                                SimulationTimeUnit.SECOND,
                                1L,
                                AngularDistanceUnit.ARCSECOND,
                                1_000L));

        assertEquals(2, matches.size());
        assertSame(first, matches.get(0));
        assertSame(second, matches.get(1));
    }

    @Test
    void returnsUnmodifiableMatchingList() {
        Universe universe =
                new Universe();
        PhysicalEntity entity =
                entity();

        universe.addSnapshot(
                snapshot(
                        entity.entityId(),
                        1L,
                        SimulationTimeUnit.SECOND,
                        1L,
                        AngularDistanceUnit.ARCSECOND,
                        0L));

        List<Snapshot> matches =
                universe.snapshotsMatching(
                        query(
                                entity,
                                1L,
                                SimulationTimeUnit.SECOND,
                                1L,
                                AngularDistanceUnit.ARCSECOND,
                                1_000L));

        assertThrows(
                UnsupportedOperationException.class,
                () -> matches.add(
                        snapshot(
                                entity.entityId(),
                                1L,
                                SimulationTimeUnit.SECOND,
                                1L,
                                AngularDistanceUnit.ARCSECOND,
                                0L)));
    }

    @Test
    void rejectsNullQuery() {
        Universe universe =
                new Universe();

        assertThrows(
                NullPointerException.class,
                () -> universe.snapshotsMatching(null));
    }

    private PhysicalEntity entity() {
        return new PhysicalEntity(
                EntityId.create());
    }

    private SnapshotQuery query(
            PhysicalEntity entity,
            long temporalValue,
            SimulationTimeUnit temporalUnit,
            long spatialValue,
            AngularDistanceUnit spatialUnit,
            long targetTimeValue) {

        return new SnapshotQuery(
                entity,
                new SimulationTimeDuration(
                        targetTimeValue,
                        SimulationTimeUnit.SECOND),
                new SimulationTemporalResolution(
                        new SimulationTimeDuration(
                                temporalValue,
                                temporalUnit)),
                new SimulationSpatialResolution(
                        new AngularDistance(
                                spatialValue,
                                spatialUnit)));
    }

    private Snapshot snapshot(
            EntityId entityId,
            long temporalValue,
            SimulationTimeUnit temporalUnit,
            long spatialValue,
            AngularDistanceUnit spatialUnit,
            long simulationTimeValue) {

        SpatialReferenceFrame referenceFrame =
                new SpatialReferenceFrame(
                        "snapshot-query-test-frame");

        SimulationRequest request =
                new SimulationRequest(
                        new SimulationTimeDuration(
                                simulationTimeValue,
                                SimulationTimeUnit.SECOND),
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
                                        referenceFrame),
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
                                        referenceFrame))));
    }
}
