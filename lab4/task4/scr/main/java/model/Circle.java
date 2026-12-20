
package model;

import java.util.Objects;

public class Circle extends Shape {

    private final double radius;

    public Circle(double radius) {
        super("Круг");

        if (!Double.isFinite(radius) || radius <= 0) {
            throw new IllegalArgumentException(
                    "Радиус должен быть положительным числом"
            );
        }

        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return "Круг: радиус = " + radius
                + ", площадь = " + calculateArea();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Circle)) {
            return false;
        }

        if (!super.equals(obj)) {
            return false;
        }

        Circle circle = (Circle) obj;

        return Double.compare(radius, circle.radius) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), radius);
    }
}
