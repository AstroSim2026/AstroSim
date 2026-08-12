package org.astrosim.simulation;

import org.astrosim.space.AngularSpatialRegion;
import org.astrosim.space.SimulationSpatialResolution;
import org.astrosim.space.SpatialReferenceFrame;
import org.astrosim.time.SimulationTemporalResolution;
import org.astrosim.time.SimulationTimeDuration;

import java.util.Objects;

/**
 * Immutable scientific request for a simulation result.
 *
 * <p>The spatial region is expressed in a requester-centred
 * {@link SpatialReferenceFrame}. For the purposes of this request, the
 * origin of that frame represents the requester or observer. The
 * relationship between this frame and other frames is external
 * Universe knowledge and is not stored in the request itself.</p>
 *
 * <p>The request defines scientific requirements only. Planning may
 * assess feasibility, choose calculation strategies and calculate at
 * finer internal resolutions, but must not alter the request.</p>
 */
public record SimulationRequest(
        SimulationTimeDuration time,
        SimulationTemporalResolution temporalResolution,
        AngularSpatialRegion spatialRegion,
        SimulationSpatialResolution spatialResolution) {

    public SimulationRequest {
        Objects.requireNonNull(time, "time");
        Objects.requireNonNull(temporalResolution, "temporalResolution");
        Objects.requireNonNull(spatialRegion, "spatialRegion");
        Objects.requireNonNull(spatialResolution, "spatialResolution");
    }
}
