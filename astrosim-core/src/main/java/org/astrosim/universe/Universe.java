package org.astrosim.universe;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.astrosim.entity.EntityId;
import org.astrosim.entity.PhysicalEntity;
import org.astrosim.simulation.EntitySnapshot;
import org.astrosim.simulation.SimulationRequest;
import org.astrosim.simulation.Snapshot;

/**
 * Accumulated scientific knowledge about a simulated universe.
 *
 * <p>The initial Universe stores immutable snapshots only. It does not own a
 * registry of physical entities, privilege a spatial reference frame, rank
 * snapshots, or perform calculations.</p>
 */
public final class Universe {

    private final List<Snapshot> snapshots =
            new ArrayList<>();

    /**
     * Adds an immutable snapshot to the Universe's accumulated knowledge.
     *
     * @param snapshot snapshot to add
     */
    public void addSnapshot(
            Snapshot snapshot) {

        snapshots.add(
                Objects.requireNonNull(
                        snapshot,
                        "snapshot"));
    }

    /**
     * Returns snapshots containing the supplied physical entity.
     *
     * <p>Results preserve snapshot insertion order. The order has no ranking
     * semantics.</p>
     *
     * @param entity physical entity used as the query anchor
     * @return immutable list of snapshots containing the entity
     */
    public List<Snapshot> snapshotsContaining(
            PhysicalEntity entity) {

        Objects.requireNonNull(entity, "entity");

        EntityId entityId =
                entity.entityId();

        List<Snapshot> matches =
                new ArrayList<>();

        for (Snapshot snapshot : snapshots) {
            if (containsEntity(
                    snapshot,
                    entityId)) {

                matches.add(snapshot);
            }
        }

        return List.copyOf(matches);
    }

    /**
     * Returns snapshots eligible as source knowledge for the supplied query.
     *
     * <p>A snapshot is eligible only when it contains the requested entity and
     * its temporal and spatial resolutions are at least as fine as those
     * required by the query. Target time is intentionally not used as a hard
     * filter at this stage.</p>
     *
     * <p>Results preserve snapshot insertion order. The order has no ranking
     * semantics.</p>
     *
     * @param query snapshot knowledge query
     * @return immutable list of eligible snapshots
     */
    public List<Snapshot> snapshotsMatching(
            SnapshotQuery query) {

        Objects.requireNonNull(query, "query");

        EntityId entityId =
                query.entity().entityId();

        List<Snapshot> matches =
                new ArrayList<>();

        for (Snapshot snapshot : snapshots) {
            if (!containsEntity(
                    snapshot,
                    entityId)) {

                continue;
            }

            SimulationRequest request =
                    snapshot.descriptor()
                            .request();

            if (!request.temporalResolution()
                    .satisfies(
                            query.requiredTemporalResolution())) {

                continue;
            }

            if (!request.spatialResolution()
                    .satisfies(
                            query.requiredSpatialResolution())) {

                continue;
            }

            matches.add(snapshot);
        }

        return List.copyOf(matches);
    }

    private boolean containsEntity(
            Snapshot snapshot,
            EntityId entityId) {

        for (EntitySnapshot entitySnapshot
                : snapshot.entitySnapshots()) {

            if (entitySnapshot.entityId()
                    .equals(entityId)) {

                return true;
            }
        }

        return false;
    }
}
