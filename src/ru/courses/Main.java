package ru.courses;

import ru.courses.awt.Point;

public class Main {
    public static void main(String[] args) {

        Point awtPoint = new Point(10, 20);
        ru.courses.geometry.Point customPoint =
                new ru.courses.geometry.Point(5, 15);

        System.out.println("AWT Point: " + awtPoint);
        System.out.println("Custom Point: " + customPoint);
    }
}