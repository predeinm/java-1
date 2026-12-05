package model;

public class Rectangle extends Shape {

    public Rectangle(double width, double height) {
        super(new ShapeData(ShapeType.RECTANGLE, width, height));
    }

    @Override
    public double getArea() {
        return data.getArea();
    }
}
