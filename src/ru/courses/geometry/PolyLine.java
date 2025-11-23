package ru.courses.geometry;

public class PolyLine {
    protected Point[] points;

    public PolyLine(Point... points) {
        if (points == null || points.length < 2) {
            throw new IllegalArgumentException("PolyLine requires at least two points.");
        }
        this.points = points;
    }

    protected double distance(Point p1, Point p2) {
        double dx = p1.x - p2.x;
        double dy = p1.y - p2.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public double length() {
        double sum = 0;
        for (int i = 0; i < points.length - 1; i++) {
            sum += distance(points[i], points[i + 1]);
        }
        return sum;
    }
}