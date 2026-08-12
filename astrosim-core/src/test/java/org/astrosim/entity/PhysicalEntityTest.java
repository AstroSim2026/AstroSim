package org.astrosim.entity;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class PhysicalEntityTest {

    @Test
    void preservesEntityId() {
        EntityId entityId =
                EntityId.create();

        PhysicalEntity entity =
                new PhysicalEntity(entityId);

        assertSame(entityId, entity.entityId());
    }

    @Test
    void rejectsNullEntityId() {
        assertThrows(
                NullPointerException.class,
                () -> new PhysicalEntity(null));
    }
}
