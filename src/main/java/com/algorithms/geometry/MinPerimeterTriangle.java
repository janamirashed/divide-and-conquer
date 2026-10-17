package com.algorithms.geometry;

import java.util.List;

// divide and conquer min perimeter triangle
public class MinPerimeterTriangle {

    public double findMinimumPerimeter(List<Point> points) {
        if (points == null || points.size() < 3) {
            throw new IllegalArgumentException("need at least 3 points");
        }
        // todo: implement divide and conquer
        throw new UnsupportedOperationException("not implemented yet");
    }

    // perimeter of 3 points
    public static double perimeter(Point a, Point b, Point c) {
        return a.distanceTo(b) + b.distanceTo(c) + c.distanceTo(a);
    }
}
