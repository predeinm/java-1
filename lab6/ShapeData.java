public record ShapeData(
        ShapeType type,
        double firstDimension,
        double secondDimension
) implements Comparable<ShapeData> {

    public ShapeData {
        if (type == null) {
            throw new IllegalArgumentException("Тип фигуры не может быть null");
        }

        if (firstDimension <= 0) {
            throw new IllegalArgumentException("Размер должен быть положительным");
        }

        if (type == ShapeType.RECTANGLE && secondDimension <= 0) {
            throw new IllegalArgumentException("Высота должна быть положительной");
        }
    }

    public double getArea() {
        return switch (type) {
            case CIRCLE -> Math.PI * firstDimension * firstDimension;
            case RECTANGLE -> firstDimension * secondDimension;
        };
    }

    @Override
    public int compareTo(ShapeData other) {
        return Double.compare(this.getArea(), other.getArea());
    }
}
