package org.astrosim.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EntitySnapshotTest {

    @Test
    void preservesEntityId() {
        EntityId entityId = EntityId.create();

        EntitySnapshot entitySnapshot =
                new EntitySnapshot(entityId);

        assertSame(entityId, entitySnapshot.entityId());
    }

    @Test
    void rejectsNullEntityId() {
        assertThrows(
                NullPointerException.class,
                () -> new EntitySnapshot(null));
    }
}
