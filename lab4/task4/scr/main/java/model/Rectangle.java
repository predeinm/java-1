package model;

import java.util.Objects;

public class Rectangle extends Shape {

    private final double width;
    private final double height;

    public Rectangle(double width, double height) {
        super("Прямоугольник");

        if (!Double.isFinite(width) || width <= 0) {
            throw new IllegalArgumentException(
                    "Ширина должна быть положительным числом"
            );
        }

        if (!Double.isFinite(height) || height <= 0) {
            throw new IllegalArgumentException(
                    "Высота должна быть положительным числом"
            );
        }

        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }

    @Override
    public String toString() {
        return "Прямоугольник: ширина = " + width
                + ", высота = " + height
                + ", площадь = " + calculateArea();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Rectangle)) {
            return false;
        }

        if (!super.equals(obj)) {
            return false;
        }

        Rectangle rectangle = (Rectangle) obj;

        return Double.compare(width, rectangle.width) == 0
                && Double.compare(height, rectangle.height) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), width, height);
    }
}
