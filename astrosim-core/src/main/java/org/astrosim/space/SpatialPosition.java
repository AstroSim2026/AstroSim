package org.astrosim.space;

import java.util.Objects;

import org.astrosim.math.Vector3;

/**
 * Represents a position expressed in a particular spatial reference frame.
 *
 * <p>The same coordinate values in different reference frames do not
 * necessarily represent the same physical location.</p>
 *
 * @param coordinates coordinates expressed in the supplied frame
 * @param referenceFrame frame in which the coordinates are expressed
 */
public record SpatialPosition(
        Vector3 coordinates,
        SpatialReferenceFrame referenceFrame) {

    public SpatialPosition {
        Objects.requireNonNull(coordinates, "coordinates");
        Objects.requireNonNull(referenceFrame, "referenceFrame");
    }
}
