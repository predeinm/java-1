package model;

public class Rectangle extends Shape {

    public Rectangle(double width, double height) {
        super(new ShapeData(ShapeType.RECTANGLE, width, height));
    }

    @Override
    public double getArea() {
        return getData().firstDimension()
                * getData().secondDimension();
    }

    public double getWidth() {
        return getData().firstDimension();
    }

    public double getHeight() {
        return getData().secondDimension();
    }
}
