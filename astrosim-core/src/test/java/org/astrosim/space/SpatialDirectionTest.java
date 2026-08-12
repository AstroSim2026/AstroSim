package org.astrosim.space;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.astrosim.math.Vector3;
import org.junit.jupiter.api.Test;

class SpatialDirectionTest {

    @Test
    void preservesVectorAndReferenceFrame() {
        Vector3 vector = new Vector3(2.0, 3.0, 4.0);
        SpatialReferenceFrame referenceFrame =
                new SpatialReferenceFrame("observer-frame");

        SpatialDirection direction =
                new SpatialDirection(vector, referenceFrame);

        assertEquals(vector, direction.vector());
        assertEquals(referenceFrame, direction.referenceFrame());
    }

    @Test
    void preservesNonNormalisedVector() {
        Vector3 vector = new Vector3(10.0, 0.0, 0.0);

        SpatialDirection direction =
                new SpatialDirection(
                        vector,
                        new SpatialReferenceFrame("observer-frame"));

        assertEquals(vector, direction.vector());
    }

    @Test
    void rejectsZeroVector() {
        SpatialReferenceFrame referenceFrame =
                new SpatialReferenceFrame("observer-frame");

        assertThrows(
                IllegalArgumentException.class,
                () -> new SpatialDirection(Vector3.ZERO, referenceFrame));
    }

    @Test
    void rejectsNullVector() {
        SpatialReferenceFrame referenceFrame =
                new SpatialReferenceFrame("observer-frame");

        assertThrows(
                NullPointerException.class,
                () -> new SpatialDirection(null, referenceFrame));
    }

    @Test
    void rejectsNullReferenceFrame() {
        Vector3 vector = new Vector3(1.0, 0.0, 0.0);

        assertThrows(
                NullPointerException.class,
                () -> new SpatialDirection(vector, null));
    }
}
