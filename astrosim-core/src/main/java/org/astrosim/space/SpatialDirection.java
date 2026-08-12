package org.astrosim.space;

import java.util.Objects;

import org.astrosim.math.Vector3;

/**
 * Represents a direction expressed in a spatial reference frame.
 *
 * <p>The supplied vector is preserved and is not normalised automatically.
 * Geometry code may normalise it when a unit direction is required.</p>
 */
public record SpatialDirection(
        Vector3 vector,
        SpatialReferenceFrame referenceFrame) {

    public SpatialDirection {
        Objects.requireNonNull(vector, "vector");
        Objects.requireNonNull(referenceFrame, "referenceFrame");

        if (vector.equals(Vector3.ZERO)) {
            throw new IllegalArgumentException(
                    "Spatial direction vector must not be zero");
        }
    }
}
