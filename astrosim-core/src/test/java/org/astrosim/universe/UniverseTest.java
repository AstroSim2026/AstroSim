package org.astrosim.universe;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.astrosim.entity.EntityId;
import org.astrosim.entity.PhysicalEntity;
import org.astrosim.math.Vector3;
import org.astrosim.simulation.EntitySnapshot;
import org.astrosim.simulation.SimulationTestData;
import org.astrosim.simulation.Snapshot;
import org.astrosim.simulation.SnapshotDescriptor;
import org.astrosim.space.SpatialPosition;
import org.astrosim.space.SpatialReferenceFrame;
import org.junit.jupiter.api.Test;

class UniverseTest {

    @Test
    void returnsEmptyListWhenUniverseContainsNoSnapshots() {
        Universe universe = new Universe();
        PhysicalEntity entity =
                new PhysicalEntity(EntityId.create());

        assertTrue(
                universe.snapshotsContaining(entity).isEmpty());
    }

    @Test
    void returnsOnlySnapshotsContainingEntity() {
        Universe universe = new Universe();
        PhysicalEntity entity =
                new PhysicalEntity(EntityId.create());
        Snapshot matching =
                snapshotContaining(entity.entityId());
        Snapshot other =
                snapshotContaining(EntityId.create());

        universe.addSnapshot(matching);
        universe.addSnapshot(other);

        List<Snapshot> snapshots =
                universe.snapshotsContaining(entity);

        assertEquals(1, snapshots.size());
        assertSame(matching, snapshots.get(0));
    }

    @Test
    void returnsAllMatchingSnapshotsInInsertionOrder() {
        Universe universe = new Universe();
        PhysicalEntity entity =
                new PhysicalEntity(EntityId.create());
        Snapshot first =
                snapshotContaining(entity.entityId());
        Snapshot second =
                snapshotContaining(entity.entityId());

        universe.addSnapshot(first);
        universe.addSnapshot(second);

        List<Snapshot> snapshots =
                universe.snapshotsContaining(entity);

        assertEquals(2, snapshots.size());
        assertSame(first, snapshots.get(0));
        assertSame(second, snapshots.get(1));
    }

    @Test
    void returnsUnmodifiableList() {
        Universe universe = new Universe();
        PhysicalEntity entity =
                new PhysicalEntity(EntityId.create());

        universe.addSnapshot(
                snapshotContaining(entity.entityId()));

        List<Snapshot> snapshots =
                universe.snapshotsContaining(entity);

        assertThrows(
                UnsupportedOperationException.class,
                () -> snapshots.add(
                        snapshotContaining(entity.entityId())));
    }

    @Test
    void rejectsNullSnapshot() {
        Universe universe = new Universe();

        assertThrows(
                NullPointerException.class,
                () -> universe.addSnapshot(null));
    }

    @Test
    void rejectsNullPhysicalEntity() {
        Universe universe = new Universe();

        assertThrows(
                NullPointerException.class,
                () -> universe.snapshotsContaining(null));
    }

    private Snapshot snapshotContaining(EntityId entityId) {
        return new Snapshot(
                new SnapshotDescriptor(
                        SimulationTestData.request()),
                List.of(
                        new EntitySnapshot(
                                entityId,
                                position())));
    }

    private SpatialPosition position() {
        return new SpatialPosition(
                new Vector3(1.0, 2.0, 3.0),
                new SpatialReferenceFrame(
                        "universe-test-frame"));
    }
}
