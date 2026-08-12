package org.astrosim.simulation;

import org.astrosim.entity.EntityId;
import org.astrosim.math.Vector3;
import org.astrosim.space.SpatialPosition;
import org.astrosim.space.SpatialReferenceFrame;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SnapshotTest {

    @Test
    void preservesDescriptorAndEntitySnapshots() {
        SnapshotDescriptor descriptor = descriptor();
        EntitySnapshot first = new EntitySnapshot(
                EntityId.create(), new SpatialPosition(new Vector3(2.0, 3.0, 4.0),
                new SpatialReferenceFrame("requester_frame")));
        EntitySnapshot second = new EntitySnapshot(
                EntityId.create(), new SpatialPosition(new Vector3(3.0, 4.0, 5.0),
                new SpatialReferenceFrame("requester_frame")));

        Snapshot snapshot =
                new Snapshot(descriptor,
                        List.of(first, second));

        assertSame(descriptor, snapshot.descriptor());
        assertSame(first, snapshot.entitySnapshots().get(0));
        assertSame(second, snapshot.entitySnapshots().get(1));
    }

    @Test
    void acceptsEmptyEntitySnapshotCollection() {
        Snapshot snapshot =
                new Snapshot(SimulationTestData.createDescriptor(), List.of());

        assertTrue(snapshot.entitySnapshots().isEmpty());
    }

    @Test
    void defensivelyCopiesEntitySnapshots() {
        List<EntitySnapshot> entitySnapshots =
                new ArrayList<>();

        Snapshot snapshot =
                new Snapshot(SimulationTestData.createDescriptor(), entitySnapshots);

        entitySnapshots.add(new EntitySnapshot(
                EntityId.create(), new SpatialPosition(new Vector3(2.0, 3.0, 4.0),
                new SpatialReferenceFrame("requester_frame"))));

        assertTrue(snapshot.entitySnapshots().isEmpty());
    }

    @Test
    void exposesUnmodifiableEntitySnapshots() {
        Snapshot snapshot =
                new Snapshot(
                        SimulationTestData.createDescriptor(),
                        List.of(new EntitySnapshot(
                                EntityId.create(), new SpatialPosition(new Vector3(4.0, 5.0, 6.0),
                                new SpatialReferenceFrame("requester_frame")))));

        assertThrows(
                UnsupportedOperationException.class,
                () -> snapshot.entitySnapshots().add(
                        new EntitySnapshot(
                                EntityId.create(), new SpatialPosition(new Vector3(5.0, 6.0, 7.0),
                                new SpatialReferenceFrame("requester_frame")))));
    }

    @Test
    void acceptsSameEntityInDifferentSnapshots() {
        EntityId entityId = EntityId.create();
        EntitySnapshot firstState =
                new EntitySnapshot(entityId, new SpatialPosition(new Vector3(6.0, 7.0, 8.0),
                        new SpatialReferenceFrame("requester_frame")));
        EntitySnapshot secondState =
                new EntitySnapshot(entityId, new SpatialPosition(new Vector3(7.0, 8.0, 9.0),
                        new SpatialReferenceFrame("requester_frame")));

        Snapshot firstSnapshot =
                new Snapshot(descriptor(), List.of(firstState));
        Snapshot secondSnapshot =
                new Snapshot(descriptor(), List.of(secondState));

        assertEquals(
                entityId,
                firstSnapshot.entitySnapshots()
                        .get(0)
                        .entityId());
        assertEquals(
                entityId,
                secondSnapshot.entitySnapshots()
                        .get(0)
                        .entityId());
    }

    @Test
    void rejectsRepeatedEntityWithinOneSnapshot() {
        EntityId entityId = EntityId.create();
        EntitySnapshot firstState =
                new EntitySnapshot(entityId, new SpatialPosition(new Vector3(6.0, 7.0, 8.0),
                        new SpatialReferenceFrame("requester_frame")));
        EntitySnapshot secondState =
                new EntitySnapshot(entityId, new SpatialPosition(new Vector3(7.0, 8.0, 9.0),
                        new SpatialReferenceFrame("requester_frame")));

        assertThrows(
                IllegalArgumentException.class,
                () -> new Snapshot(
                        descriptor(),
                        List.of(firstState, secondState)));
    }

    @Test
    void rejectsNullDescriptor() {
        assertThrows(
                NullPointerException.class,
                () -> new Snapshot(null, List.of()));
    }

    @Test
    void rejectsNullEntitySnapshotCollection() {
        assertThrows(
                NullPointerException.class,
                () -> new Snapshot(descriptor(), null));
    }

    @Test
    void rejectsNullEntitySnapshot() {
        List<EntitySnapshot> entitySnapshots =
                new ArrayList<>();
        entitySnapshots.add(null);

        assertThrows(
                NullPointerException.class,
                () -> new Snapshot(
                        descriptor(),
                        entitySnapshots));
    }

    private SnapshotDescriptor descriptor() {
        return new SnapshotDescriptor(
                SimulationTestData.request());
    }

}
