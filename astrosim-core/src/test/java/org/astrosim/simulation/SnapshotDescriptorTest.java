package org.astrosim.simulation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SnapshotDescriptorTest {

    @Test
    void preservesRequest() {
        SimulationRequest request =
                SimulationTestData.request();

        SnapshotDescriptor descriptor =
                new SnapshotDescriptor(request);

        assertSame(request, descriptor.request());
    }

    @Test
    void rejectsNullRequest() {
        assertThrows(
                NullPointerException.class,
                () -> new SnapshotDescriptor(null));
    }
}
