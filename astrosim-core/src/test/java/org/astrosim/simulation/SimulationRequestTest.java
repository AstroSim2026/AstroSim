package org.astrosim.simulation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.astrosim.math.Vector3;
import org.astrosim.space.AngularDistance;
import org.astrosim.space.AngularDistanceUnit;
import org.astrosim.space.AngularSpatialRegion;
import org.astrosim.space.SimulationSpatialResolution;
import org.astrosim.space.SpatialDirection;
import org.astrosim.space.SpatialReferenceFrame;
import org.astrosim.time.SimulationTemporalResolution;
import org.astrosim.time.SimulationTimeDuration;
import org.astrosim.time.SimulationTimeUnit;
import org.junit.jupiter.api.Test;

class SimulationRequestTest {

    @Test
    void preservesAllRequestedValues() {
        SimulationTimeDuration time = simulationTimeDuration();
        SimulationTemporalResolution temporalResolution =
                temporalResolution();
        AngularSpatialRegion spatialRegion = spatialRegion();
        SimulationSpatialResolution spatialResolution =
                spatialResolution(1L, AngularDistanceUnit.MICROARCSECOND);

        SimulationRequest request =
                new SimulationRequest(
                        time,
                        temporalResolution,
                        spatialRegion,
                        spatialResolution);

        assertEquals(time, request.time());
        assertEquals(temporalResolution, request.temporalResolution());
        assertEquals(spatialRegion, request.spatialRegion());
        assertEquals(spatialResolution, request.spatialResolution());
    }

    @Test
    void acceptsResolutionCoarserThanRegionRadius() {
        AngularSpatialRegion spatialRegion =
                new AngularSpatialRegion(
                        centreDirection(),
                        new AngularDistance(
                                10L,
                                AngularDistanceUnit.ARCSECOND));

        SimulationSpatialResolution spatialResolution =
                spatialResolution(
                        20L,
                        AngularDistanceUnit.ARCSECOND);

        SimulationRequest request =
                new SimulationRequest(
                        simulationTimeDuration(),
                        temporalResolution(),
                        spatialRegion,
                        spatialResolution);

        assertEquals(spatialResolution, request.spatialResolution());
    }

    @Test
    void rejectsNullTime() {
        assertThrows(
                NullPointerException.class,
                () -> new SimulationRequest(
                        null,
                        temporalResolution(),
                        spatialRegion(),
                        spatialResolution(
                                1L,
                                AngularDistanceUnit.ARCSECOND)));
    }

    @Test
    void rejectsNullTemporalResolution() {
        assertThrows(
                NullPointerException.class,
                () -> new SimulationRequest(
                        simulationTimeDuration(),
                        null,
                        spatialRegion(),
                        spatialResolution(
                                1L,
                                AngularDistanceUnit.ARCSECOND)));
    }

    @Test
    void rejectsNullSpatialRegion() {
        assertThrows(
                NullPointerException.class,
                () -> new SimulationRequest(
                        simulationTimeDuration(),
                        temporalResolution(),
                        null,
                        spatialResolution(
                                1L,
                                AngularDistanceUnit.ARCSECOND)));
    }

    @Test
    void rejectsNullSpatialResolution() {
        assertThrows(
                NullPointerException.class,
                () -> new SimulationRequest(
                        simulationTimeDuration(),
                        temporalResolution(),
                        spatialRegion(),
                        null));
    }

    private SimulationTimeDuration simulationTimeDuration() {
        /*
         * Adjust this constructor call if the existing SimulationTime API
         * differs. The request class itself only requires a non-null value.
         */
        return new SimulationTimeDuration(0L, SimulationTimeUnit.SECOND);
    }

    private SimulationTemporalResolution temporalResolution() {
        return new SimulationTemporalResolution(
                new SimulationTimeDuration(
                        1L,
                        SimulationTimeUnit.SECOND));
    }

    private AngularSpatialRegion spatialRegion() {
        return new AngularSpatialRegion(
                centreDirection(),
                new AngularDistance(
                        10L,
                        AngularDistanceUnit.ARCSECOND));
    }

    private SpatialDirection centreDirection() {
        return new SpatialDirection(
                new Vector3(1.0, 0.0, 0.0),
                new SpatialReferenceFrame("observer-frame"));
    }

    private SimulationSpatialResolution spatialResolution(
            long value,
            AngularDistanceUnit unit) {

        return new SimulationSpatialResolution(
                new AngularDistance(value, unit));
    }
}
