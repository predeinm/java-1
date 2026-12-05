package service;

import model.Circle;
import model.Rectangle;
import model.Shape;
import model.ShapeData;

public class ShapeFactory {

    public Shape createShape(ShapeData data) {

        return switch (data.type()) {

            case CIRCLE ->
                    new Circle(data.firstDimension());

            case RECTANGLE ->
                    new Rectangle(
                            data.firstDimension(),
                            data.secondDimension()
                    );
        };
    }
}
