package org.astrosim.universe;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

import org.astrosim.entity.EntityId;
import org.astrosim.entity.PhysicalEntity;
import org.astrosim.simulation.EntitySnapshot;
import org.astrosim.simulation.SimulationRequest;
import org.astrosim.simulation.Snapshot;
import org.astrosim.time.SimulationTimeDuration;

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

    /**
     * Returns eligible snapshots using the Universe's current preferred
     * ranking policy.
     *
     * <p>The initial policy ranks by absolute temporal proximity only.</p>
     *
     * @param query snapshot knowledge query
     * @return immutable ranked snapshots
     */
    public List<Snapshot> snapshotsRanked(
            SnapshotQuery query) {
        return snapshotsRanked(query, snapshotsMatching(query));
    }


    /**
     * Returns eligible snapshots using the Universe's current preferred
     * ranking policy.
     *
     * <p>The initial policy ranks by absolute temporal proximity only.</p>
     *
     * @param query snapshot knowledge query
     * @param snapshots snapshots matching knowledge query
     * @return immutable ranked snapshots
     */
    public List<Snapshot> snapshotsRanked(SnapshotQuery query, List<Snapshot> snapshots) {

        return snapshotsRankedByTimeProximity(query, snapshots);
    }

    /**
     * Returns eligible snapshots ordered by absolute temporal proximity to
     * the query target time.
     *
     * <p>Past and future snapshots are treated symmetrically. Equal-distance
     * snapshots retain their existing order.</p>
     *
     * @param query snapshot knowledge query
     * @return immutable snapshots ordered nearest target time first
     */
    public List<Snapshot> snapshotsRankedByTimeProximity(
            SnapshotQuery query) {
        return snapshotsRankedByTimeProximity(query, snapshotsMatching(query));
    }

    /**
     * Returns eligible snapshots ordered by absolute temporal proximity to
     * the query target time.
     *
     * <p>Past and future snapshots are treated symmetrically. Equal-distance
     * snapshots retain their existing order.</p>
     *
     * @param query snapshot knowledge query
     * @param snapshots snapshots matching knowledge query
     * @return immutable snapshots ordered nearest target time first
     */
    public List<Snapshot> snapshotsRankedByTimeProximity(
            SnapshotQuery query, List<Snapshot> snapshots) {

        List<Snapshot> ranked = new ArrayList<>(snapshots);

        ranked.sort(
                Comparator.comparing(
                        snapshot ->
                                snapshot.descriptor()
                                        .request()
                                        .time()
                                        .distanceTo(
                                                query.targetTime()),
                        SimulationTimeDuration::compareTo));

        return List.copyOf(ranked);
    }

    /**
     * Returns eligible snapshots ordered by temporal resolution.
     *
     * @param query snapshot knowledge query
     * @return immutable snapshots ordered the finest temporal resolution first
     */
    public List<Snapshot> snapshotsRankedByTemporalResolution(
            SnapshotQuery query) {
        return snapshotsRankedByTemporalResolution(query, snapshotsMatching(query));
    }

    /**
     * Returns eligible snapshots ordered by temporal resolution.
     *
     * @param query snapshot knowledge query
     * @param snapshots snapshots matching knowledge query
     * @return immutable snapshots ordered the finest temporal resolution first
     */
    public List<Snapshot> snapshotsRankedByTemporalResolution(
            SnapshotQuery query, List<Snapshot> snapshots) {
        List<Snapshot> ranked = new ArrayList<>(snapshots);

        ranked.sort(this::compareTemporalResolution);

        return List.copyOf(ranked);
    }


    /**
     * Returns eligible snapshots ordered by spatial resolution.
     *
     * @param query snapshot knowledge query
     * @return immutable snapshots ordered the finest spatial resolution first
     */
    public List<Snapshot> snapshotsRankedBySpatialResolution(
            SnapshotQuery query) {
        return snapshotsRankedBySpatialResolution(query, snapshotsMatching(query));
    }

    /**
     * Returns eligible snapshots ordered by spatial resolution.
     *
     * @param query snapshot knowledge query
     * @param snapshots snapshots matching knowledge query
     * @return immutable snapshots ordered the finest spatial resolution first
     */
    public List<Snapshot> snapshotsRankedBySpatialResolution(
            SnapshotQuery query, List<Snapshot> snapshots) {
        List<Snapshot> ranked = new ArrayList<>(snapshots);

        ranked.sort(this::compareSpatialResolution);

        return List.copyOf(ranked);
    }

    private int compareTemporalResolution(
            Snapshot first,
            Snapshot second) {

        var firstResolution =
                first.descriptor()
                        .request()
                        .temporalResolution();

        var secondResolution =
                second.descriptor()
                        .request()
                        .temporalResolution();

        boolean firstSatisfiesSecond =
                firstResolution.satisfies(
                        secondResolution);

        boolean secondSatisfiesFirst =
                secondResolution.satisfies(
                        firstResolution);

        if (firstSatisfiesSecond
                == secondSatisfiesFirst) {

            return 0;
        }

        return firstSatisfiesSecond
                ? -1
                : 1;
    }

    private int compareSpatialResolution(
            Snapshot first,
            Snapshot second) {

        var firstResolution =
                first.descriptor()
                        .request()
                        .spatialResolution();

        var secondResolution =
                second.descriptor()
                        .request()
                        .spatialResolution();

        boolean firstSatisfiesSecond =
                firstResolution.satisfies(
                        secondResolution);

        boolean secondSatisfiesFirst =
                secondResolution.satisfies(
                        firstResolution);

        if (firstSatisfiesSecond
                == secondSatisfiesFirst) {

            return 0;
        }

        return firstSatisfiesSecond
                ? -1
                : 1;
    }
}
