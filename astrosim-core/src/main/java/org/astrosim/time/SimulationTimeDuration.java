package org.astrosim.time;

import java.util.Objects;

/**
 * Represents a signed displacement along the simulation timeline.
 *
 * <p>The value supplied by the caller is preserved. Normalisation occurs only
 * when {@link #simplified()} is requested or when values are compared.</p>
 */
public record SimulationTimeDuration(
        long value,
        SimulationTimeUnit unit)
        implements Comparable<SimulationTimeDuration> {

    public static final SimulationTimeDuration ZERO =
            new SimulationTimeDuration(0L, SimulationTimeUnit.NANOSECOND);

    public SimulationTimeDuration {
        Objects.requireNonNull(unit, "unit");
    }

    /**
     * Returns an equivalent duration expressed in the coarsest unit that can
     * represent the value exactly.
     *
     * @return simplified duration
     */
    public SimulationTimeDuration simplified() {
        SimulationTimeUnit[] units = SimulationTimeUnit.values();

        for (int index = units.length - 1; index >= 0; index--) {
            SimulationTimeUnit candidate = units[index];

            if (candidate.nanoseconds() < unit.nanoseconds()) {
                continue;
            }

            long divisor = candidate.nanoseconds() / unit.nanoseconds();

            if (value % divisor == 0L) {
                return new SimulationTimeDuration(value / divisor, candidate);
            }
        }

        return this;
    }

    /**
     * Compares physical durations rather than supplied representations.
     *
     * <p>Both values are simplified first. If their units still differ, both
     * are converted to the finer remaining unit using checked multiplication.
     * Overflow therefore marks a comparison outside the supported range.</p>
     *
     * @param other duration to compare with
     * @return negative, zero, or positive according to the comparison
     * @throws ArithmeticException when exact conversion exceeds long range
     */
    @Override
    public int compareTo(SimulationTimeDuration other) {
        Objects.requireNonNull(other, "other");

        SimulationTimeDuration first = simplified();
        SimulationTimeDuration second = other.simplified();

        if (first.unit == second.unit) {
            return Long.compare(first.value, second.value);
        }

        SimulationTimeUnit comparisonUnit =
                first.unit.isFinerThan(second.unit)
                        ? first.unit
                        : second.unit;

        long firstValue = first.convertTo(comparisonUnit);
        long secondValue = second.convertTo(comparisonUnit);

        return Long.compare(firstValue, secondValue);
    }

    private long convertTo(SimulationTimeUnit targetUnit) {
        if (unit == targetUnit) {
            return value;
        }

        long factor = unit.conversionFactorTo(targetUnit);

        return Math.multiplyExact(value, factor);
    }

    /**
     * Returns the absolute temporal distance between this offset and another.
     *
     * <p>Both operands are simplified first, then expressed in the finer of
     * their remaining units. Checked arithmetic is used throughout.</p>
     *
     * @param other other simulation-time offset
     * @return non-negative exact temporal distance
     * @throws ArithmeticException if the exact distance cannot be represented
     */
    public SimulationTimeDuration distanceTo(
            SimulationTimeDuration other) {

        Objects.requireNonNull(other, "other");

        SimulationTimeDuration first =
                simplified();
        SimulationTimeDuration second =
                other.simplified();

        SimulationTimeUnit commonUnit =
                finerUnit(
                        first.unit(),
                        second.unit());

        long firstValue =
                convertExactly(
                        first,
                        commonUnit);
        long secondValue =
                convertExactly(
                        second,
                        commonUnit);

        long distance =
                firstValue >= secondValue
                        ? Math.subtractExact(
                        firstValue,
                        secondValue)
                        : Math.subtractExact(
                        secondValue,
                        firstValue);

        return new SimulationTimeDuration(
                distance,
                commonUnit);
    }

    private static SimulationTimeUnit finerUnit(
            SimulationTimeUnit first,
            SimulationTimeUnit second) {

        return first.nanoseconds()
                <= second.nanoseconds()
                ? first
                : second;
    }

    private static long convertExactly(
            SimulationTimeDuration duration,
            SimulationTimeUnit targetUnit) {

        if (duration.unit() == targetUnit) {
            return duration.value();
        }

        long multiplier =
                duration.unit().nanoseconds()
                        / targetUnit.nanoseconds();

        return Math.multiplyExact(
                duration.value(),
                multiplier);
    }

    /**
     * Equality is based on physical duration rather than representation.
     */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }

        if (!(other instanceof SimulationTimeDuration duration)) {
            return false;
        }

        return compareTo(duration) == 0;
    }

    /**
     * The simplified representation provides a canonical physical hash.
     */
    @Override
    public int hashCode() {
        SimulationTimeDuration simplified = simplified();

        return Objects.hash(simplified.value, simplified.unit);
    }
}
