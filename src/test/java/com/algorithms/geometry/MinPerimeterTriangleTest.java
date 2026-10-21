package com.algorithms.geometry;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MinPerimeterTriangleTest {

    private final MinPerimeterTriangle solver = new MinPerimeterTriangle();

    @Test
    @Disabled("enable after implementing")
    void testSampleCase1() {
        // collinear points: expected 4.000
        List<Point> points = List.of(
            new Point(0, 0),
            new Point(1, 0),
            new Point(2, 0),
            new Point(1, 3)
        );
        double result = solver.findMinimumPerimeter(points);
        assertEquals(4.000, result, 1e-3);
    }

    @Test
    @Disabled("enable after implementing")
    void testSampleCase2() {
        // expected ~ 3.414
        List<Point> points = List.of(
            new Point(0, 0),
            new Point(3, 0),
            new Point(0, 4),
            new Point(10, 10),
            new Point(11, 10),
            new Point(10, 11)
        );
        double result = solver.findMinimumPerimeter(points);
        assertEquals(3.414, result, 1e-3);
    }

    @Test
    @Disabled("enable after implementing")
    void testSampleCase3() {
        // 3 collinear points: only one triple, perimeter = 2 * 3 = 6.000
        List<Point> points = List.of(
            new Point(0, 0),
            new Point(1, 0),
            new Point(3, 0)
        );
        double result = solver.findMinimumPerimeter(points);
        assertEquals(6.000, result, 1e-3);
    }

    @Test
    @Disabled("enable after implementing")
    void testSampleCase4() {
        // 6-8-10 right triangle: perimeter = 24.000
        List<Point> points = List.of(
            new Point(0, 0),
            new Point(6, 0),
            new Point(0, 8)
        );
        double result = solver.findMinimumPerimeter(points);
        assertEquals(24.000, result, 1e-3);
    }
}
