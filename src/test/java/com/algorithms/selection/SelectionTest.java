package com.algorithms.selection;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SelectionTest {

    private final SelectionAlgorithm randomized = new RandomizedSelect();
    private final SelectionAlgorithm deterministic = new DeterministicSelect();
    private final SelectionAlgorithm naiveSort = new NativeSortSelect();

    @Test
    @Disabled("enable after implementing")
    void testMinElement() {
        int[] arr = {7, 10, 4, 3, 20, 15};
        assertEquals(3, randomized.select(arr.clone(), 0));
        assertEquals(3, deterministic.select(arr.clone(), 0));
        assertEquals(3, naiveSort.select(arr.clone(), 0));
    }

    @Test
    @Disabled("enable after implementing")
    void testMedian() {
        int[] arr = {7, 10, 4, 3, 20, 15};
        // 0-indexed k=2 → 3rd smallest = 7
        assertEquals(7, randomized.select(arr.clone(), 2));
        assertEquals(7, deterministic.select(arr.clone(), 2));
        assertEquals(7, naiveSort.select(arr.clone(), 2));
    }

    @Test
    @Disabled("enable after implementing")
    void testMaxElement() {
        int[] arr = {7, 10, 4, 3, 20, 15};
        assertEquals(20, randomized.select(arr.clone(), 5));
        assertEquals(20, deterministic.select(arr.clone(), 5));
        assertEquals(20, naiveSort.select(arr.clone(), 5));
    }

    @Test
    @Disabled("enable after implementing")
    void testSingleElement() {
        int[] arr = {42};
        assertEquals(42, randomized.select(arr.clone(), 0));
        assertEquals(42, deterministic.select(arr.clone(), 0));
        assertEquals(42, naiveSort.select(arr.clone(), 0));
    }
}
