package ru.khomutovmkhl;

public class Pyramid {
    private final double baseLength;
    private final double baseWidth;
    private final double height;

    public Pyramid(double baseLength, double baseWidth, double height) {
        if (baseLength <= 0 || baseWidth <= 0 || height <= 0) {
            throw new IllegalArgumentException("Размеры должны быть положительными числами.");
        }
        this.baseLength = baseLength;
        this.baseWidth = baseWidth;
        this.height = height;
    }

    public static Double calculateVolume(double baseLength, double baseWidth, double height) {
        if (baseLength <= 0 || baseWidth <= 0 || height <= 0) {
            throw new IllegalArgumentException("Размеры должны быть положительными числами.");
        }

        return (1.0 / 3.0) * (baseLength * baseWidth) * height;
    }

    public static Double calculateSurfaceArea(double baseLength, double baseWidth, double height) {
        if (baseLength <= 0 || baseWidth <= 0 || height <= 0) {
            throw new IllegalArgumentException("Размеры должны быть положительными числами.");
        }

        // Площадь поверхности = Площадь основания + Площадь боковых граней
        double baseArea = baseLength * baseWidth;

        // Расчет апофемы для сторон
        double slantHeight1 = Math.sqrt(Math.pow(height, 2) + Math.pow(baseWidth / 2, 2));
        double slantHeight2 = Math.sqrt(Math.pow(height, 2) + Math.pow(baseLength / 2, 2));

        // Площадь боковых граней: 2 треугольника с основанием baseLength и высотой slantHeight1
        // и 2 треугольника с основанием baseWidth и высотой slantHeight2
        double lateralArea = (baseLength * slantHeight1) + (baseWidth * slantHeight2);

        return baseArea + lateralArea;
    }

    public Double calculateVolume() {
        return (1.0 / 3.0) * (baseLength * baseWidth) * height;
    }

    public Double calculateSurfaceArea() {
        // Площадь поверхности = Площадь основания + Площадь боковых граней
        double baseArea = baseLength * baseWidth;

        // Расчет апофемы для сторон
        double slantHeight1 = Math.sqrt(Math.pow(height, 2) + Math.pow(baseWidth / 2, 2));
        double slantHeight2 = Math.sqrt(Math.pow(height, 2) + Math.pow(baseLength / 2, 2));

        // Площадь боковых граней: 2 треугольника с основанием baseLength и высотой slantHeight1
        // и 2 треугольника с основанием baseWidth и высотой slantHeight2
        double lateralArea = (baseLength * slantHeight1) + (baseWidth * slantHeight2);

        return baseArea + lateralArea;
    }
}
