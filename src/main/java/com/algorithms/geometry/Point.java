package com.algorithms.geometry;

// 2d point
public record Point(long x, long y) {

    // euclidean distance to another point
    public double distanceTo(Point other) {
        long dx = this.x - other.x;
        long dy = this.y - other.y;
        return Math.sqrt((double) dx * dx + (double) dy * dy);
    }
}
