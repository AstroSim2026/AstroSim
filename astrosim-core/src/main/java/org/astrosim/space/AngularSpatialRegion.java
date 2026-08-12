package org.astrosim.space;

import java.util.Objects;

/**
 * Represents a conical spatial region centred on a direction.
 *
 * <p>The angular radius is measured from the centre direction to the
 * boundary of the requested region.</p>
 */
public record AngularSpatialRegion(
        SpatialDirection centreDirection,
        AngularDistance angularRadius) {

    public AngularSpatialRegion {
        Objects.requireNonNull(centreDirection, "centreDirection");
        Objects.requireNonNull(angularRadius, "angularRadius");

        if (angularRadius.compareTo(AngularDistance.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Angular spatial-region radius must be greater than zero");
        }
    }
}
