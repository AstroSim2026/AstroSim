package org.astrosim.simulation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SimulationStatisticsTest {

    @Test
    void preservesProcessingNanoseconds() {
        long processingNanoseconds = 123L;

        SimulationStatistics statistics =
                new SimulationStatistics(
                        processingNanoseconds);

        assertEquals(
                processingNanoseconds,
                statistics.processingNanoseconds());
    }

    @Test
    void acceptsZeroProcessingNanoseconds() {
        long processingNanoseconds = 0L;

        SimulationStatistics statistics =
                new SimulationStatistics(
                        processingNanoseconds);

        assertEquals(
                processingNanoseconds,
                statistics.processingNanoseconds());
    }

    @Test
    void rejectsNegativeProcessingNanoseconds() {
        long processingNanoseconds = -1L;

        assertThrows(
                IllegalArgumentException.class,
                () -> new SimulationStatistics(
                        processingNanoseconds));
    }
}
