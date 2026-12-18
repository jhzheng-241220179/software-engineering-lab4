package com.campustrade.algorithm;

import com.campustrade.config.ReservationProperties;
import com.code_intelligence.jazzer.junit.FuzzTest;
import com.code_intelligence.jazzer.mutation.annotation.InRange;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Coverage-guided fuzzing entry point for the pure-Java weighted draw algorithm.
 *
 * <p>The class name intentionally does not match Surefire's default test patterns,
 * so ordinary Maven test runs are unaffected. Run it explicitly with
 * {@code -Dtest=WeightedDrawFuzzHarness} and {@code JAZZER_FUZZ=1}.</p>
 */
class WeightedDrawFuzzHarness {

    @FuzzTest
    void drawPreservesCandidatesAndQueuePositions(
            @InRange(min = 0, max = 32) int candidateCount,
            @InRange(min = 1, max = 20) int maxWeight,
            @InRange(min = 0, max = 1_000_000) int seed
    ) {
        ReservationProperties properties = new ReservationProperties();
        properties.setMaxDrawWeight(maxWeight);

        List<WeightedDrawAlgorithm.Candidate> candidates =
                new ArrayList<>(candidateCount);

        for (int i = 1; i <= candidateCount; i++) {
            candidates.add(new WeightedDrawAlgorithm.Candidate(
                    (long) i,
                    i
            ));
        }

        List<WeightedDrawAlgorithm.DrawEntry> result =
                new WeightedDrawAlgorithm(properties)
                        .draw(candidates, new Random(seed));

        assertEquals(candidateCount, result.size());

        Set<Long> ids = new HashSet<>();
        Set<Integer> orders = new HashSet<>();

        for (int i = 0; i < result.size(); i++) {
            WeightedDrawAlgorithm.DrawEntry entry = result.get(i);

            assertEquals(i + 1, entry.queuePosition());
            assertTrue(entry.drawWeight() >= 1);
            assertTrue(entry.drawWeight() <= maxWeight);

            ids.add(entry.reservationId());
            orders.add(entry.reservationOrder());
        }

        for (int i = 1; i <= candidateCount; i++) {
            assertTrue(ids.contains((long) i));
            assertTrue(orders.contains(i));
        }

        assertEquals(candidateCount, ids.size());
        assertEquals(candidateCount, orders.size());
    }
}
