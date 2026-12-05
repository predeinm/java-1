package model;

import exception.InvalidShapeException;

public record ShapeData(
        ShapeType type,
        double firstDimension,
        double secondDimension
) {

    public ShapeData {

        if (type == null) {
            throw new IllegalArgumentException(
                    "Тип фигуры не может быть пустым!"
            );
        }

        if (!Double.isFinite(firstDimension) || firstDimension <= 0) {
            throw new IllegalArgumentException(
                    "Первый размер должен быть положительным числом!"
            );
        }

        if (type == ShapeType.CIRCLE && secondDimension != 0) {
            throw new InvalidShapeException(
                    "У круга не должно быть второго размера!"
            );
        }

        if (type == ShapeType.RECTANGLE
                && (!Double.isFinite(secondDimension) || secondDimension <= 0)) {
            throw new IllegalArgumentException(
                    "Высота прямоугольника должна быть положительной!"
            );
        }
    }
}
