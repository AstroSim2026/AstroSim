package org.astrosim.universe;

import org.astrosim.entity.EntityId;
import org.astrosim.entity.PhysicalEntity;
import org.astrosim.simulation.Snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Accumulated scientific knowledge about a simulated universe.
 *
 * <p>The initial Universe stores immutable snapshots only. It does not own a
 * registry of physical entities, privilege a spatial reference frame, rank
 * snapshots, or perform calculations.</p>
 */
public final class Universe {

    private final List<Snapshot> snapshots = new ArrayList<>();

    public void addSnapshot(Snapshot snapshot) {
        snapshots.add(Objects.requireNonNull(snapshot, "snapshot"));
    }

    /**
     * Returns snapshots containing the supplied physical entity.
     *
     * <p>Results preserve insertion order. That order has no ranking
     * semantics.</p>
     */
    public List<Snapshot> snapshotsContaining(PhysicalEntity entity) {
        Objects.requireNonNull(entity, "entity");

        EntityId entityId = entity.entityId();
        List<Snapshot> matches = new ArrayList<>();

        for (Snapshot snapshot : snapshots) {
            boolean containsEntity =
                    snapshot.entitySnapshots().stream()
                            .anyMatch(entitySnapshot ->
                                    entitySnapshot.entityId()
                                            .equals(entityId));

            if (containsEntity) {
                matches.add(snapshot);
            }
        }

        return List.copyOf(matches);
    }
}
