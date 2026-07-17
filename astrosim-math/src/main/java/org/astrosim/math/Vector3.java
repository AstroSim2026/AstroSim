package org.astrosim.math;

/**
 * Immutable three-dimensional vector in Cartesian coordinates. *
 * <p>
 * This class represents a mathematical vector only. It intentionally contains
 * no astronomy or physics specific behaviour.
 * </p>
 */
public record Vector3(double x,
                      double y, double z) {
    /**
     *
     * Returns the vector sum of this vector and {@code other}. *
     *
     * @param other vector to add
     * @return new vector representing {@code this + other}
     */
    public Vector3 add(Vector3 other) {
        return new Vector3(x() + other.x(),
                y() + other.y(),
                z() + other.z());
    }

    /**
     * Returns the vector difference of this vector and {@code other}. *
     *
     * @param other vector to subtract
     * @return new vector representing {@code this - other}
     */
    public Vector3 subtract(Vector3 other) {
        return new Vector3(x() - other.x(),
                y() - other.y(),
                z() - other.z());
    }

    /**
     * Returns the additive inverse of this vector. *
     *
     * @return {@code -this}
     */
    public Vector3 negate() {
        return new Vector3(-x(),
                -y(),
                -z());
    }

    /**
     * Returns this vector multiplied by the supplied scalar.
     *
     * @param scalar scalar multiplier
     * @return scaled vector
     */
    public Vector3 multiply(double scalar) {
        return new Vector3(
                x() * scalar,
                y() * scalar,
                z() * scalar);
    }

    /**
     * Returns this vector divided by the supplied scalar.
     *
     * Division follows normal IEEE-754 floating-point semantics.
     *
     * @param scalar scalar divisor
     * @return scaled vector
     */
    public Vector3 divide(double scalar) {
        return new Vector3(
                x() / scalar,
                y() / scalar,
                z() / scalar);
    }

    /**
     * Returns the dot (scalar) product of this vector and the supplied vector.
     *
     * @param other the other vector
     * @return the scalar dot product
     */

    public double dot(Vector3 other) {
        return x() * other.x()
                + y() * other.y()
                + z() * other.z();
    }
}