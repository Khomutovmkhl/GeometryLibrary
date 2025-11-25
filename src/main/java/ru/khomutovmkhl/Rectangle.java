package ru.khomutovmkhl;

public class Rectangle {
    private final Double length;
    private final Double width;

    public Rectangle(Double length, Double width) {
        if (length < 0 || width < 0) {
            throw new IllegalArgumentException("Размеры должы быть положительными числами.");
        }
        this.length = length;
        this.width = width;
    }

    public static Double perimeter(Double length, Double width) {
        return 2 * (length + width);
    }

    public static Double area(Double length, Double width) {
        return length * width;
    }

    public Double perimeter() {
        return perimeter(length, width);
    }

    public Double area() {
        return area(length, width);
    }

    public Double getLength() {
        return length;
    }

    public Double getWidth() {
        return width;
    }
}
