package org.astrosim.time;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SimulationTemporalResolutionTest {

    @Test
    void acceptsPositiveDuration() {
        SimulationTimeDuration duration =
                new SimulationTimeDuration(
                        1L,
                        SimulationTimeUnit.NANOSECOND);

        new SimulationTemporalResolution(duration);
    }

    @Test
    void rejectsZeroDuration() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new SimulationTemporalResolution(
                        SimulationTimeDuration.ZERO));
    }

    @Test
    void rejectsNegativeDuration() {
        SimulationTimeDuration duration =
                new SimulationTimeDuration(
                        -1L,
                        SimulationTimeUnit.NANOSECOND);

        assertThrows(
                IllegalArgumentException.class,
                () -> new SimulationTemporalResolution(duration));
    }

    @Test
    void finerResolutionSatisfiesCoarserRequest() {
        SimulationTemporalResolution actual =
                resolution(1L, SimulationTimeUnit.MILLISECOND);

        SimulationTemporalResolution requested =
                resolution(1L, SimulationTimeUnit.SECOND);

        assertTrue(actual.satisfies(requested));
    }

    @Test
    void physicallyEquivalentResolutionSatisfiesRequest() {
        SimulationTemporalResolution actual =
                resolution(1_000L, SimulationTimeUnit.MILLISECOND);

        SimulationTemporalResolution requested =
                resolution(1L, SimulationTimeUnit.SECOND);

        assertTrue(actual.satisfies(requested));
    }

    @Test
    void coarserResolutionDoesNotSatisfyFinerRequest() {
        SimulationTemporalResolution actual =
                resolution(1L, SimulationTimeUnit.SECOND);

        SimulationTemporalResolution requested =
                resolution(1L, SimulationTimeUnit.MILLISECOND);

        assertFalse(actual.satisfies(requested));
    }

    @Test
    void identifiesFinerAndCoarserResolutions() {
        SimulationTemporalResolution finer =
                resolution(500L, SimulationTimeUnit.MILLISECOND);

        SimulationTemporalResolution coarser =
                resolution(1L, SimulationTimeUnit.SECOND);

        assertTrue(finer.isFinerThan(coarser));
        assertTrue(coarser.isCoarserThan(finer));
    }

    @Test
    void rejectsNullDuration() {
        assertThrows(
                NullPointerException.class,
                () -> new SimulationTemporalResolution(null));
    }

    private SimulationTemporalResolution resolution(
            long value,
            SimulationTimeUnit unit) {

        return new SimulationTemporalResolution(
                new SimulationTimeDuration(value, unit));
    }
}
