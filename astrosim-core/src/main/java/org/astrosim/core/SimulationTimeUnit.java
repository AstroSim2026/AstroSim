package org.astrosim.core;

/**
 * Units used to represent simulation time values.
 *
 * <p>Each unit is an exact integral multiple of every finer adjacent unit.
 * This permits exact conversion without floating-point arithmetic.</p>
 */
public enum SimulationTimeUnit {

    NANOSECOND(1L),
    MICROSECOND(1_000L * NANOSECOND.nanoseconds()),
    MILLISECOND(1_000L * MICROSECOND.nanoseconds()),
    SECOND(1_000L * MILLISECOND.nanoseconds()),
    MINUTE(60L * SECOND.nanoseconds()),
    HOUR(60L * MINUTE.nanoseconds()),
    DAY(24 * HOUR.nanoseconds());

    private final long nanoseconds;

    SimulationTimeUnit(long nanoseconds) {
        this.nanoseconds = nanoseconds;
    }

    public boolean isFinerThan(SimulationTimeUnit other) {
        return nanoseconds < other.nanoseconds;
    }

    public long conversionFactorTo(SimulationTimeUnit finerUnit) {
        if (finerUnit.nanoseconds > nanoseconds) {
            throw new IllegalArgumentException(
                    "Cannot convert to a coarser unit using a multiplication factor");
        }

        return nanoseconds / finerUnit.nanoseconds;
    }

    long nanoseconds() {
        return nanoseconds;
    }
}
