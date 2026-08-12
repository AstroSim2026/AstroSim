package org.astrosim.space;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.astrosim.math.Vector3;
import org.junit.jupiter.api.Test;

class SpatialPositionTest {

    @Test
    void preservesCoordinatesAndReferenceFrame() {
        Vector3 coordinates =
                new Vector3(1.0, 2.0, 3.0);

        SpatialReferenceFrame referenceFrame =
                new SpatialReferenceFrame(
                        "solar-system-default");

        SpatialPosition position =
                new SpatialPosition(
                        coordinates,
                        referenceFrame);

        assertEquals(coordinates, position.coordinates());
        assertEquals(
                referenceFrame,
                position.referenceFrame());
    }

    @Test
    void positionsWithSameCoordinatesAndFrameAreEqual() {
        Vector3 coordinates =
                new Vector3(1.0, 2.0, 3.0);

        SpatialReferenceFrame referenceFrame =
                new SpatialReferenceFrame(
                        "solar-system-default");

        SpatialPosition first =
                new SpatialPosition(
                        coordinates,
                        referenceFrame);

        SpatialPosition second =
                new SpatialPosition(
                        coordinates,
                        referenceFrame);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void sameCoordinatesInDifferentFramesAreDifferentPositions() {
        Vector3 coordinates =
                new Vector3(1.0, 2.0, 3.0);

        SpatialPosition first =
                new SpatialPosition(
                        coordinates,
                        new SpatialReferenceFrame("frame-a"));

        SpatialPosition second =
                new SpatialPosition(
                        coordinates,
                        new SpatialReferenceFrame("frame-b"));

        assertNotEquals(first, second);
    }

    @Test
    void rejectsNullCoordinates() {
        SpatialReferenceFrame referenceFrame =
                new SpatialReferenceFrame(
                        "solar-system-default");

        assertThrows(
                NullPointerException.class,
                () -> new SpatialPosition(
                        null,
                        referenceFrame));
    }

    @Test
    void rejectsNullReferenceFrame() {
        Vector3 coordinates =
                new Vector3(1.0, 2.0, 3.0);

        assertThrows(
                NullPointerException.class,
                () -> new SpatialPosition(
                        coordinates,
                        null));
    }
}
