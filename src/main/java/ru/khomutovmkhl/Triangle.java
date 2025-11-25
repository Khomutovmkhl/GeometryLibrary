package ru.khomutovmkhl;

public class Triangle {
    private final Double a;
    private final Double b;
    private final Double c;

    public Triangle(Double a, Double b, Double c) {
        if (a < 0 || b < 0 || c < 0) {
            throw new IllegalArgumentException("Размеры должы быть положительными числами.");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public static Double perimeter(Double a, Double b, Double c) {
        return a + b + c;
    }

    public static Double area(Double a, Double b, Double c) {
        Double s = semiperimeter(a, b, c);
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    private static Double semiperimeter(Double a, Double b, Double c) {
        return (a + b + c) / 2;
    }

    public Double perimeter() {
        return perimeter(a, b, c);
    }

    public Double area() {
        return area(a, b, c);
    }

    public Double getA() {
        return a;
    }

    public Double getB() {
        return b;
    }

    public Double getC() {
        return c;
    }
}
