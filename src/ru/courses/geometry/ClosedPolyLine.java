package ru.courses.geometry;

public class ClosedPolyLine extends PolyLine {

    public ClosedPolyLine(Point... points) {
        super(points);
    }

    @Override
    public double length() {
        double totalLength = super.length();

        if (points.length >= 2) {
            Point lastPoint = points[points.length - 1];
            Point firstPoint = points[0];
            totalLength += distance(lastPoint, firstPoint);
        }

        return totalLength;
    }
}