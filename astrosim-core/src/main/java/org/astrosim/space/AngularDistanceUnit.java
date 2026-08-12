package org.astrosim.space;

/**
 * Units used to represent angular distances.
 *
 * <p>Each coarser unit is an exact integral multiple of the next finer
 * unit. This permits exact comparison without floating-point arithmetic.</p>
 */
public enum AngularDistanceUnit {

    MICROARCSECOND(1L),
    MILLIARCSECOND(1_000 * MICROARCSECOND.microarcseconds()),
    ARCSECOND(1_000 * MILLIARCSECOND.microarcseconds()),
    ARCMINUTE(60 * ARCSECOND.microarcseconds()),
    DEGREE(60 * ARCMINUTE.microarcseconds());

    private final long microarcseconds;

    AngularDistanceUnit(long microarcseconds) {
        this.microarcseconds = microarcseconds;
    }

    public boolean isFinerThan(AngularDistanceUnit other) {
        return microarcseconds < other.microarcseconds;
    }

    public long conversionFactorTo(AngularDistanceUnit finerUnit) {
        if (finerUnit.microarcseconds > microarcseconds) {
            throw new IllegalArgumentException(
                    "Cannot convert to a coarser angular unit using a multiplication factor");
        }

        return microarcseconds / finerUnit.microarcseconds;
    }

    long microarcseconds() {
        return microarcseconds;
    }
}
