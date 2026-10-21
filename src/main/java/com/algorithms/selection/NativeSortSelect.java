package com.algorithms.selection;

import java.util.Arrays;

// naive select using native sort
public class NativeSortSelect implements SelectionAlgorithm {

    @Override
    public int select(int[] array, int k) {
        Arrays.sort(array);
        return array[k];
    }
}
