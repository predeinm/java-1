package model;

public enum ShapeType {

    CIRCLE("Круг"),
    RECTANGLE("Прямоугольник");

    private final String displayName;

    ShapeType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
