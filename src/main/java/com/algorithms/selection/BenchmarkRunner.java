package com.algorithms.selection;

import java.util.Locale;
import java.util.Random;

// benchmark runner for selection on random arrays
public class BenchmarkRunner {

    private static final int[] SIZES = {1_000, 10_000, 100_000, 1_000_000, 10_000_000};
    private static final int TRIALS = 20;
    private static final int WARMUP = 3;
    private static final Random RANDOM = new Random(42);

    public static void main(String[] args) {
        SelectionAlgorithm[] algos = {
                new RandomizedSelect(),
                new DeterministicSelect(),
                new NativeSortSelect()
        };
        String[] names = {"Randomized", "Deterministic", "NativeSort"};

        System.out.println("algorithm,n,avg_ms");

        for (int n : SIZES) {
            int[] base = generateRandom(n);
            int k = n / 2;
            for (int a = 0; a < algos.length; a++) {
                for (int w = 0; w < WARMUP; w++) {
                    algos[a].select(base.clone(), k);
                }
                long total = 0;
                for (int t = 0; t < TRIALS; t++) {
                    int[] copy = base.clone();
                    long start = System.nanoTime();
                    algos[a].select(copy, k);
                    total += System.nanoTime() - start;
                }
                double avgMs = (total / (double) TRIALS) / 1_000_000.0;
                System.out.printf(Locale.US, "%s,%d,%.4f%n", names[a], n, avgMs);
            }
        }
    }

    private static int[] generateRandom(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = RANDOM.nextInt();
        return arr;
    }
}
