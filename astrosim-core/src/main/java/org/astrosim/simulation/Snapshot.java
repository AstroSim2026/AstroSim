package org.astrosim.simulation;

import org.astrosim.entity.EntityId;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Immutable view of the requested region in one scientific context.
 *
 * @param descriptor context required to interpret this snapshot
 * @param entitySnapshots calculated entity states in this snapshot
 */
public record Snapshot(
        SnapshotDescriptor descriptor,
        List<EntitySnapshot> entitySnapshots) {

    public Snapshot {
        Objects.requireNonNull(descriptor, "descriptor");
        Objects.requireNonNull(entitySnapshots, "entitySnapshots");

        entitySnapshots = List.copyOf(entitySnapshots);

        Set<EntityId> entityIds = new HashSet<>();

        for (EntitySnapshot entitySnapshot : entitySnapshots) {
            if (!entityIds.add(entitySnapshot.entityId())) {
                throw new IllegalArgumentException(
                        "An entity may occur only once in a snapshot");
            }
        }
    }
}
