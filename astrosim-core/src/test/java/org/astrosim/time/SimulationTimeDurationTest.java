package org.astrosim.time;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SimulationTimeDurationTest {

    @Test
    void preservesSuppliedRepresentation() {
        long value = 5_000_000L;
        SimulationTimeUnit unit = SimulationTimeUnit.MICROSECOND;

        SimulationTimeDuration duration =
                new SimulationTimeDuration(value, unit);

        assertEquals(value, duration.value());
        assertEquals(unit, duration.unit());
    }

    @Test
    void acceptsEntireLongValueRange() {
        SimulationTimeDuration minimum =
                new SimulationTimeDuration(
                        Long.MIN_VALUE,
                        SimulationTimeUnit.SECOND);

        SimulationTimeDuration maximum =
                new SimulationTimeDuration(
                        Long.MAX_VALUE,
                        SimulationTimeUnit.SECOND);

        assertEquals(Long.MIN_VALUE, minimum.value());
        assertEquals(Long.MAX_VALUE, maximum.value());
    }

    @Test
    void simplifiesPositiveDurationToCoarsestExactUnit() {
        SimulationTimeDuration duration =
                new SimulationTimeDuration(
                        5_000_000L,
                        SimulationTimeUnit.MICROSECOND);

        SimulationTimeDuration actual = duration.simplified();

        assertEquals(5L, actual.value());
        assertEquals(SimulationTimeUnit.SECOND, actual.unit());
    }

    @Test
    void simplifiesNegativeDurationToCoarsestExactUnit() {
        SimulationTimeDuration duration =
                new SimulationTimeDuration(
                        -5_000_000L,
                        SimulationTimeUnit.MICROSECOND);

        SimulationTimeDuration actual = duration.simplified();

        assertEquals(-5L, actual.value());
        assertEquals(SimulationTimeUnit.SECOND, actual.unit());
    }

    @Test
    void simplifiesZeroToCoarsestSupportedUnit() {
        SimulationTimeDuration duration =
                new SimulationTimeDuration(
                        0L,
                        SimulationTimeUnit.MICROSECOND);

        SimulationTimeDuration actual = duration.simplified();

        assertEquals(0L, actual.value());
        assertEquals(SimulationTimeUnit.DAY, actual.unit());
    }

    @Test
    void retainsFinerUnitWhenNoCoarserUnitIsExact() {
        long value = 5_500_001L;

        SimulationTimeDuration duration =
                new SimulationTimeDuration(
                        value,
                        SimulationTimeUnit.MICROSECOND);

        SimulationTimeDuration actual = duration.simplified();

        assertEquals(value, actual.value());
        assertEquals(SimulationTimeUnit.MICROSECOND, actual.unit());
    }

    @Test
    void physicallyEquivalentDurationsCompareAsEqual() {
        SimulationTimeDuration seconds =
                new SimulationTimeDuration(
                        5L,
                        SimulationTimeUnit.SECOND);

        SimulationTimeDuration microseconds =
                new SimulationTimeDuration(
                        5_000_000L,
                        SimulationTimeUnit.MICROSECOND);

        assertEquals(0, seconds.compareTo(microseconds));
        assertEquals(seconds, microseconds);
        assertEquals(seconds.hashCode(), microseconds.hashCode());
    }

    @Test
    void comparesDifferentUnitsUsingFinerRemainingUnit() {
        SimulationTimeDuration milliseconds =
                new SimulationTimeDuration(
                        500L,
                        SimulationTimeUnit.MILLISECOND);

        SimulationTimeDuration seconds =
                new SimulationTimeDuration(
                        1L,
                        SimulationTimeUnit.SECOND);

        assertTrue(milliseconds.compareTo(seconds) < 0);
        assertTrue(seconds.compareTo(milliseconds) > 0);
    }

    @Test
    void comparesNegativeDurationsCorrectly() {
        SimulationTimeDuration milliseconds =
                new SimulationTimeDuration(
                        -500L,
                        SimulationTimeUnit.MILLISECOND);

        SimulationTimeDuration seconds =
                new SimulationTimeDuration(
                        -1L,
                        SimulationTimeUnit.SECOND);

        assertTrue(milliseconds.compareTo(seconds) > 0);
        assertTrue(seconds.compareTo(milliseconds) < 0);
    }

    @Test
    void physicallyDifferentDurationsAreNotEqual() {
        SimulationTimeDuration first =
                new SimulationTimeDuration(
                        5L,
                        SimulationTimeUnit.SECOND);

        SimulationTimeDuration second =
                new SimulationTimeDuration(
                        6L,
                        SimulationTimeUnit.SECOND);

        assertNotEquals(first, second);
    }

    @Test
    void comparisonFailsWhenRequiredConversionExceedsLongRange() {
        SimulationTimeDuration days =
                new SimulationTimeDuration(
                        Long.MAX_VALUE,
                        SimulationTimeUnit.DAY);

        SimulationTimeDuration nanoseconds =
                new SimulationTimeDuration(
                        1L,
                        SimulationTimeUnit.NANOSECOND);

        assertThrows(
                ArithmeticException.class,
                () -> days.compareTo(nanoseconds));
    }

    @Test
    void rejectsNullUnit() {
        assertThrows(
                NullPointerException.class,
                () -> new SimulationTimeDuration(1L, null));
    }

    @Test
    void distanceToSameOffsetIsZero() {
        SimulationTimeDuration offset =
                new SimulationTimeDuration(
                        7L,
                        SimulationTimeUnit.DAY);

        assertEquals(
                new SimulationTimeDuration(
                        0L,
                        SimulationTimeUnit.DAY),
                offset.distanceTo(offset));
    }

    @Test
    void distanceIsSymmetric() {
        SimulationTimeDuration earlier =
                new SimulationTimeDuration(
                        10L,
                        SimulationTimeUnit.DAY);
        SimulationTimeDuration later =
                new SimulationTimeDuration(
                        15L,
                        SimulationTimeUnit.DAY);

        assertEquals(
                earlier.distanceTo(later),
                later.distanceTo(earlier));
    }

    @Test
    void calculatesDistanceAcrossDifferentUnits() {
        SimulationTimeDuration oneDay =
                new SimulationTimeDuration(
                        1L,
                        SimulationTimeUnit.DAY);
        SimulationTimeDuration twentyThreeHours =
                new SimulationTimeDuration(
                        23L,
                        SimulationTimeUnit.HOUR);

        assertEquals(
                new SimulationTimeDuration(
                        1L,
                        SimulationTimeUnit.HOUR),
                oneDay.distanceTo(
                        twentyThreeHours));
    }

    @Test
    void calculatesDistanceAcrossT0() {
        SimulationTimeDuration beforeT0 =
                new SimulationTimeDuration(
                        -2L,
                        SimulationTimeUnit.HOUR);
        SimulationTimeDuration afterT0 =
                new SimulationTimeDuration(
                        3L,
                        SimulationTimeUnit.HOUR);

        assertEquals(
                new SimulationTimeDuration(
                        5L,
                        SimulationTimeUnit.HOUR),
                beforeT0.distanceTo(afterT0));
    }

    @Test
    void equivalentOffsetsHaveZeroDistance() {
        SimulationTimeDuration oneDay =
                new SimulationTimeDuration(
                        1L,
                        SimulationTimeUnit.DAY);
        SimulationTimeDuration twentyFourHours =
                new SimulationTimeDuration(
                        24L,
                        SimulationTimeUnit.HOUR);

        assertEquals(
                new SimulationTimeDuration(
                        0L,
                        SimulationTimeUnit.DAY),
                oneDay.distanceTo(
                        twentyFourHours));
    }

    @Test
    void rejectsNullOffset() {
        SimulationTimeDuration offset =
                new SimulationTimeDuration(
                        1L,
                        SimulationTimeUnit.DAY);

        assertThrows(
                NullPointerException.class,
                () -> offset.distanceTo(null));
    }

    @Test
    void throwsWhenDistanceCannotBeRepresented() {
        SimulationTimeDuration minimum =
                new SimulationTimeDuration(
                        Long.MIN_VALUE,
                        SimulationTimeUnit.NANOSECOND);
        SimulationTimeDuration zero =
                new SimulationTimeDuration(
                        0L,
                        SimulationTimeUnit.NANOSECOND);

        assertThrows(
                ArithmeticException.class,
                () -> minimum.distanceTo(zero));
    }
}
