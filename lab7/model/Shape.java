package model;

public abstract class Shape implements Comparable<Shape> {

    protected final ShapeData data;

    public Shape(ShapeData data) {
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
        return this.data.compareTo(other.data);
    }
}
