package ru.khomutovmkhl;

public class Circle {
    private final Double radius;

    public Circle(Double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Радиус должен быть положительным числом.");
        }
        this.radius = radius;
    }

    public static Double perimeter(Double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Радиус должен быть положительным числом.");
        }
        return 2 * Math.PI * Math.pow(radius, 2);
    }

    public static Double area(Double radius) {
        return Math.PI * Math.pow(radius, 2);
    }

    public Double perimeter() {
        return perimeter(radius);
    }

    public Double area() {
        return area(radius);
    }

    public Double getRadius() {
        return radius;
    }
}
