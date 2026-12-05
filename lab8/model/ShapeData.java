package model;

import exception.InvalidShapeException;

public record ShapeData(
        ShapeType type,
        double firstDimension,
        double secondDimension
) implements Comparable<ShapeData> {

    public ShapeData {

        if (type == null) {
            throw new IllegalArgumentException(
                    "Тип фигуры не может быть пустым!"
            );
        }

        if (!Double.isFinite(firstDimension) || firstDimension <= 0) {
            throw new IllegalArgumentException(
                    "Размер фигуры должен быть положительным!"
            );
        }

        if (type == ShapeType.RECTANGLE &&
                (!Double.isFinite(secondDimension) || secondDimension <= 0)) {

            throw new IllegalArgumentException(
                    "Высота прямоугольника должна быть положительной!"
            );
        }

        if (type == ShapeType.CIRCLE && secondDimension != 0) {
            throw new InvalidShapeException(
                    "У круга не должно быть второго размера!"
            );
        }
    }

    public double getArea() {

        return switch (type) {

            case CIRCLE ->
                    Math.PI * firstDimension * firstDimension;

            case RECTANGLE ->
                    firstDimension * secondDimension;
        };
    }

    @Override
    public int compareTo(ShapeData other) {

        return Double.compare(
                this.getArea(),
                other.getArea()
        );
    }
}
