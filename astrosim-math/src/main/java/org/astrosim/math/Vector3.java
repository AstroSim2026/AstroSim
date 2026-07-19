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
     * The zero vector (0, 0, 0).
     */
    public static final Vector3 ZERO =
            new Vector3(0.0, 0.0, 0.0);

    /**
     * Unit vector in the positive x direction.
     */
    public static final Vector3 UNIT_X =
            new Vector3(1.0, 0.0, 0.0);

    /**
     * Unit vector in the positive y direction.
     */
    public static final Vector3 UNIT_Y =
            new Vector3(0.0, 1.0, 0.0);

    /**
     * Unit vector in the positive z direction.
     */
    public static final Vector3 UNIT_Z =
            new Vector3(0.0, 0.0, 1.0);


    /**
     * Creates an immutable three-dimensional vector.
     *
     * <p>The supplied components are stored exactly as provided, with one
     * exception: both {@code +0.0} and {@code -0.0} are canonicalised to
     * {@code +0.0}. This ensures that mathematically equivalent zero vectors
     * compare as equal and produce identical hash codes.</p>
     *
     * <p>This class represents mathematical vectors rather than the raw IEEE-754
     * representation of floating-point values. Since positive and negative zero
     * are mathematically identical, all zero components are normalised to
     * {@code +0.0} when the vector is created.</p>
     */
    public Vector3 {

        x = (x == 0.0) ? 0.0 : x;
        y = (y == 0.0) ? 0.0 : y;
        z = (z == 0.0) ? 0.0 : z;
    }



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
     * Returns the vector pointing in the opposite direction.
     *
     * The negated vector has the same magnitude as this vector but points in
     * the opposite direction.
     *
     * Typical applications include:
     * <ul>
     *   <li>reversing direction,</li>
     *   <li>vector subtraction,</li>
     *   <li>physics calculations involving opposite forces or velocities.</li>
     * </ul>
     *
     * @return the negated vector
     */
    public Vector3 negate() {
        return new Vector3(-x(), -y(), -z());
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


    /**
     * Returns the vector cross product of this vector and the supplied vector.
     *
     * The cross product is defined only for three-dimensional vectors.
     *
     * The returned vector:
     * <ul>
     *   <li>is perpendicular to both input vectors,</li>
     *   <li>follows the right-hand rule,</li>
     *   <li>has magnitude equal to the area of the parallelogram formed by
     *       the two vectors.</li>
     * </ul>
     *
     * Typical applications include:
     * <ul>
     *   <li>angular momentum,</li>
     *   <li>torque,</li>
     *   <li>surface normals,</li>
     *   <li>orbital plane calculations.</li>
     * </ul>
     *
     * See:
     * https://en.wikipedia.org/wiki/Cross_product
     *
     * @param other the other vector
     * @return the vector cross product
     */
    public Vector3 cross(Vector3 other) {
        return new Vector3(
                y() * other.z() - z() * other.y(),
                z() * other.x() - x() * other.z(),
                x() * other.y() - y() * other.x());
    }

    /**
     * Returns the square of this vector's magnitude.
     *
     * The squared magnitude is equal to the dot product of the vector with
     * itself. It is frequently used where only relative vector lengths are
     * required, avoiding the cost of computing a square root.
     *
     * Typical applications include:
     * <ul>
     *   <li>distance comparisons,</li>
     *   <li>collision detection,</li>
     *   <li>gravitational calculations,</li>
     *   <li>normalisation.</li>
     * </ul>
     *
     * See:
     * https://en.wikipedia.org/wiki/Euclidean_vector#Length
     *
     * @return the squared magnitude of this vector
     */
    public double magnitudeSquared() {
        return dot(this);
    }

    /**
     * Returns the magnitude (Euclidean length) of this vector.
     *
     * The magnitude is the distance from the origin to the point represented
     * by this vector.
     *
     * Typical applications include:
     * <ul>
     *   <li>distance calculations,</li>
     *   <li>vector normalisation,</li>
     *   <li>velocity and acceleration calculations.</li>
     * </ul>
     *
     * See:
     * https://en.wikipedia.org/wiki/Euclidean_vector#Length
     *
     * @return the magnitude of this vector
     */
    public double magnitude() {
        return Math.sqrt(magnitudeSquared());
    }

    /**
     * Returns a unit vector in the same direction as this vector.
     *
     * If this vector is the zero vector, the zero vector is returned.
     *
     * The returned vector has magnitude 1.0 unless this vector is the zero
     * vector.
     *
     * Typical applications include:
     * <ul>
     *   <li>direction calculations,</li>
     *   <li>physics simulations,</li>
     *   <li>surface normals,</li>
     *   <li>vector projections.</li>
     * </ul>
     *
     * See:
     * https://en.wikipedia.org/wiki/Unit_vector
     *
     * @return the normalized vector
     */
    public Vector3 normalize() {

        if (equals(ZERO)) {
            return ZERO;
        }

        return divide(magnitude());
    }

    /**
     * Returns the squared Euclidean distance between this vector and the
     * specified vector.
     *
     * <p>This method avoids computing a square root and is therefore more
     * efficient than {@link #distance(Vector3)} when only relative distances
     * are required.</p>
     *
     * <p>Typical applications include:</p>
     * <ul>
     *   <li>collision detection,</li>
     *   <li>nearest-neighbour searches,</li>
     *   <li>distance comparisons.</li>
     * </ul>
     *
     * @param other the vector to measure the distance to
     *
     * @return the squared distance between this vector and {@code other}
     */
    public double distanceSquared(Vector3 other) {
        return subtract(other).magnitudeSquared();
    }


    /**
     * Returns the Euclidean distance between this vector and the specified
     * vector.
     *
     * <p>This method returns the length of the vector joining this vector to
     * {@code other}.</p>
     *
     * <p>Typical applications include:</p>
     * <ul>
     *   <li>collision detection,</li>
     *   <li>orbital mechanics,</li>
     *   <li>nearest-neighbour searches.</li>
     * </ul>
     *
     * @param other the vector to measure the distance to
     *
     * @return the distance between this vector and {@code other}
     */
    public double distance(Vector3 other) {
        return Math.sqrt(distanceSquared(other));
    }


}