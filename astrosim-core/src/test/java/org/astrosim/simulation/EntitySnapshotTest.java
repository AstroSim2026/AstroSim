package org.astrosim.simulation;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.astrosim.entity.EntityId;
import org.astrosim.math.Vector3;
import org.astrosim.space.SpatialPosition;
import org.astrosim.space.SpatialReferenceFrame;
import org.junit.jupiter.api.Test;

class EntitySnapshotTest {

    @Test
    void preservesEntityIdAndPosition() {
        EntityId entityId = EntityId.create();
        SpatialPosition position = position();

        EntitySnapshot entitySnapshot =
                new EntitySnapshot(entityId, position);

        assertSame(entityId, entitySnapshot.entityId());
        assertSame(position, entitySnapshot.position());
    }

    @Test
    void rejectsNullEntityId() {
        assertThrows(
                NullPointerException.class,
                () -> new EntitySnapshot(null, position()));
    }

    @Test
    void rejectsNullPosition() {
        assertThrows(
                NullPointerException.class,
                () -> new EntitySnapshot(EntityId.create(), null));
    }

    private SpatialPosition position() {
        return new SpatialPosition(
                new Vector3(1.0, 2.0, 3.0),
                new SpatialReferenceFrame(
                        "entity-snapshot-frame"));
    }
}
