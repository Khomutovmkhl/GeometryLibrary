package ru.khomutovmkhl;

public class Parallelepiped {

    private final double length;
    private final double width;
    private final double height;

    public Parallelepiped(double length, double width, double height) {
        if (length <= 0 || width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Размеры должны быть положительными числами.");
        }
        this.length = length;
        this.width = width;
        this.height = height;
    }

    public static Double calculateVolume(double length, double width, double height) {
        if (length <= 0 || width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Размеры должны быть положительными числами.");
        }
        return length * width * height;
    }

    public static Double calculateSurfaceArea(double length, double width, double height) {
        if (length <= 0 || width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Размеры должны быть положительными числами.");
        }
        return 2 * (length * width + length * height + width * height);
    }

    public Double calculateVolume() {
        return length * width * height;
    }

    public Double calculateSurfaceArea() {
        return 2 * (length * width + length * height + width * height);
    }
}
