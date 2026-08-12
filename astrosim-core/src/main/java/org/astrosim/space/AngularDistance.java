package org.astrosim.space;

import java.util.Objects;

/**
 * Represents a signed angular displacement.
 *
 * <p>The supplied value and unit are preserved. Simplification occurs only
 * when explicitly requested or when physical values are compared.</p>
 */
public record AngularDistance(
        long value,
        AngularDistanceUnit unit)
        implements Comparable<AngularDistance> {

    public static final AngularDistance ZERO =
            new AngularDistance(0L, AngularDistanceUnit.MICROARCSECOND);

    public AngularDistance {
        Objects.requireNonNull(unit, "unit");
    }

    public AngularDistance simplified() {
        AngularDistanceUnit[] units = AngularDistanceUnit.values();

        for (int index = units.length - 1; index >= 0; index--) {
            AngularDistanceUnit candidate = units[index];

            if (candidate.microarcseconds() < unit.microarcseconds()) {
                continue;
            }

            long divisor = candidate.microarcseconds() / unit.microarcseconds();

            if (value % divisor == 0L) {
                return new AngularDistance(value / divisor, candidate);
            }
        }

        return this;
    }

    @Override
    public int compareTo(AngularDistance other) {
        Objects.requireNonNull(other, "other");

        AngularDistance first = simplified();
        AngularDistance second = other.simplified();

        if (first.unit == second.unit) {
            return Long.compare(first.value, second.value);
        }

        AngularDistanceUnit comparisonUnit =
                first.unit.isFinerThan(second.unit)
                        ? first.unit
                        : second.unit;

        long firstValue = first.convertTo(comparisonUnit);
        long secondValue = second.convertTo(comparisonUnit);

        return Long.compare(firstValue, secondValue);
    }

    private long convertTo(AngularDistanceUnit targetUnit) {
        if (unit == targetUnit) {
            return value;
        }

        long factor = unit.conversionFactorTo(targetUnit);
        return Math.multiplyExact(value, factor);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }

        if (!(other instanceof AngularDistance distance)) {
            return false;
        }

        return compareTo(distance) == 0;
    }

    @Override
    public int hashCode() {
        AngularDistance simplified = simplified();
        return Objects.hash(simplified.value, simplified.unit);
    }
}
