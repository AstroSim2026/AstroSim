package org.astrosim.space;

import java.util.Objects;

/**
 * Opaque identifier for a spatial coordinate convention.
 *
 * <p>The frame does not contain its own origin, orientation, parent
 * frame or transformation logic. Relationships between reference
 * frames are external knowledge maintained by the Universe or other
 * geometry/knowledge components.</p>
 *
 * <p>When a frame is used by a {@link SimulationRequest}, its origin is
 * interpreted as the requester or observer for that request.</p>
 *
 * @param identifier non-blank frame identifier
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
