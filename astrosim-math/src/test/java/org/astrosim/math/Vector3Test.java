package org.astrosim.math;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

class Vector3Test {
    @Test
    void shouldExposeCoordinates() {
        Vector3 vector = new Vector3(1.0, 2.0, 3.0);
        assertEquals(1.0, vector.x());
        assertEquals(2.0, vector.y());
        assertEquals(3.0, vector.z());
    }

    @Test
    void shouldCompareEqualVectors() {
        Vector3 left = new Vector3(1.0, 2.0, 3.0);
        Vector3 right = new Vector3(1.0, 2.0, 3.0);
        assertEquals(left, right);
    }

    @Test
    void shouldAddVectors() {
        Vector3 left = new Vector3(1.0, 2.0, 3.0);
        Vector3 right = new Vector3(4.0, 5.0, 6.0);
        Vector3 result = left.add(right);
        assertEquals(new Vector3(5.0, 7.0, 9.0), result);
    }

    @Test
    void shouldSubtractVectors() {
        Vector3 left = new Vector3(5.0, 7.0, 9.0);
        Vector3 right = new Vector3(1.0, 2.0, 3.0);
        Vector3 result = left.subtract(right);
        assertEquals(new Vector3(4.0, 5.0, 6.0), result);
    }

    @Test
    void shouldNegateVector() {
        Vector3 vector = new Vector3(1.0, -2.0, 3.0);
        Vector3 result = vector.negate();
        assertEquals(new Vector3(-1.0, 2.0, -3.0), result);
    }

    @Test
    void shouldRemainImmutable() {
        Vector3 original = new Vector3(1.0, 2.0, 3.0);
        Vector3 result = original.negate();
        assertEquals(new Vector3(1.0, 2.0, 3.0), original);
        assertNotSame(original, result);
    }
}