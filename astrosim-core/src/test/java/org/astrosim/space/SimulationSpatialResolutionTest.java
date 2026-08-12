package org.astrosim.space;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SimulationSpatialResolutionTest {

    @Test
    void acceptsPositiveAngularDistance() {
        new SimulationSpatialResolution(
                new AngularDistance(1L, AngularDistanceUnit.MICROARCSECOND));
    }

    @Test
    void rejectsZeroAngularDistance() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new SimulationSpatialResolution(AngularDistance.ZERO));
    }

    @Test
    void rejectsNegativeAngularDistance() {
        AngularDistance angularDistance =
                new AngularDistance(-1L, AngularDistanceUnit.MICROARCSECOND);

        assertThrows(
                IllegalArgumentException.class,
                () -> new SimulationSpatialResolution(angularDistance));
    }

    @Test
    void finerResolutionSatisfiesCoarserRequest() {
        SimulationSpatialResolution actual =
                resolution(1L, AngularDistanceUnit.MILLIARCSECOND);

        SimulationSpatialResolution requested =
                resolution(1L, AngularDistanceUnit.ARCSECOND);

        assertTrue(actual.satisfies(requested));
    }

    @Test
    void equivalentResolutionSatisfiesRequest() {
        SimulationSpatialResolution actual =
                resolution(1_000L, AngularDistanceUnit.MILLIARCSECOND);

        SimulationSpatialResolution requested =
                resolution(1L, AngularDistanceUnit.ARCSECOND);

        assertTrue(actual.satisfies(requested));
    }

    @Test
    void coarserResolutionDoesNotSatisfyFinerRequest() {
        SimulationSpatialResolution actual =
                resolution(1L, AngularDistanceUnit.ARCSECOND);

        SimulationSpatialResolution requested =
                resolution(1L, AngularDistanceUnit.MILLIARCSECOND);

        assertFalse(actual.satisfies(requested));
    }

    @Test
    void identifiesFinerAndCoarserResolutions() {
        SimulationSpatialResolution finer =
                resolution(500L, AngularDistanceUnit.MILLIARCSECOND);

        SimulationSpatialResolution coarser =
                resolution(1L, AngularDistanceUnit.ARCSECOND);

        assertTrue(finer.isFinerThan(coarser));
        assertTrue(coarser.isCoarserThan(finer));
    }

    @Test
    void rejectsNullAngularDistance() {
        assertThrows(
                NullPointerException.class,
                () -> new SimulationSpatialResolution(null));
    }

    private SimulationSpatialResolution resolution(
            long value,
            AngularDistanceUnit unit) {

        return new SimulationSpatialResolution(
                new AngularDistance(value, unit));
    }
}
