package org.astrosim.universe;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.astrosim.entity.EntityId;
import org.astrosim.entity.PhysicalEntity;
import org.astrosim.space.AngularDistance;
import org.astrosim.space.AngularDistanceUnit;
import org.astrosim.space.SimulationSpatialResolution;
import org.astrosim.time.SimulationTemporalResolution;
import org.astrosim.time.SimulationTimeDuration;
import org.astrosim.time.SimulationTimeUnit;
import org.junit.jupiter.api.Test;

class SnapshotQueryTest {

    @Test
    void preservesQueryValues() {
        PhysicalEntity entity =
                entity();
        SimulationTimeDuration targetTime =
                targetTime();
        SimulationTemporalResolution temporalResolution =
                temporalResolution(
                        1L,
                        SimulationTimeUnit.SECOND);
        SimulationSpatialResolution spatialResolution =
                spatialResolution(
                        1L,
                        AngularDistanceUnit.ARCSECOND);

        SnapshotQuery query =
                new SnapshotQuery(
                        entity,
                        targetTime,
                        temporalResolution,
                        spatialResolution);

        assertSame(entity, query.entity());
        assertSame(targetTime, query.targetTime());
        assertSame(
                temporalResolution,
                query.requiredTemporalResolution());
        assertSame(
                spatialResolution,
                query.requiredSpatialResolution());
    }

    @Test
    void rejectsNullEntity() {
        assertThrows(
                NullPointerException.class,
                () -> new SnapshotQuery(
                        null,
                        targetTime(),
                        temporalResolution(
                                1L,
                                SimulationTimeUnit.SECOND),
                        spatialResolution(
                                1L,
                                AngularDistanceUnit.ARCSECOND)));
    }

    @Test
    void rejectsNullTargetTime() {
        assertThrows(
                NullPointerException.class,
                () -> new SnapshotQuery(
                        entity(),
                        null,
                        temporalResolution(
                                1L,
                                SimulationTimeUnit.SECOND),
                        spatialResolution(
                                1L,
                                AngularDistanceUnit.ARCSECOND)));
    }

    @Test
    void rejectsNullTemporalResolution() {
        assertThrows(
                NullPointerException.class,
                () -> new SnapshotQuery(
                        entity(),
                        targetTime(),
                        null,
                        spatialResolution(
                                1L,
                                AngularDistanceUnit.ARCSECOND)));
    }

    @Test
    void rejectsNullSpatialResolution() {
        assertThrows(
                NullPointerException.class,
                () -> new SnapshotQuery(
                        entity(),
                        targetTime(),
                        temporalResolution(
                                1L,
                                SimulationTimeUnit.SECOND),
                        null));
    }

    private PhysicalEntity entity() {
        return new PhysicalEntity(
                EntityId.create());
    }

    private SimulationTimeDuration targetTime() {
        return new SimulationTimeDuration(
                1_000L,
                SimulationTimeUnit.SECOND);
    }

    private SimulationTemporalResolution temporalResolution(
            long value,
            SimulationTimeUnit unit) {

        return new SimulationTemporalResolution(
                new SimulationTimeDuration(
                        value,
                        unit));
    }

    private SimulationSpatialResolution spatialResolution(
            long value,
            AngularDistanceUnit unit) {

        return new SimulationSpatialResolution(
                new AngularDistance(
                        value,
                        unit));
    }
}
