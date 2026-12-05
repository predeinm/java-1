package model;

public class Circle extends Shape {

    public Circle(double radius) {
        super(new ShapeData(ShapeType.CIRCLE, radius, 0));
    }

    @Override
    public double getArea() {
        return data.getArea();
    }
}
