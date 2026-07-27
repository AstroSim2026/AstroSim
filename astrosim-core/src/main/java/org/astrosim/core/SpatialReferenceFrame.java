package org.astrosim.core;

import java.util.Objects;

/**
 * Identifies a spatial coordinate frame.
 *
 * <p>A reference frame is an arbitrary coordinate convention. It does not
 * contain astronomical assumptions and does not know how it relates to
 * other frames. Relationships between frames are calculated elsewhere
 * from available knowledge.</p>
 *
 * @param identifier stable human-readable identifier
 */
public record SpatialReferenceFrame(String identifier) {

    public SpatialReferenceFrame {
        Objects.requireNonNull(identifier, "identifier");

        if (identifier.isBlank()) {
            throw new IllegalArgumentException(
                    "Spatial reference-frame identifier must not be blank");
        }
    }
}
