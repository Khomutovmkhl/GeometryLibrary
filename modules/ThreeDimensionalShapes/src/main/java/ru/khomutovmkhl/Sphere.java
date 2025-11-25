package ru.khomutovmkhl;

public class Sphere {
    private final double radius;

    public Sphere(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Радиус должен быть положительным числом.");
        }
        this.radius = radius;
    }

    public static Double calculateVolume(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Радиус должен быть положительным числом.");
        }
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }

    public static Double calculateSurfaceArea(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Радиус должен быть положительным числом.");
        }
        return 4 * Math.PI * Math.pow(radius, 2);
    }

    public Double calculateVolume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }

    public Double calculateSurfaceArea() {
        return 4 * Math.PI * Math.pow(radius, 2);
    }

    public Double getRadius() {
        return radius;
    }
}
