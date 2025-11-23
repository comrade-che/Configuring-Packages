package ru.courses.app;

import ru.courses.geometry.Point;
import ru.courses.geometry.PolyLine;
import ru.courses.geometry.ClosedPolyLine;

public class Main {
    public static void main(String[] args) {
        Point p1 = new Point(0, 0);
        Point p2 = new Point(3, 4);
        Point p3 = new Point(7, 4);

        System.out.println("--- PolyLine (Незамкнутая ломаная) ---");
        PolyLine polyLine = new PolyLine(p1, p2, p3);

        double polyLineLength = polyLine.length();
        System.out.printf("Точки: %s, %s, %s%n", p1, p2, p3);
        System.out.printf("Длина ломаной (PolyLine): %.2f%n", polyLineLength);

        System.out.println("------------------------------------");

        System.out.println("--- ClosedPolyLine (Замкнутая ломаная) ---");
        ClosedPolyLine closedPolyLine = new ClosedPolyLine(p1, p2, p3);

        double closingSegmentLength = Math.sqrt(65);

        double closedPolyLineLength = closedPolyLine.length();
        System.out.printf("Точки: %s, %s, %s%n", p1, p2, p3);
        System.out.printf("Длина замыкающего отрезка (P3->P1): %.2f%n", closingSegmentLength);
        System.out.printf("Длина замкнутой ломаной (ClosedPolyLine): %.2f%n", closedPolyLineLength);
    }
}