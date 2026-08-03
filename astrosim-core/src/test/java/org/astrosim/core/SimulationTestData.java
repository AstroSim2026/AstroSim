package org.astrosim.core;

import org.astrosim.math.Vector3;

import java.util.List;

final class SimulationTestData {

    private SimulationTestData() {
    }

    static SimulationRequest request() {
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

    static SnapshotDescriptor createDescriptor() {
        return new SnapshotDescriptor(request());
    }

    static Snapshot createSnapshot(SnapshotDescriptor descriptor, List<EntitySnapshot> entitySnapshots) {
        return new Snapshot(descriptor, entitySnapshots);
    }
}
