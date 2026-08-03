package org.astrosim.core;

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
        SnapshotDescriptor descriptor = SimulationTestData.createDescriptor();
        EntitySnapshot first =
                new EntitySnapshot(EntityId.create());
        EntitySnapshot second =
                new EntitySnapshot(EntityId.create());

        Snapshot snapshot =
                SimulationTestData.createSnapshot(descriptor,
                        List.of(first, second));

        assertSame(descriptor, snapshot.descriptor());
        assertSame(first, snapshot.entitySnapshots().get(0));
        assertSame(second, snapshot.entitySnapshots().get(1));
    }

    @Test
    void acceptsEmptyEntitySnapshotCollection() {
        Snapshot snapshot =
                SimulationTestData.createSnapshot(SimulationTestData.createDescriptor(), List.of());

        assertTrue(snapshot.entitySnapshots().isEmpty());
    }

    @Test
    void defensivelyCopiesEntitySnapshots() {
        List<EntitySnapshot> source =
                new ArrayList<>();

        Snapshot snapshot =
                SimulationTestData.createSnapshot(SimulationTestData.createDescriptor(), source);

        source.add(
                new EntitySnapshot(EntityId.create()));

        assertTrue(snapshot.entitySnapshots().isEmpty());
    }

    @Test
    void exposesUnmodifiableEntitySnapshots() {
        Snapshot snapshot =
                SimulationTestData.createSnapshot(
                        SimulationTestData.createDescriptor(),
                        List.of(
                                new EntitySnapshot(
                                        EntityId.create())));

        assertThrows(
                UnsupportedOperationException.class,
                () -> snapshot.entitySnapshots().add(
                        new EntitySnapshot(
                                EntityId.create())));
    }

    @Test
    void acceptsSameEntityInDifferentSnapshots() {
        EntityId entityId = EntityId.create();

        Snapshot first =
                SimulationTestData.createSnapshot(
                        SimulationTestData.createDescriptor(),
                        List.of(
                                new EntitySnapshot(entityId)));

        Snapshot second =
                SimulationTestData.createSnapshot(
                        SimulationTestData.createDescriptor(),
                        List.of(
                                new EntitySnapshot(entityId)));

        assertEquals(
                entityId,
                first.entitySnapshots().get(0).entityId());

        assertEquals(
                entityId,
                second.entitySnapshots().get(0).entityId());
    }

    @Test
    void rejectsRepeatedEntityWithinOneSnapshot() {
        EntityId entityId = EntityId.create();

        assertThrows(
                IllegalArgumentException.class,
                () -> SimulationTestData.createSnapshot(
                        SimulationTestData.createDescriptor(),
                        List.of(
                                new EntitySnapshot(entityId),
                                new EntitySnapshot(entityId))));
    }

    @Test
    void rejectsNullDescriptor() {
        assertThrows(
                NullPointerException.class,
                () -> SimulationTestData.createSnapshot(null, List.of()));
    }

    @Test
    void rejectsNullEntitySnapshotCollection() {
        assertThrows(
                NullPointerException.class,
                () -> SimulationTestData.createSnapshot(SimulationTestData.createDescriptor(), null));
    }

    @Test
    void rejectsNullEntitySnapshot() {
        List<EntitySnapshot> source =
                new ArrayList<>();
        source.add(null);

        assertThrows(
                NullPointerException.class,
                () -> SimulationTestData.createSnapshot(SimulationTestData.createDescriptor(), source));
    }
}
