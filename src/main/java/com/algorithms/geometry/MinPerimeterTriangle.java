package com.algorithms.geometry;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// divide and conquer min perimeter triangle
public class MinPerimeterTriangle {

    public double findMinimumPerimeter(List<Point> points) {
        if (points == null || points.size() < 3) {
            throw new IllegalArgumentException("need at least 3 points");
        }

        List<Point> sorted = new ArrayList<>(points);
        sorted.sort(Comparator.comparingLong(Point::x).thenComparingLong(Point::y));
        return solve(sorted, 0, sorted.size() - 1);
    }

    private double solve(List<Point> pts, int l, int r) {
        int count = r - l + 1;
        // base case — brute force small sets
        if (count < 3) return Double.MAX_VALUE;
        if (count <= 5) {
            double best = Double.MAX_VALUE;
            for (int i = l; i <= r; i++)
                for (int j = i + 1; j <= r; j++)
                    for (int k = j + 1; k <= r; k++)
                        best = Math.min(best, perimeter(pts.get(i), pts.get(j), pts.get(k)));
            return best;
        }
        int mid = (l + r) / 2;
        long midX = pts.get(mid).x();
        // recurse on both halves
        double delta = Math.min(solve(pts, l, mid), solve(pts, mid + 1, r));
        // collect strip: points within delta of the midline
        List<Point> strip = new ArrayList<>();
        for (int i = l; i <= r; i++) {
            if (Math.abs(pts.get(i).x() - midX) < delta) {
                strip.add(pts.get(i));
            }
        }
        // sort strip by y for the sliding window
        strip.sort(Comparator.comparingLong(Point::y));
        // check cross-strip triples — inner loops are O(1) iterations each (bounded by packing)
        int sz = strip.size();
        for (int i = 0; i < sz; i++) {
            for (int j = i + 1; j < sz && strip.get(j).y() - strip.get(i).y() < delta; j++) {
                for (int k = j + 1; k < sz && strip.get(k).y() - strip.get(i).y() < delta; k++) {
                    delta = Math.min(delta, perimeter(strip.get(i), strip.get(j), strip.get(k)));
                }
            }
        }
        return delta;
    }

    // perimeter of 3 points
    public static double perimeter(Point a, Point b, Point c) {
        return a.distanceTo(b) + b.distanceTo(c) + c.distanceTo(a);
    }
}
