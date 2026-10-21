package com.algorithms.selection;

import java.util.Random;

// randomized select (clrs 9.2)
public class RandomizedSelect implements SelectionAlgorithm {

    private final Random random = new Random();

    @Override
    public int select(int[] array, int k) {
        return randomizedSelect(array, 0, array.length - 1, k);
    }

    private int randomizedSelect(int[] arr, int left, int right, int k) {
        if (left == right) return arr[left];

        int q = randomizedPartition(arr, left, right);
        int rank = q - left;
        if (k == rank) return arr[q];

        else if (k < rank) return randomizedSelect(arr, left, q - 1, k);
        else return randomizedSelect(arr, q + 1, right, k - rank - 1);
    }

    private int randomizedPartition(int[] arr, int left, int right) {
        int pivotIdk = left + random.nextInt(right - left + 1);
        swap(arr, pivotIdk, right);
        return partition(arr, left, right);
    }

    private int partition(int[] arr, int left, int right) {
        int pivot = arr[right];
        int i = left;
        int j = right - 1;

        while (true) {
            while (i <= right - 1 && arr[i] < pivot) i++;
            while (j >= left     && arr[j] > pivot) j--;

            if (i >= j) break;
            swap(arr, i, j);
            i++;
            j--;
        }
        swap(arr, i, right);
        return i;
    }

    private void swap (int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
