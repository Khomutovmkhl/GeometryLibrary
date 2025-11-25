package ru.khomutovmkhl;

public class GeometryUtils {

    public static final double METERS_TO_FEET = 3.28084;
    public static final double INCHES_TO_CM = 2.54;

    public static Double metersToFeet(double meters) {
        return meters * METERS_TO_FEET;
    }

    public static Double feetToMeters(double feet) {
        return feet / METERS_TO_FEET;
    }

    public static Double inchesToCentimeters(double inches) {
        return inches * INCHES_TO_CM;
    }

    public static Double centimetersToInches(double centimeters) {
        return centimeters / INCHES_TO_CM;
    }
}
