package com.algorithms.selection;

// deterministic select - median of medians (clrs 9.3)
public class DeterministicSelect implements SelectionAlgorithm {

    @Override
    public int select(int[] array, int k) {
        return deterministicSelect(array, 0, array.length - 1, k);
    }

    private int deterministicSelect(int[] arr, int left, int right, int k) {
        int n = right - left + 1;

        if (n <= 5) {
            insertionSort(arr, left, right);
            return arr[left + k];
        }

        int numGroups = (n + 4) / 5;
        int[] medians  = new int[numGroups];

        for  (int i = 0; i < numGroups; i++) {
            int lo = left + i * 5;
            int hi = Math.min(lo + 4, right);
            insertionSort(arr, lo, hi);
            medians[i] = arr[(lo + hi) / 2];
        }

        int pivot = deterministicSelect(medians, 0, numGroups - 1, (numGroups - 1) / 2);

        int q = partitionAroundValue(arr, left, right, pivot);

        int rank = q - left;
        if (k == rank) return arr[q];
        else if (k < rank) return deterministicSelect(arr, left, q - 1, k);
        else return deterministicSelect(arr, q + 1, right, k - rank - 1);
    }

    private void insertionSort(int[] arr, int lo, int hi) {
        for (int i = lo + 1; i <= hi; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= lo && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    private int partitionAroundValue(int[] arr, int left, int right, int pivotValue) {
        for (int i = left; i <= right; i++) {
            if (arr[i] == pivotValue) {
                swap(arr, i, right);
                break;
            }
        }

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

    private void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }
}
