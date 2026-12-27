package com.algorithms.geometry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

// divide and conquer min perimeter triangle in O(n log n)
public class MinPerimeterTriangle {

    public double findMinimumPerimeter(List<Point> points) {
        if (points == null || points.size() < 3) {
            throw new IllegalArgumentException("need at least 3 points");
        }

        Point[] pts = points.toArray(new Point[0]);
        Arrays.sort(pts, Comparator.comparingLong(Point::x).thenComparingLong(Point::y));
        Point[] temp = new Point[pts.length];
        return solve(pts, temp, 0, pts.length - 1);
    }

    private double solve(Point[] pts, Point[] temp, int l, int r) {
        int count = r - l + 1;
        if (count < 3) {
            if (count == 2 && compareY(pts[l], pts[r]) > 0) {
                Point t = pts[l];
                pts[l] = pts[r];
                pts[r] = t;
            }
            return Double.MAX_VALUE;
        }
        if (count <= 5) {
            double best = Double.MAX_VALUE;
            for (int i = l; i <= r; i++) {
                for (int j = i + 1; j <= r; j++) {
                    for (int k = j + 1; k <= r; k++) {
                        best = Math.min(best, perimeter(pts[i], pts[j], pts[k]));
                    }
                }
            }
            Arrays.sort(pts, l, r + 1, Comparator.comparingLong(Point::y).thenComparingLong(Point::x));
            return best;
        }

        int mid = (l + r) / 2;
        long midX = pts[mid].x();

        // recurse on both halves
        double deltaL = solve(pts, temp, l, mid);
        double deltaR = solve(pts, temp, mid + 1, r);
        double delta = Math.min(deltaL, deltaR);

        // linear O(n) merge of pts[l..mid] and pts[mid+1..r] sorted by y
        int i = l, j = mid + 1, k = l;
        while (i <= mid && j <= r) {
            if (compareY(pts[i], pts[j]) <= 0) {
                temp[k++] = pts[i++];
            } else {
                temp[k++] = pts[j++];
            }
        }
        while (i <= mid) temp[k++] = pts[i++];
        while (j <= r) temp[k++] = pts[j++];

        System.arraycopy(temp, l, pts, l, count);

        // collect strip in O(n) - pts[l..r] is already sorted by y!
        List<Point> strip = new ArrayList<>();
        for (int idx = l; idx <= r; idx++) {
            if (Math.abs(pts[idx].x() - midX) < delta) {
                strip.add(pts[idx]);
            }
        }

        int sz = strip.size();
        for (int p = 0; p < sz; p++) {
            for (int q = p + 1; q < sz && strip.get(q).y() - strip.get(p).y() < delta; q++) {
                for (int m = q + 1; m < sz && strip.get(m).y() - strip.get(p).y() < delta; m++) {
                    delta = Math.min(delta, perimeter(strip.get(p), strip.get(q), strip.get(m)));
                }
            }
        }
        return delta;
    }

    private static int compareY(Point a, Point b) {
        int cmp = Long.compare(a.y(), b.y());
        return (cmp != 0) ? cmp : Long.compare(a.x(), b.x());
    }

    // perimeter of 3 points
    public static double perimeter(Point a, Point b, Point c) {
        return a.distanceTo(b) + b.distanceTo(c) + c.distanceTo(a);
    }
}
