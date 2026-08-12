package org.astrosim.simulation;

import org.astrosim.math.Vector3;
import org.astrosim.space.AngularDistance;
import org.astrosim.space.AngularDistanceUnit;
import org.astrosim.space.AngularSpatialRegion;
import org.astrosim.space.SimulationSpatialResolution;
import org.astrosim.space.SpatialDirection;
import org.astrosim.space.SpatialReferenceFrame;
import org.astrosim.time.SimulationTemporalResolution;
import org.astrosim.time.SimulationTimeDuration;
import org.astrosim.time.SimulationTimeUnit;

import java.util.List;

public final class SimulationTestData {

    private SimulationTestData() {
    }

    public static SimulationRequest request() {
        return new SimulationRequest(
                new SimulationTimeDuration(
                        0L,
                        SimulationTimeUnit.SECOND),
                new SimulationTemporalResolution(
                        new SimulationTimeDuration(
                                1L,
                                SimulationTimeUnit.SECOND)),
                new AngularSpatialRegion(
                        new SpatialDirection(
                                new Vector3(
                                        1.0,
                                        0.0,
                                        0.0),
                                new SpatialReferenceFrame(
                                        "observer-frame")),
                        new AngularDistance(
                                10L,
                                AngularDistanceUnit.ARCSECOND)),
                new SimulationSpatialResolution(
                        new AngularDistance(
                                1L,
                                AngularDistanceUnit.MICROARCSECOND)));
    }

    public static SnapshotDescriptor createDescriptor() {
        return new SnapshotDescriptor(request());
    }

    public static Snapshot createSnapshot(SnapshotDescriptor descriptor, List<EntitySnapshot> entitySnapshots) {
        return new Snapshot(descriptor, entitySnapshots);
    }
}
