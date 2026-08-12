package org.astrosim.entity;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EntityIdTest {

    @Test
    void preservesUuid() {
        UUID value = UUID.randomUUID();

        EntityId entityId = new EntityId(value);

        assertSame(value, entityId.value());
    }

    @Test
    void createsEntityId() {
        EntityId entityId = EntityId.create();

        assertNotNull(entityId);
        assertNotNull(entityId.value());
    }

    @Test
    void rejectsNullUuid() {
        assertThrows(
                NullPointerException.class,
                () -> new EntityId(null));
    }
}
