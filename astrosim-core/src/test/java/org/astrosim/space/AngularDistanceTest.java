package org.astrosim.space;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AngularDistanceTest {

    @Test
    void preservesSuppliedRepresentation() {
        long value = 60L;
        AngularDistanceUnit unit = AngularDistanceUnit.ARCSECOND;

        AngularDistance distance = new AngularDistance(value, unit);

        assertEquals(value, distance.value());
        assertEquals(unit, distance.unit());
    }

    @Test
    void simplifiesToCoarsestExactUnit() {
        AngularDistance distance =
                new AngularDistance(60_000_000L, AngularDistanceUnit.MICROARCSECOND);

        AngularDistance expected =
                new AngularDistance(1L, AngularDistanceUnit.ARCMINUTE);

        assertEquals(expected.value(), distance.simplified().value());
        assertEquals(expected.unit(), distance.simplified().unit());
    }

    @Test
    void preservesNegativeMeaningWhenSimplified() {
        AngularDistance distance =
                new AngularDistance(-3_600L, AngularDistanceUnit.ARCSECOND);

        AngularDistance expected =
                new AngularDistance(-1L, AngularDistanceUnit.DEGREE);

        assertEquals(expected.value(), distance.simplified().value());
        assertEquals(expected.unit(), distance.simplified().unit());
    }

    @Test
    void physicallyEquivalentDistancesCompareAsEqual() {
        AngularDistance arcminute =
                new AngularDistance(1L, AngularDistanceUnit.ARCMINUTE);

        AngularDistance arcseconds =
                new AngularDistance(60L, AngularDistanceUnit.ARCSECOND);

        assertEquals(0, arcminute.compareTo(arcseconds));
        assertEquals(arcminute, arcseconds);
        assertEquals(arcminute.hashCode(), arcseconds.hashCode());
    }

    @Test
    void comparesDifferentUnitsUsingFinerRemainingUnit() {
        AngularDistance milliarcseconds =
                new AngularDistance(500L, AngularDistanceUnit.MILLIARCSECOND);

        AngularDistance arcsecond =
                new AngularDistance(1L, AngularDistanceUnit.ARCSECOND);

        assertTrue(milliarcseconds.compareTo(arcsecond) < 0);
        assertTrue(arcsecond.compareTo(milliarcseconds) > 0);
    }

    @Test
    void comparesNegativeDistancesCorrectly() {
        AngularDistance milliarcseconds =
                new AngularDistance(-500L, AngularDistanceUnit.MILLIARCSECOND);

        AngularDistance arcsecond =
                new AngularDistance(-1L, AngularDistanceUnit.ARCSECOND);

        assertTrue(milliarcseconds.compareTo(arcsecond) > 0);
        assertTrue(arcsecond.compareTo(milliarcseconds) < 0);
    }

    @Test
    void physicallyDifferentDistancesAreNotEqual() {
        AngularDistance first =
                new AngularDistance(1L, AngularDistanceUnit.ARCSECOND);

        AngularDistance second =
                new AngularDistance(2L, AngularDistanceUnit.ARCSECOND);

        assertNotEquals(first, second);
    }

    @Test
    void comparisonFailsWhenRequiredConversionExceedsLongRange() {
        AngularDistance degrees =
                new AngularDistance(Long.MAX_VALUE, AngularDistanceUnit.DEGREE);

        AngularDistance microarcseconds =
                new AngularDistance(1L, AngularDistanceUnit.MICROARCSECOND);

        assertThrows(
                ArithmeticException.class,
                () -> degrees.compareTo(microarcseconds));
    }

    @Test
    void rejectsNullUnit() {
        assertThrows(
                NullPointerException.class,
                () -> new AngularDistance(1L, null));
    }
}
