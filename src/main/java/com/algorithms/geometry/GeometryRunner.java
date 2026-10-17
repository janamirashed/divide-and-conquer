package com.algorithms.geometry;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

// main runner for test cases until eof
public class GeometryRunner {

    public static void main(String[] args) {
        FastScanner scanner = new FastScanner(System.in);
        MinPerimeterTriangle solver = new MinPerimeterTriangle();

        // read until eof
        while (scanner.hasNext()) {
            int n = scanner.nextInt();
            List<Point> points = new ArrayList<>(n);
            for (int i = 0; i < n; i++) {
                long x = scanner.nextLong();
                long y = scanner.nextLong();
                points.add(new Point(x, y));
            }

            double minPerimeter = solver.findMinimumPerimeter(points);
            System.out.printf(Locale.US, "%.3f%n", minPerimeter);
        }
    }
}
