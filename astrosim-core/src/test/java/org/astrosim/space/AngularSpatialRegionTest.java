package org.astrosim.space;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.astrosim.math.Vector3;
import org.junit.jupiter.api.Test;

class AngularSpatialRegionTest {

    @Test
    void preservesCentreDirectionAndAngularRadius() {
        SpatialDirection centreDirection = centreDirection();
        AngularDistance angularRadius =
                new AngularDistance(10L, AngularDistanceUnit.ARCSECOND);

        AngularSpatialRegion region =
                new AngularSpatialRegion(centreDirection, angularRadius);

        assertEquals(centreDirection, region.centreDirection());
        assertEquals(angularRadius, region.angularRadius());
    }

    @Test
    void rejectsZeroAngularRadius() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new AngularSpatialRegion(
                        centreDirection(),
                        AngularDistance.ZERO));
    }

    @Test
    void rejectsNegativeAngularRadius() {
        AngularDistance angularRadius =
                new AngularDistance(-1L, AngularDistanceUnit.ARCSECOND);

        assertThrows(
                IllegalArgumentException.class,
                () -> new AngularSpatialRegion(
                        centreDirection(),
                        angularRadius));
    }

    @Test
    void rejectsNullCentreDirection() {
        AngularDistance angularRadius =
                new AngularDistance(1L, AngularDistanceUnit.ARCSECOND);

        assertThrows(
                NullPointerException.class,
                () -> new AngularSpatialRegion(null, angularRadius));
    }

    @Test
    void rejectsNullAngularRadius() {
        assertThrows(
                NullPointerException.class,
                () -> new AngularSpatialRegion(centreDirection(), null));
    }

    private SpatialDirection centreDirection() {
        return new SpatialDirection(
                new Vector3(1.0, 0.0, 0.0),
                new SpatialReferenceFrame("observer-frame"));
    }
}
