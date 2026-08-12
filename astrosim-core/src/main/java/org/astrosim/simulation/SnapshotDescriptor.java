package org.astrosim.simulation;

import java.util.Objects;

/**
 * Scientific context required to interpret a snapshot independently.
 *
 * @param request originating simulation request
 */
public record SnapshotDescriptor(SimulationRequest request) {

    public SnapshotDescriptor {
        Objects.requireNonNull(request, "request");
    }
}
