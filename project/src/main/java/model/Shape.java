package model;

public abstract class Shape implements Comparable<Shape> {

    private final ShapeData data;

    protected Shape(ShapeData data) {
        this.data = data;
    }

    public abstract double getArea();

    public String getName() {
        return data.type().getDisplayName();
    }

    public ShapeData getData() {
        return data;
    }

    @Override
    public int compareTo(Shape other) {
        return Double.compare(this.getArea(), other.getArea());
    }
}
