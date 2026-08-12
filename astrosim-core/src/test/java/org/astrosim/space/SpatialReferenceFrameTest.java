package org.astrosim.space;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class SpatialReferenceFrameTest {

    @Test
    void preservesIdentifier() {
        String identifier = "solar-system-default";

        SpatialReferenceFrame referenceFrame =
                new SpatialReferenceFrame(identifier);

        assertEquals(identifier, referenceFrame.identifier());
    }

    @Test
    void framesWithSameIdentifierAreEqual() {
        String identifier = "solar-system-default";

        SpatialReferenceFrame first =
                new SpatialReferenceFrame(identifier);

        SpatialReferenceFrame second =
                new SpatialReferenceFrame(identifier);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void framesWithDifferentIdentifiersAreNotEqual() {
        SpatialReferenceFrame first =
                new SpatialReferenceFrame("frame-a");

        SpatialReferenceFrame second =
                new SpatialReferenceFrame("frame-b");

        assertNotEquals(first, second);
    }

    @Test
    void rejectsNullIdentifier() {
        assertThrows(
                NullPointerException.class,
                () -> new SpatialReferenceFrame(null));
    }

    @Test
    void rejectsEmptyIdentifier() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new SpatialReferenceFrame(""));
    }

    @Test
    void rejectsWhitespaceOnlyIdentifier() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new SpatialReferenceFrame("   "));
    }
}
